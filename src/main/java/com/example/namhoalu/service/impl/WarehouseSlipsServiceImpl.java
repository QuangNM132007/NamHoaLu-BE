package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.WarehouseSlipsRepository;
import com.example.namhoalu.repositories.entity.WarehouseSlipDetailsEntity;
import com.example.namhoalu.repositories.entity.WarehouseSlipsEntity;
import com.example.namhoalu.service.WarehouseSlipsService;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipDetailsResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsSearchRequestDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsWithDetailsResponseDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional
public class WarehouseSlipsServiceImpl implements WarehouseSlipsService {

    @Autowired
    private WarehouseSlipsRepository warehouseSlipsRepository;

    private WarehouseSlipsResponseDTO fromEntityToResponseDTO(WarehouseSlipsEntity entity) {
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
                .donHangId(entity.getDonHangId())
                .dieuVanId(entity.getDieuVanId())
                .lyDoHuy(entity.getLyDoHuy())
                .status(entity.getStatus())
                .createdDate(entity.getCreatedDate())
                .build();
    }

    private WarehouseSlipDetailsResponseDTO fromWarehouseSlipDetailsEntityToResponseDTO(WarehouseSlipDetailsEntity warehouseSlipDetailsEntity) {
        return WarehouseSlipDetailsResponseDTO.builder().id(warehouseSlipDetailsEntity.getId()).maHangHoa(warehouseSlipDetailsEntity.getProductsEntity().getMaHangHoa()).tenHangHoa(warehouseSlipDetailsEntity.getProductsEntity().getTenHangHoa()).soLuong(warehouseSlipDetailsEntity.getSoLuong()).khoiLuong(warehouseSlipDetailsEntity.getKhoiLuong()).donGia(warehouseSlipDetailsEntity.getDonGia()).donGiaBocXep(warehouseSlipDetailsEntity.getDonGiaBocXep()).quyCach(warehouseSlipDetailsEntity.getQuyCach()).soKien(warehouseSlipDetailsEntity.getSoKien()).chiTietDonHangId(warehouseSlipDetailsEntity.getChiTietDonHangId()).dieuVanChiTietId(warehouseSlipDetailsEntity.getDieuVanChiTietId()).status(warehouseSlipDetailsEntity.getStatus()).createdDate(warehouseSlipDetailsEntity.getCreatedDate()).build();
    }


    private WarehouseSlipsWithDetailsResponseDTO fromEntityToWarehouseSlipsWithDetailsResponseDTO(WarehouseSlipsEntity entity) {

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
                .donHangId(entity.getDonHangId())
                .dieuVanId(entity.getDieuVanId())
                .lyDoHuy(entity.getLyDoHuy())
                .status(entity.getStatus())
                .createdDate(entity.getCreatedDate())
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
        return page.map(this::fromEntityToResponseDTO);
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
        return fromEntityToWarehouseSlipsWithDetailsResponseDTO(warehouseSlipsEntity);
    }
}
