package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.*;
import com.example.namhoalu.repositories.entity.*;
import com.example.namhoalu.service.WarehouseSlipsService;
import com.example.namhoalu.service.model.warehouse_slips.*;
import jakarta.persistence.OptimisticLockException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class WarehouseSlipsServiceImpl implements WarehouseSlipsService {

    @Autowired
    private WarehouseSlipsRepository warehouseSlipsRepository;

    @Autowired
    private WarehouseSlipDetailsRepository warehouseSlipDetailsRepository;

    @Autowired
    private CustomersRepository customersRepository;

    @Autowired
    private ContractsRepository contractsRepository;

    @Autowired
    private BusinessTypesRepository businessTypesRepository;

    @Autowired
    private VehiclesRepository vehiclesRepository;

    @Autowired
    private RoutesRepository routesRepository;

    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private OrdersRepository ordersRepository;

    @Autowired
    private OrderDetailsRepository orderDetailsRepository;

    @Autowired
    private DispatchesRepository dispatchesRepository;

    @Autowired
    private DispatchDetailsRepository dispatchDetailsRepository;

    private WarehouseSlipsResponseDTO fromWarehouseSlipsEntityToResponseDTO(WarehouseSlipsEntity entity) {
        return WarehouseSlipsResponseDTO.builder()
                .id(entity.getId())
                .soChungTu(entity.getSoChungTu())
                .loai(entity.getLoai())
                .ngay(entity.getNgay())
                .maKhThue(entity.getKhachHangThue() != null ? entity.getKhachHangThue().getMaKh() : null)
                .tenKhThue(entity.getKhachHangThue() != null ? entity.getKhachHangThue().getTenKh() : null)
                .maKh(entity.getKhachHang() != null ? entity.getKhachHang().getMaKh() : null)
                .tenKh(entity.getKhachHang() != null ? entity.getKhachHang().getTenKh() : null)
                .maHdThueKho(entity.getHopDongThueKho() != null ? entity.getHopDongThueKho().getId() : null)
                .soHopDong(entity.getHopDongThueKho() != null ? entity.getHopDongThueKho().getSoHopDong() : null)
                .maNghiepVu(entity.getBusinessTypesEntity() != null ? entity.getBusinessTypesEntity().getMaNghiepVu() : null)
                .tenNghiepVu(entity.getBusinessTypesEntity() != null ? entity.getBusinessTypesEntity().getTenNghiepVu() : null)
                .noiNhanHang(entity.getNoiNhanHang())
                .noiDung(entity.getNoiDung())
                .soXe(entity.getVehiclesEntity() != null ? entity.getVehiclesEntity().getSoXe() : null)
                .cungDuongId(entity.getRoutesEntity() != null ? entity.getRoutesEntity().getId() : null)
                .tenCungDuong(entity.getRoutesEntity() != null ? entity.getRoutesEntity().getTenCungDuong() : null)
                .cuocPhi(entity.getCuocPhi())
                .isGiaoThang(entity.isGiaoThang())
                .isKhoDaXacNhan(entity.isKhoDaXacNhan())
                .donHangId(entity.getOrdersEntity() != null ? entity.getOrdersEntity().getId() : null)
                .dieuVanId(entity.getDispatchesEntity() != null ? entity.getDispatchesEntity().getId() : null)
                .lyDoHuy(entity.getLyDoHuy())
                .status(entity.getStatus())
                .createdDate(entity.getCreatedDate())
                .version(entity.getVersion())
                .build();
    }

    private WarehouseSlipDetailsResponseDTO fromWarehouseSlipDetailsEntityToResponseDTO(WarehouseSlipDetailsEntity warehouseSlipDetailsEntity) {
        return WarehouseSlipDetailsResponseDTO.builder()
                .id(warehouseSlipDetailsEntity.getId())
                .maHangHoa(warehouseSlipDetailsEntity.getProductsEntity().getMaHangHoa())
                .tenHangHoa(warehouseSlipDetailsEntity.getProductsEntity().getTenHangHoa())
                .soLuong(warehouseSlipDetailsEntity.getSoLuong())
                .khoiLuong(warehouseSlipDetailsEntity.getKhoiLuong())
                .donGia(warehouseSlipDetailsEntity.getDonGia())
                .donGiaBocXep(warehouseSlipDetailsEntity.getDonGiaBocXep())
                .quyCach(warehouseSlipDetailsEntity.getQuyCach())
                .soKien(warehouseSlipDetailsEntity.getSoKien())
                .chiTietDonHangId(warehouseSlipDetailsEntity.getOrderDetailsEntity() != null ? warehouseSlipDetailsEntity.getOrderDetailsEntity().getId() : null)
                .dieuVanChiTietId(warehouseSlipDetailsEntity.getDispatchDetailsEntity() != null ? warehouseSlipDetailsEntity.getDispatchDetailsEntity().getId() : null)
                .status(warehouseSlipDetailsEntity.getStatus())
                .createdDate(warehouseSlipDetailsEntity.getCreatedDate())
                .build();
    }


    private WarehouseSlipsWithDetailsResponseDTO fromWarehouseSlipsEntityToWarehouseSlipsWithDetailsResponseDTO(WarehouseSlipsEntity entity) {

        List<WarehouseSlipDetailsEntity> warehouseSlipDetailsEntities = entity.getWarehouseSlipDetailsEntities();

        List<WarehouseSlipDetailsResponseDTO> warehouseSlipDetailsResponseDTOS = warehouseSlipDetailsEntities.stream().map(this::fromWarehouseSlipDetailsEntityToResponseDTO).toList();

        return WarehouseSlipsWithDetailsResponseDTO.builder()
                .id(entity.getId())
                .soChungTu(entity.getSoChungTu())
                .loai(entity.getLoai())
                .ngay(entity.getNgay())
                .maKhThue(entity.getKhachHangThue() != null ? entity.getKhachHangThue().getMaKh() : null)
                .tenKhThue(entity.getKhachHangThue() != null ? entity.getKhachHangThue().getTenKh() : null)
                .maKh(entity.getKhachHang() != null ? entity.getKhachHang().getMaKh() : null)
                .tenKh(entity.getKhachHang() != null ? entity.getKhachHang().getTenKh() : null)
                .maHdThueKho(entity.getHopDongThueKho() != null ? entity.getHopDongThueKho().getId() : null)
                .soHopDong(entity.getHopDongThueKho() != null ? entity.getHopDongThueKho().getSoHopDong() : null)
                .maNghiepVu(entity.getBusinessTypesEntity() != null ? entity.getBusinessTypesEntity().getMaNghiepVu() : null)
                .tenNghiepVu(entity.getBusinessTypesEntity() != null ? entity.getBusinessTypesEntity().getTenNghiepVu() : null)
                .noiNhanHang(entity.getNoiNhanHang())
                .noiDung(entity.getNoiDung())
                .soXe(entity.getVehiclesEntity() != null ? entity.getVehiclesEntity().getSoXe() : null)
                .cungDuongId(entity.getRoutesEntity() != null ? entity.getRoutesEntity().getId() : null)
                .tenCungDuong(entity.getRoutesEntity() != null ? entity.getRoutesEntity().getTenCungDuong() : null)
                .cuocPhi(entity.getCuocPhi())
                .isGiaoThang(entity.isGiaoThang())
                .isKhoDaXacNhan(entity.isKhoDaXacNhan())
                .donHangId(entity.getOrdersEntity() != null ? entity.getOrdersEntity().getId() : null)
                .dieuVanId(entity.getDispatchesEntity() != null ? entity.getDispatchesEntity().getId() : null)
                .lyDoHuy(entity.getLyDoHuy())
                .status(entity.getStatus())
                .createdDate(entity.getCreatedDate())
                .version(entity.getVersion())
                .warehouseSlipDetailsResponseDTOS(warehouseSlipDetailsResponseDTOS)
                .build();
    }

    private void validateSearchRequest(WarehouseSlipsSearchRequestDTO searchRequestDTO) {
        if (StringUtils.hasText(searchRequestDTO.getLoai())) {
            String loai = searchRequestDTO.getLoai().trim().toUpperCase();
            if (!"N".equals(loai) && !"X".equals(loai)) {
                throw new BadRequestException("Loại phiếu chỉ được phép là 'N' (Nhập) hoặc 'X' (Xuất)");
            }
        }
        if (searchRequestDTO.getTuNgay() != null && searchRequestDTO.getDenNgay() != null
                && searchRequestDTO.getDenNgay().isBefore(searchRequestDTO.getTuNgay())) {
            throw new BadRequestException("Ngày kết thúc (denNgay) không được nhỏ hơn ngày bắt đầu (tuNgay)");
        }
    }

    private Page<WarehouseSlipsResponseDTO> findByStatus(WarehouseSlipsSearchRequestDTO searchRequestDTO, ActiveInactiveStatus status, Pageable pageable) {
        validateSearchRequest(searchRequestDTO);
        searchRequestDTO.setStatus(status);
        Page<WarehouseSlipsEntity> page = warehouseSlipsRepository.findWarehouseSlipsDynamic(searchRequestDTO, pageable);
        return page.map(this::fromWarehouseSlipsEntityToResponseDTO);
    }

    @Override
    public Page<WarehouseSlipsResponseDTO> findActiveWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable) {
        return findByStatus(searchRequestDTO, ActiveInactiveStatus.ACTIVE, pageable);
    }

    @Override
    public Page<WarehouseSlipsResponseDTO> findInactiveWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable) {
        return findByStatus(searchRequestDTO, ActiveInactiveStatus.INACTIVE, pageable);
    }

    @Override
    public WarehouseSlipsWithDetailsResponseDTO findAWarehouseSlip(String id) {
        WarehouseSlipsEntity warehouseSlipsEntity = warehouseSlipsRepository.findByIdAndStatus(id, ActiveInactiveStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu nhập xuất với id là " + id));
        return fromWarehouseSlipsEntityToWarehouseSlipsWithDetailsResponseDTO(warehouseSlipsEntity);
    }

    @Override
    public WarehouseSlipsWithDetailsResponseDTO createAWarehouseSlip(WarehouseSlipsCreateRequestDTO dto) {
        String loai = dto.getLoai().trim().toUpperCase();
        if ("N".equals(loai)) {
            return createImportSlip(dto);
        }
        if ("X".equals(loai)) {
            return createExportSlip(dto);
        }
        throw new BadRequestException("Loại phiếu chỉ được phép là 'N' (Nhập) hoặc 'X' (Xuất)");
    }

    // ==================== LUỒNG TẠO PHIẾU NHẬP (N) ====================
    private WarehouseSlipsWithDetailsResponseDTO createImportSlip(WarehouseSlipsCreateRequestDTO dto) {
        return saveWarehouseSlip(dto, "N");
    }

    // ==================== LUỒNG TẠO PHIẾU XUẤT (X) ====================
    private WarehouseSlipsWithDetailsResponseDTO createExportSlip(WarehouseSlipsCreateRequestDTO dto) {
        validateExportStock(dto.getMaKhThue().trim(), dto.getDetails(), null);
        return saveWarehouseSlip(dto, "X");
    }

    private void validateExportStock(String maKhThue, List<WarehouseSlipDetailsCreateRequestDTO> details, String excludeSlipId) {
        // 1. Cộng dồn tổng số lượng cần xuất theo từng mã hàng hóa
        Map<Integer, BigDecimal> tongXuatMap = new HashMap<>();
        for (WarehouseSlipDetailsCreateRequestDTO item : details) {
            Integer maHH = item.getMaHangHoa();
            BigDecimal current = tongXuatMap.getOrDefault(maHH, BigDecimal.ZERO);
            tongXuatMap.put(maHH, current.add(item.getSoLuong()));
        }

        // 2. Kiểm tra từng mã hàng hóa với tồn kho hiện tại (loại trừ phiếu đang sửa nếu là PUT)
        for (Integer maHH : tongXuatMap.keySet()) {
            BigDecimal tongXuat = tongXuatMap.get(maHH);

            ProductsEntity product = productsRepository.findById(maHH)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với mã: " + maHH));
            if (product.getStatus() == ActiveInactiveStatus.INACTIVE) {
                throw new BadRequestException("Hàng hóa '" + product.getTenHangHoa() + "' đã ngừng hoạt động");
            }

            BigDecimal tonHienTai = warehouseSlipDetailsRepository.calculateCurrentStockExcludingSlip(maKhThue, maHH, excludeSlipId);
            if (tongXuat.compareTo(tonHienTai) > 0) {
                throw new BadRequestException(
                        "Không đủ tồn kho cho hàng hóa '" + product.getTenHangHoa()
                                + "' (tồn hiện tại: " + tonHienTai + ", yêu cầu xuất: " + tongXuat + ")"
                );
            }
        }
    }

    // ==================== DÙNG CHUNG: CHECK FK & LƯU HEADER + DETAIL ====================
    private WarehouseSlipsWithDetailsResponseDTO saveWarehouseSlip(WarehouseSlipsCreateRequestDTO dto, String loai) {
        String maKhThue = dto.getMaKhThue().trim();

        // 1. Kiểm tra các khóa ngoại bắt buộc (đều phải ACTIVE)
        CustomersEntity khachHangThue = customersRepository.findByMaKhAndStatus(maKhThue, ActiveInactiveStatus.ACTIVE);
        if (khachHangThue == null) {
            throw new ResourceNotFoundException("Không tìm thấy khách hàng thuê kho đang hoạt động với mã: " + maKhThue);
        }

        ContractsEntity hopDong = contractsRepository.findById(dto.getMaHdThueKho())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hợp đồng thuê kho với id: " + dto.getMaHdThueKho()));
        if (hopDong.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hợp đồng thuê kho đã ngừng hoạt động hoặc đã thanh lý");
        }
        if (!hopDong.getCustomersEntity().getMaKh().equals(khachHangThue.getMaKh())) {
            throw new BadRequestException("Hợp đồng thuê kho không thuộc về khách hàng thuê kho " + maKhThue);
        }

        BusinessTypesEntity nghiepVu = businessTypesRepository.findByMaNghiepVuAndStatus(dto.getMaNghiepVu().trim(), ActiveInactiveStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nghiệp vụ đang hoạt động với mã: " + dto.getMaNghiepVu()));

        // 2. Kiểm tra các khóa ngoại tùy chọn (nếu FE có truyền)
        CustomersEntity khachHang = null;
        if (StringUtils.hasText(dto.getMaKh())) {
            khachHang = customersRepository.findByMaKhAndStatus(dto.getMaKh().trim(), ActiveInactiveStatus.ACTIVE);
            if (khachHang == null) {
                throw new ResourceNotFoundException("Không tìm thấy khách hàng đối tác đang hoạt động với mã: " + dto.getMaKh());
            }
        }

        VehiclesEntity xe = null;
        if (StringUtils.hasText(dto.getSoXe())) {
            xe = vehiclesRepository.findBySoXeAndStatus(dto.getSoXe().trim(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe đang hoạt động với số xe: " + dto.getSoXe()));
        }

        RoutesEntity cungDuong = null;
        if (dto.getCungDuongId() != null) {
            cungDuong = routesRepository.findByIdAndStatus(dto.getCungDuongId(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cung đường đang hoạt động với id: " + dto.getCungDuongId()));
        }

        OrdersEntity donHang = null;
        if (StringUtils.hasText(dto.getDonHangId())) {
            donHang = ordersRepository.findByIdAndStatus(dto.getDonHangId().trim(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng đang hoạt động với id: " + dto.getDonHangId()));
        }

        DispatchesEntity dieuVan = null;
        if (StringUtils.hasText(dto.getDieuVanId())) {
            dieuVan = dispatchesRepository.findByIdAndStatus(dto.getDieuVanId().trim(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu điều vận đang hoạt động với id: " + dto.getDieuVanId()));
        }

        // 3. Kiểm tra danh sách hàng hóa (tồn tại & ACTIVE) và chuẩn bị list detail

        List<WarehouseSlipDetailsEntity> detailEntities = new ArrayList<>();

        for (WarehouseSlipDetailsCreateRequestDTO item : dto.getDetails()) {
            ProductsEntity product = productsRepository.findById(item.getMaHangHoa())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với mã: " + item.getMaHangHoa()));
            if (product.getStatus() == ActiveInactiveStatus.INACTIVE) {
                throw new BadRequestException("Hàng hóa '" + product.getTenHangHoa() + "' đã ngừng hoạt động");
            }

            OrderDetailsEntity chiTietDonHang = null;
            if (item.getChiTietDonHangId() != null) {
                chiTietDonHang = orderDetailsRepository.findByIdAndStatus(item.getChiTietDonHangId(), ActiveInactiveStatus.ACTIVE)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chi tiết đơn hàng đang hoạt động với id: " + item.getChiTietDonHangId()));
            }

            DispatchDetailsEntity dieuVanChiTiet = null;
            if (item.getDieuVanChiTietId() != null) {
                dieuVanChiTiet = dispatchDetailsRepository.findById(item.getDieuVanChiTietId())
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chi tiết điều vận với id: " + item.getDieuVanChiTietId()));
            }

            WarehouseSlipDetailsEntity detail = WarehouseSlipDetailsEntity.builder()
                    .productsEntity(product)
                    .soLuong(item.getSoLuong())
                    .khoiLuong(item.getKhoiLuong())
                    .donGia(item.getDonGia())
                    .donGiaBocXep(item.getDonGiaBocXep())
                    .quyCach(StringUtils.hasText(item.getQuyCach()) ? item.getQuyCach().trim() : null)
                    .soKien(item.getSoKien())
                    .orderDetailsEntity(chiTietDonHang)
                    .dispatchDetailsEntity(dieuVanChiTiet)
                    .status(ActiveInactiveStatus.ACTIVE)
                    .build();
            detailEntities.add(detail);
        }

        // 4. Lưu Header (NHAPXUAT)
        WarehouseSlipsEntity header = WarehouseSlipsEntity.builder()
                .id(dto.getId())
                .soChungTu(StringUtils.hasText(dto.getSoChungTu()) ? dto.getSoChungTu().trim() : null)
                .loai(loai)
                .ngay(dto.getNgay())
                .khachHangThue(khachHangThue)
                .khachHang(khachHang)
                .hopDongThueKho(hopDong)
                .businessTypesEntity(nghiepVu)
                .noiNhanHang(StringUtils.hasText(dto.getNoiNhanHang()) ? dto.getNoiNhanHang().trim() : null)
                .noiDung(StringUtils.hasText(dto.getNoiDung()) ? dto.getNoiDung().trim() : null)
                .vehiclesEntity(xe)
                .routesEntity(cungDuong)
                .cuocPhi(dto.getCuocPhi())
                .isGiaoThang(dto.isGiaoThang())
                .isKhoDaXacNhan(dto.isKhoDaXacNhan())
                .ordersEntity(donHang)
                .dispatchesEntity(dieuVan)
                .status(ActiveInactiveStatus.ACTIVE)
                .build();

        WarehouseSlipsEntity savedHeader = warehouseSlipsRepository.save(header);

        // 5. Gắn Header vào từng Detail rồi lưu toàn bộ
        for (WarehouseSlipDetailsEntity detail : detailEntities) {
            detail.setWarehouseSlipsEntity(savedHeader);
        }
        List<WarehouseSlipDetailsEntity> savedDetails = warehouseSlipDetailsRepository.saveAll(detailEntities);
        savedHeader.setWarehouseSlipDetailsEntities(savedDetails);

        return fromWarehouseSlipsEntityToWarehouseSlipsWithDetailsResponseDTO(savedHeader);
    }

    // ==================== CẬP NHẬT PHIẾU NHẬP / XUẤT (PUT) ====================
    @Override
    public WarehouseSlipsWithDetailsResponseDTO updateAWarehouseSlip(String id, WarehouseSlipsUpdateRequestDTO dto) {
        WarehouseSlipsEntity existingSlip = warehouseSlipsRepository.findByIdAndStatus(id.trim(), ActiveInactiveStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu nhập xuất đang hoạt động với id là " + id));

        if (!existingSlip.getVersion().equals(dto.getVersion())) {
            throw new OptimisticLockException("Phiếu nhập/xuất đã được người khác cập nhật trước đó, vui lòng tải lại dữ liệu và thử lại!");
        }

        String loai = dto.getLoai().trim().toUpperCase();
        if ("N".equals(loai)) {
            return updateImportSlip(existingSlip, dto);
        }
        if ("X".equals(loai)) {
            return updateExportSlip(existingSlip, dto);
        }
        throw new BadRequestException("Loại phiếu chỉ được phép là 'N' (Nhập) hoặc 'X' (Xuất)");
    }

    private WarehouseSlipsWithDetailsResponseDTO updateImportSlip(WarehouseSlipsEntity existingSlip, WarehouseSlipsUpdateRequestDTO dto) {
        return applyUpdateWarehouseSlip(existingSlip, dto, "N");
    }

    private WarehouseSlipsWithDetailsResponseDTO updateExportSlip(WarehouseSlipsEntity existingSlip, WarehouseSlipsUpdateRequestDTO dto) {
        validateExportStock(dto.getMaKhThue().trim(), dto.getDetails(), existingSlip.getId());
        return applyUpdateWarehouseSlip(existingSlip, dto, "X");
    }

    private WarehouseSlipsWithDetailsResponseDTO applyUpdateWarehouseSlip(WarehouseSlipsEntity existingSlip, WarehouseSlipsUpdateRequestDTO dto, String loai) {
        String maKhThue = dto.getMaKhThue().trim();

        // 1. Kiểm tra các khóa ngoại bắt buộc (đều phải tồn tại & ACTIVE)
        CustomersEntity khachHangThue = customersRepository.findByMaKhAndStatus(maKhThue, ActiveInactiveStatus.ACTIVE);
        if (khachHangThue == null) {
            throw new ResourceNotFoundException("Không tìm thấy khách hàng thuê kho đang hoạt động với mã: " + maKhThue);
        }

        ContractsEntity hopDong = contractsRepository.findById(dto.getMaHdThueKho())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hợp đồng thuê kho với id: " + dto.getMaHdThueKho()));
        if (hopDong.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hợp đồng thuê kho đã ngừng hoạt động hoặc đã thanh lý");
        }
        if (!hopDong.getCustomersEntity().getMaKh().equals(khachHangThue.getMaKh())) {
            throw new BadRequestException("Hợp đồng thuê kho không thuộc về khách hàng thuê kho " + maKhThue);
        }

        BusinessTypesEntity nghiepVu = businessTypesRepository.findByMaNghiepVuAndStatus(dto.getMaNghiepVu().trim(), ActiveInactiveStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nghiệp vụ đang hoạt động với mã: " + dto.getMaNghiepVu()));

        // 2. Kiểm tra các khóa ngoại tùy chọn (nếu FE có truyền)
        CustomersEntity khachHang = null;
        if (StringUtils.hasText(dto.getMaKh())) {
            khachHang = customersRepository.findByMaKhAndStatus(dto.getMaKh().trim(), ActiveInactiveStatus.ACTIVE);
            if (khachHang == null) {
                throw new ResourceNotFoundException("Không tìm thấy khách hàng đối tác đang hoạt động với mã: " + dto.getMaKh());
            }
        }

        VehiclesEntity xe = null;
        if (StringUtils.hasText(dto.getSoXe())) {
            xe = vehiclesRepository.findBySoXeAndStatus(dto.getSoXe().trim(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe đang hoạt động với số xe: " + dto.getSoXe()));
        }

        RoutesEntity cungDuong = null;
        if (dto.getCungDuongId() != null) {
            cungDuong = routesRepository.findByIdAndStatus(dto.getCungDuongId(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cung đường đang hoạt động với id: " + dto.getCungDuongId()));
        }

        OrdersEntity donHang = null;
        if (StringUtils.hasText(dto.getDonHangId())) {
            donHang = ordersRepository.findByIdAndStatus(dto.getDonHangId().trim(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng đang hoạt động với id: " + dto.getDonHangId()));
        }

        DispatchesEntity dieuVan = null;
        if (StringUtils.hasText(dto.getDieuVanId())) {
            dieuVan = dispatchesRepository.findByIdAndStatus(dto.getDieuVanId().trim(), ActiveInactiveStatus.ACTIVE)
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu điều vận đang hoạt động với id: " + dto.getDieuVanId()));
        }

        // 3. Kiểm tra danh sách hàng hóa mới (tồn tại & ACTIVE) và chuẩn bị list detail mới
        List<WarehouseSlipDetailsEntity> newDetailEntities = new ArrayList<>();
        for (WarehouseSlipDetailsCreateRequestDTO item : dto.getDetails()) {
            ProductsEntity product = productsRepository.findById(item.getMaHangHoa())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với mã: " + item.getMaHangHoa()));
            if (product.getStatus() == ActiveInactiveStatus.INACTIVE) {
                throw new BadRequestException("Hàng hóa '" + product.getTenHangHoa() + "' đã ngừng hoạt động");
            }

            OrderDetailsEntity chiTietDonHang = null;
            if (item.getChiTietDonHangId() != null) {
                chiTietDonHang = orderDetailsRepository.findByIdAndStatus(item.getChiTietDonHangId(), ActiveInactiveStatus.ACTIVE)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chi tiết đơn hàng đang hoạt động với id: " + item.getChiTietDonHangId()));
            }

            DispatchDetailsEntity dieuVanChiTiet = null;
            if (item.getDieuVanChiTietId() != null) {
                dieuVanChiTiet = dispatchDetailsRepository.findById(item.getDieuVanChiTietId())
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chi tiết điều vận với id: " + item.getDieuVanChiTietId()));
            }

            WarehouseSlipDetailsEntity detail = WarehouseSlipDetailsEntity.builder()
                    .warehouseSlipsEntity(existingSlip)
                    .productsEntity(product)
                    .soLuong(item.getSoLuong())
                    .khoiLuong(item.getKhoiLuong())
                    .donGia(item.getDonGia())
                    .donGiaBocXep(item.getDonGiaBocXep())
                    .quyCach(StringUtils.hasText(item.getQuyCach()) ? item.getQuyCach().trim() : null)
                    .soKien(item.getSoKien())
                    .orderDetailsEntity(chiTietDonHang)
                    .dispatchDetailsEntity(dieuVanChiTiet)
                    .status(ActiveInactiveStatus.ACTIVE)
                    .build();
            newDetailEntities.add(detail);
        }

        // 4. Cập nhật Header (giữ nguyên Id và Status)
        existingSlip.setSoChungTu(StringUtils.hasText(dto.getSoChungTu()) ? dto.getSoChungTu().trim() : null);
        existingSlip.setLoai(loai);
        existingSlip.setNgay(dto.getNgay());
        existingSlip.setKhachHangThue(khachHangThue);
        existingSlip.setKhachHang(khachHang);
        existingSlip.setHopDongThueKho(hopDong);
        existingSlip.setBusinessTypesEntity(nghiepVu);
        existingSlip.setNoiNhanHang(StringUtils.hasText(dto.getNoiNhanHang()) ? dto.getNoiNhanHang().trim() : null);
        existingSlip.setNoiDung(StringUtils.hasText(dto.getNoiDung()) ? dto.getNoiDung().trim() : null);
        existingSlip.setVehiclesEntity(xe);
        existingSlip.setRoutesEntity(cungDuong);
        existingSlip.setCuocPhi(dto.getCuocPhi());
        existingSlip.setGiaoThang(dto.isGiaoThang());
        existingSlip.setKhoDaXacNhan(dto.isKhoDaXacNhan());
        existingSlip.setOrdersEntity(donHang);
        existingSlip.setDispatchesEntity(dieuVan);

        WarehouseSlipsEntity savedHeader = warehouseSlipsRepository.saveAndFlush(existingSlip);

        // 5. Soft-delete toàn bộ Detail cũ của phiếu rồi lưu list Detail mới
        if (existingSlip.getWarehouseSlipDetailsEntities() != null && !existingSlip.getWarehouseSlipDetailsEntities().isEmpty()) {
            for (WarehouseSlipDetailsEntity oldDetail : existingSlip.getWarehouseSlipDetailsEntities()) {
                oldDetail.setStatus(ActiveInactiveStatus.INACTIVE);
            }
            warehouseSlipDetailsRepository.saveAll(existingSlip.getWarehouseSlipDetailsEntities());
        }

        List<WarehouseSlipDetailsEntity> savedNewDetails = warehouseSlipDetailsRepository.saveAll(newDetailEntities);
        savedHeader.setWarehouseSlipDetailsEntities(savedNewDetails);

        return fromWarehouseSlipsEntityToWarehouseSlipsWithDetailsResponseDTO(savedHeader);
    }

    // ==================== XÓA MỀM PHIẾU NHẬP / XUẤT (DELETE) ====================
    @Override
    public void deleteAWarehouseSlip(String id, String lyDoHuy) {
        WarehouseSlipsEntity existingSlip = warehouseSlipsRepository.findByIdAndStatus(id.trim(), ActiveInactiveStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu nhập xuất đang hoạt động với id là " + id));

        // Nếu là phiếu nhập ('N') -> kiểm tra tồn kho sau khi bỏ phiếu này ra không được bị âm
        if ("N".equalsIgnoreCase(existingSlip.getLoai())) {
            validateDeleteImportSlip(existingSlip);
        }

        // Phiếu xuất ('X') hoặc phiếu nhập đã hợp lệ -> soft-delete Detail trước, Header sau
        if (existingSlip.getWarehouseSlipDetailsEntities() != null && !existingSlip.getWarehouseSlipDetailsEntities().isEmpty()) {
            for (WarehouseSlipDetailsEntity detail : existingSlip.getWarehouseSlipDetailsEntities()) {
                detail.setStatus(ActiveInactiveStatus.INACTIVE);
            }
            warehouseSlipDetailsRepository.saveAll(existingSlip.getWarehouseSlipDetailsEntities());
        }

        existingSlip.setStatus(ActiveInactiveStatus.INACTIVE);
        if (StringUtils.hasText(lyDoHuy)) {
            existingSlip.setLyDoHuy(lyDoHuy.trim());
        }
        warehouseSlipsRepository.save(existingSlip);
    }

    private void validateDeleteImportSlip(WarehouseSlipsEntity importSlip) {
        if (importSlip.getWarehouseSlipDetailsEntities() == null || importSlip.getWarehouseSlipDetailsEntities().isEmpty()) {
            return;
        }

        String maKhThue = importSlip.getKhachHangThue().getMaKh();
        Set<Integer> checkedProductIds = new HashSet<>();

        for (WarehouseSlipDetailsEntity detail : importSlip.getWarehouseSlipDetailsEntities()) {
            if (detail.getStatus() != ActiveInactiveStatus.ACTIVE) {
                continue;
            }
            Integer maHH = detail.getProductsEntity().getMaHangHoa();
            if (!checkedProductIds.add(maHH)) {
                continue;
            }

            BigDecimal tonSauKhiXoa = warehouseSlipDetailsRepository.calculateCurrentStockExcludingSlip(
                    maKhThue, maHH, importSlip.getId()
            );
            if (tonSauKhiXoa.compareTo(BigDecimal.ZERO) < 0) {
                throw new BadRequestException(
                        "Không thể xóa phiếu nhập vì hàng hóa '" + detail.getProductsEntity().getTenHangHoa()
                                + "' đã được xuất kho (tồn kho sau khi xóa sẽ bị âm: " + tonSauKhiXoa + ")"
                );
            }
        }
    }

    // ==================== TRA CỨU TỒN KHO HIỆN TẠI (GET STOCK) ====================
    @Override
    public InventoryStockResponseDTO getCurrentStock(String maKhThue, Integer maHangHoa) {
        String trimmedMaKhThue = maKhThue.trim();

        CustomersEntity khachHangThue = customersRepository.findByMaKhAndStatus(trimmedMaKhThue, ActiveInactiveStatus.ACTIVE);
        if (khachHangThue == null) {
            throw new ResourceNotFoundException("Không tìm thấy khách hàng thuê kho đang hoạt động với mã: " + trimmedMaKhThue);
        }

        ProductsEntity product = productsRepository.findById(maHangHoa)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với mã: " + maHangHoa));
        if (product.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hàng hóa '" + product.getTenHangHoa() + "' đã ngừng hoạt động");
        }

        BigDecimal soLuongTon = warehouseSlipDetailsRepository.calculateCurrentStock(trimmedMaKhThue, maHangHoa);

        return InventoryStockResponseDTO.builder()
                .maKhThue(khachHangThue.getMaKh())
                .tenKhThue(khachHangThue.getTenKh())
                .maHangHoa(product.getMaHangHoa())
                .tenHangHoa(product.getTenHangHoa())
                .donViTinh(StringUtils.hasText(product.getDonViTinh()) ? product.getDonViTinh() : "")
                .soLuongTon(soLuongTon)
                .build();
    }

    // ==================== BÁO CÁO NHẬP - XUẤT - TỒN (NXT) ====================
    @Override
    public List<InventoryNxtReportResponseDTO> getNxtReport(String maKhThue, LocalDateTime tuNgay, LocalDateTime denNgay) {
        if (denNgay.isBefore(tuNgay)) {
            throw new BadRequestException("Ngày kết thúc (denNgay) không được nhỏ hơn ngày bắt đầu (tuNgay)");
        }

        String trimmedMaKhThue = maKhThue.trim();
        CustomersEntity khachHangThue = customersRepository.findByMaKhAndStatus(trimmedMaKhThue, ActiveInactiveStatus.ACTIVE);
        if (khachHangThue == null) {
            throw new ResourceNotFoundException("Không tìm thấy khách hàng thuê kho đang hoạt động với mã: " + trimmedMaKhThue);
        }

        return warehouseSlipDetailsRepository.getNxtReport(trimmedMaKhThue, tuNgay, denNgay);
    }
}

/*
===============================================================================
LUỒNG CHẠY TỔNG THỂ CỦA PHIẾU NHẬP / XUẤT KHO (WarehouseSlipsServiceImpl)
===============================================================================

1. TÌM KIẾM DANH SÁCH (GET /api/users/warehouse-slips & /inactive):
   - Controller nhận searchRequestDTO + Pageable -> gọi findActiveWarehouseSlipsDynamic / findInactiveWarehouseSlipsDynamic.
   - Service validate:
       + loai (nếu có) chỉ được là 'N' hoặc 'X'.
       + denNgay >= tuNgay (nếu truyền cả 2).
   - Ép cứng status = ACTIVE (hoặc INACTIVE) để client không tự lách qua query param.
   - Gọi WarehouseSlipsRepositoryCustomImpl (native SQL + parameter binding + OFFSET/FETCH phân trang SQL Server).
   - Map Page<WarehouseSlipsEntity> -> Page<WarehouseSlipsResponseDTO> (chỉ trả Header, không load list chi tiết để tránh N+1).

2. XEM CHI TIẾT 1 PHIẾU (GET /api/users/warehouse-slips/{id}):
   - Tìm phiếu theo id + status = ACTIVE (không thấy -> 404 ResourceNotFoundException).
   - Map toàn bộ Header + lọc các dòng NHAPXUAT_CHITIET có status = ACTIVE -> trả WarehouseSlipsWithDetailsResponseDTO.

3. TẠO PHIẾU NHẬP / XUẤT MASTER-DETAIL (POST /api/users/warehouse-slips):
   - Toàn bộ chạy trong @Transactional -> lỗi ở bất kỳ bước nào sẽ rollback cả Header lẫn Detail.
   - Kiểm tra loai -> tách thành 2 nhánh rõ ràng:
       + Nếu loai = "N" (Phiếu Nhập): gọi createImportSlip() -> đi thẳng vào saveWarehouseSlip(dto, "N").
       + Nếu loai = "X" (Phiếu Xuất): gọi createExportSlip():
           * Chạy validateExportStock(dto):
             - Dùng HashMap cộng dồn tổng số lượng muốn xuất theo từng mã hàng hóa (tránh lách tồn kho khi 1 phiếu có nhiều dòng trùng MaHH).
             - Với từng MaHH: kiểm tra hàng hóa tồn tại & ACTIVE, gọi calculateCurrentStock(maKhThue, maHH) (= tổng SL Nhập - tổng SL Xuất của các phiếu ACTIVE).
             - Nếu tongXuat > tonHienTai -> ném 400 BadRequestException chặn lại.
           * Đủ tồn kho -> gọi saveWarehouseSlip(dto, "X").
   - Trong saveWarehouseSlip(dto, loai):
       + Bước 1: Check FK bắt buộc (KH thuê kho, Hợp đồng thuê kho phải ACTIVE & thuộc đúng KH thuê kho đó, Nghiệp vụ ACTIVE).
       + Bước 2: Check FK tùy chọn nếu FE có gửi (KH đối tác, Xe, Cung đường đều phải ACTIVE).
       + Bước 3: Duyệt mảng details -> check từng MaHH tồn tại & ACTIVE, build sẵn list WarehouseSlipDetailsEntity.
       + Bước 4:  Header (NHAPXUAT) và save().
       + Bước 5: Gắn savedHeader vào từng dòng Detail rồi saveAll() -> map trả về WarehouseSlipsWithDetailsResponseDTO (201 Created).

4. CẬP NHẬT PHIẾU NHẬP / XUẤT (PUT /api/users/warehouse-slips/{id}):
   - Tìm phiếu theo id + status = ACTIVE (không thấy -> 404 ResourceNotFoundException). Không cho phép sửa id.
   - Tách 2 nhánh theo loai mới:
       + Nếu loai = "N": gọi updateImportSlip() -> đi thẳng vào applyUpdateWarehouseSlip().
       + Nếu loai = "X": gọi updateExportSlip() -> chạy validateExportStock(..., excludeSlipId = id) để tính tồn kho loại trừ chính phiếu đang sửa; vượt tồn -> 400 BadRequestException.
   - Trong applyUpdateWarehouseSlip():
       + Bước 1-2: Check toàn bộ FK bắt buộc & tùy chọn đều tồn tại và ACTIVE (hợp đồng phải thuộc đúng KH thuê kho).
       + Bước 3: Check từng MaHH trong details mới đều tồn tại & ACTIVE.
       + Bước 4: Cập nhật các trường của Header (giữ nguyên id & status) rồi save().
       + Bước 5: Đánh dấu INACTIVE toàn bộ các dòng Detail cũ của phiếu -> saveAll() list Detail mới -> trả về WarehouseSlipsWithDetailsResponseDTO (200 OK).

5. XÓA MỀM PHIẾU NHẬP / XUẤT (DELETE /api/users/warehouse-slips/{id}):
   - Tìm phiếu theo id + status = ACTIVE (không thấy -> 404 ResourceNotFoundException).
   - Nếu loai = "N" (Phiếu Nhập): gọi validateDeleteImportSlip() -> dùng calculateCurrentStockExcludingSlip(maKhThue, maHH, id) kiểm tra từng mã hàng hóa ACTIVE trong phiếu; nếu tồn sau khi xóa < 0 -> ném 400 BadRequestException chặn lại.
   - Nếu loai = "X" (Phiếu Xuất): không ảnh hưởng âm tồn kho -> bỏ qua bước check tồn.
   - Soft-delete theo thứ tự: đánh dấu INACTIVE toàn bộ Detail trước (saveAll) -> sau đó đánh dấu INACTIVE Header (+ lưu lyDoHuy nếu có) và save() -> trả 204 No Content.

6. TRA CỨU TỒN KHO HIỆN TẠI (GET /api/users/inventory/stock?maKhThue=...&maHangHoa=...):
   - Kiểm tra maKhThue & maHangHoa tồn tại và ACTIVE.
   - Tận dụng trực tiếp calculateCurrentStock(maKhThue, maHangHoa) (= tổng SL Nhập - tổng SL Xuất của các phiếu & chi tiết ACTIVE).
   - Trả về InventoryStockResponseDTO (200 OK).

7. BÁO CÁO NHẬP - XUẤT - TỒN (GET /api/users/reports/nxt?maKhThue=...&tuNgay=...&denNgay=...):
   - Kiểm tra denNgay >= tuNgay và maKhThue tồn tại + ACTIVE.
   - Gọi WarehouseSlipDetailsRepositoryCustomImpl.getNxtReport(): 1 câu SQL GROUP BY theo từng hàng hóa tính TonDauKy (< tuNgay), NhapTrongKy (BETWEEN tuNgay AND denNgay, Loai = 'N'), XuatTrongKy (BETWEEN tuNgay AND denNgay, Loai = 'X'), sau đó tính TonCuoiKy = TonDauKy + NhapTrongKy - XuatTrongKy.
   - Trả về List<InventoryNxtReportResponseDTO> (200 OK).
*/
