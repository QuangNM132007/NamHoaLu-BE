package com.example.namhoalu.globalexception;

import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ForbiddenException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.globalexception.ErrorDTO.ErrorResponseDTO;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/*

Luồng đi tổng thể của một request khi xảy ra lỗi sẽ chạy đúng theo vòng tròn khép kín này:
 1. Khai báo ErrorResponseDTO -> Định hình khung JSON lỗi trả về cho Frontend.

 2. Tạo Custom Exception (tùy chọn) -> Đặt tên lỗi rõ nghĩa theo nghiệp vụ (DuplicateResourceException, ResourceNotFoundException...).

 3. Đăng ký vào GlobalExceptionHandler (@RestControllerAdvice) -> Nối từng loại Exception với đúng HTTP Status Code (404, 409, 400...) và đóng gói vào ErrorResponseDTO.

 4. Thực thi ở Service (throw new ...) ->Ngay khoảnh khắc dòng throw chạy, Spring cắt ngang luồng xử lý hiện tại, chuyển thẳng tới hàm @ExceptionHandler tương ứng trong GlobalExceptionHandler và trả JSON ErrorResponseDTO về cho Client.
*/

// ======================================================

/*
@Valid flow:
1. Gắn luật trong RequestDTO: Khai báo @NotBlank, @Size, @Pattern... kèm message ngay trên từng field.

2. Bật kiểm tra ở API Controller: Phải đặt @Valid ngay trước @RequestBody RequestDTO thì bộ luật trên mới được kích hoạt (quên @Valid là Spring bỏ qua luôn).

3. Nối vào GlobalExceptionHandler: Đăng ký @ExceptionHandler(MethodArgumentNotValidException.class) để gói câu message vào đúng khung ErrorResponseDTO bạn đã tạo sẵn.

4. Tự động trả lỗi cho FE: Cứ mỗi lần Frontend gửi thiếu hoặc sai định dạng dữ liệu, Spring tự chặn ngay ở cửa Controller và trả thẳng JSON ErrorResponseDTO kèm mã 400 Bad Request mà không cần bạn viết thêm một dòng if-else nào dưới Service.

*/

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponseDTO> handleDuplicate(DuplicateResourceException ex) {
        return buildError(HttpStatus.CONFLICT, ex.getMessage());
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotValidArgument(MethodArgumentNotValidException ex) {
        String cleanMessage = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .orElse("Dữ liệu đầu vào không hợp lệ");
        return buildError(HttpStatus.BAD_REQUEST, cleanMessage);
    }

    private ResponseEntity<ErrorResponseDTO> buildError(HttpStatus status, String message) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                status.value(),
                message != null ? message : "Có lỗi xảy ra",
                LocalDateTime.now()
        );
        return ResponseEntity.status(status).body(errorResponseDTO);

    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleResourceNotFound(ResourceNotFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadRequest(BadRequestException ex) {
        return buildError(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException ex) {
        return buildError(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadCredentials(BadCredentialsException ex) {
        return buildError(HttpStatus.UNAUTHORIZED, "Email hoặc mật khẩu không chính xác");
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ErrorResponseDTO> handleAccessDeniedException(ForbiddenException ex) {
        return buildError(HttpStatus.FORBIDDEN, ex.getMessage());
    }
}
