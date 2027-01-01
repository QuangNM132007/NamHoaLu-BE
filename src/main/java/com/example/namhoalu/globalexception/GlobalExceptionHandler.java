package com.example.namhoalu.globalexception;

import com.example.namhoalu.globalexception.CustomsException.*;
import com.example.namhoalu.globalexception.ErrorDTO.ErrorResponseDTO;
import jakarta.persistence.OptimisticLockException;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.Arrays;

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

    // 1. Bắt lỗi khi truyền sai Enum qua query param (?status=ABC)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = "Giá trị tham số '" + ex.getName() + "' không hợp lệ.";
        if (ex.getRequiredType() != null && ex.getRequiredType().isEnum()) {
            message += " Chỉ chấp nhận: " + Arrays.toString(ex.getRequiredType().getEnumConstants());
        }
        return buildError(HttpStatus.BAD_REQUEST, message);
    }

    // 2. Bắt lỗi khi truyền sai Enum trong JSON body (@RequestBody)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidJson(HttpMessageNotReadableException ex) {
        return buildError(HttpStatus.BAD_REQUEST, "Dữ liệu gửi lên không đúng định dạng (kiểm tra lại giá trị status/enum).");
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<ErrorResponseDTO> handleDisabled(DisabledException ex) {
        return buildError(HttpStatus.FORBIDDEN, "Tài khoản đã bị vô hiệu hóa.");
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponseDTO> handleConflict(ConflictException ex) {
        return buildError(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler({OptimisticEntityLockException.class, OptimisticLockException.class})
    public ResponseEntity<ErrorResponseDTO> handleOptimisticEntryLock(Exception ex) {
        return buildError(HttpStatus.CONFLICT, "Dữ liệu này vừa được người khác cập nhật. Vui lòng tải lại trang và thử lại.");
    }
}