package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.ContractsRepository;
import com.example.namhoalu.repositories.CustomersRepository;
import com.example.namhoalu.repositories.entity.ContractsEntity;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.ContractsService;
import com.example.namhoalu.service.model.contracts.ContractsCreateRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsUpdateRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Service
@Transactional
public class ContractsServiceImpl implements ContractsService {

    @Autowired
    private ContractsRepository contractsRepository;

    @Autowired
    private CustomersRepository customersRepository;

    private ContractsResponseDTO fromContractsEntityToResponseDTO(ContractsEntity contractsEntity) {
        ContractsResponseDTO contractsResponseDTO = ContractsResponseDTO.builder().id(contractsEntity.getId()).soHopDong(contractsEntity.getSoHopDong()).ngay(contractsEntity.getNgay()).maKh(contractsEntity.getCustomersEntity().getMaKh()).tenKh(contractsEntity.getCustomersEntity().getTenKh()).noiDung(StringUtils.hasText(contractsEntity.getNoiDung()) ? contractsEntity.getNoiDung() : "").dienTich(contractsEntity.getDienTich()).khoiLuongMotMetVuong(contractsEntity.getKhoiLuongMotMetVuong()).giaThue(contractsEntity.getGiaThue()).giaThueVuotMotMetVuong(contractsEntity.getGiaThueVuotMotMetVuong()).chiPhiNhap(contractsEntity.getChiPhiNhap()).chiPhiXuat(contractsEntity.getChiPhiXuat()).tuNgay(contractsEntity.getTuNgay()).denNgay(contractsEntity.getDenNgay()).ngayThanhLy(contractsEntity.getNgayThanhLy()).status(contractsEntity.getStatus()).build();
        return contractsResponseDTO;
    }

    @Override
    public Page<ContractsResponseDTO> findActiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, Pageable pageable) {
        contractsSearchRequestDTO.setStatus(ActiveInactiveStatus.ACTIVE);

        Page<ContractsEntity> contractsEntityPage = contractsRepository.findContractsDynamic(contractsSearchRequestDTO, pageable);
        return contractsEntityPage.map(this::fromContractsEntityToResponseDTO);

    }

    @Override
    public ContractsResponseDTO findAContract(Integer id) {
        ContractsEntity contractsEntity = contractsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hợp đồng thuê kho với id là: " + id));

        if (contractsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hợp đồng vừa tìm đã xóa hoặc không còn hiệu lực");
        }

        return fromContractsEntityToResponseDTO(contractsEntity);
    }

    @Override
    public Page<ContractsResponseDTO> findInactiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, Pageable pageable) {
        contractsSearchRequestDTO.setStatus(ActiveInactiveStatus.INACTIVE);
        Page<ContractsEntity> contractsEntityPage = contractsRepository.findContractsDynamic(contractsSearchRequestDTO, pageable);
        return contractsEntityPage.map(this::fromContractsEntityToResponseDTO);
    }

    @Override
    public Page<ContractsResponseDTO> findLiquidatedContract(Pageable pageable) {
        Page<ContractsEntity> contractsEntityPage = contractsRepository.findByNgayThanhLyNotNull(pageable);
        return contractsEntityPage.map(this::fromContractsEntityToResponseDTO);
    }

    @Override
    public ContractsResponseDTO createAContract(ContractsCreateRequestDTO contractsCreateRequestDTO) {

        if (contractsRepository.existsBySoHopDong(contractsCreateRequestDTO.getSoHopDong())) {
            throw new DuplicateResourceException("Số hợp đồng này đã tồn tại, vui lòng nhập số hợp đồng khác");
        }

        CustomersEntity customersEntityReferencesTo = customersRepository.findByMaKhAndStatus(contractsCreateRequestDTO.getMaKh(), ActiveInactiveStatus.ACTIVE);

        if (customersEntityReferencesTo == null) {
            throw new ResourceNotFoundException("Không tồn tại mã khách hàng với id là" + contractsCreateRequestDTO.getMaKh());
        }

        ContractsEntity contractsEntity = ContractsEntity.builder().soHopDong(contractsCreateRequestDTO.getSoHopDong()).ngay(contractsCreateRequestDTO.getNgay()).customersEntity(customersEntityReferencesTo).noiDung(contractsCreateRequestDTO.getNoiDung()).dienTich(contractsCreateRequestDTO.getDienTich()).khoiLuongMotMetVuong(contractsCreateRequestDTO.getKhoiLuongMotMetVuong()).giaThue(contractsCreateRequestDTO.getGiaThue()).giaThueVuotMotMetVuong(contractsCreateRequestDTO.getGiaThueVuotMotMetVuong()).chiPhiNhap(contractsCreateRequestDTO.getChiPhiNhap()).chiPhiXuat(contractsCreateRequestDTO.getChiPhiXuat()).tuNgay(contractsCreateRequestDTO.getTuNgay()).denNgay(contractsCreateRequestDTO.getDenNgay()).build();

        ContractsEntity saved = contractsRepository.save(contractsEntity);
        return fromContractsEntityToResponseDTO(saved);
    }

    @Override
    public ContractsResponseDTO updateAContract(Integer id, ContractsUpdateRequestDTO contractsUpdateRequestDTO) {
        ContractsEntity contractsEntity = contractsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hợp đồng thuê kho với id là: " + id));

        if (contractsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hợp đồng vừa tìm đã xóa hoặc không còn hiệu lực");
        }
        CustomersEntity customersEntityReferencesTo = customersRepository.findByMaKhAndStatus(contractsUpdateRequestDTO.getMaKh(), ActiveInactiveStatus.ACTIVE);

        if (customersEntityReferencesTo == null) {
            throw new ResourceNotFoundException("Không tồn tại mã khách hàng với id là" + contractsUpdateRequestDTO.getMaKh());
        }

        contractsEntity.setNgay(contractsUpdateRequestDTO.getNgay());
        contractsEntity.setCustomersEntity(customersEntityReferencesTo);
        contractsEntity.setNoiDung(contractsUpdateRequestDTO.getNoiDung());
        contractsEntity.setDienTich(contractsUpdateRequestDTO.getDienTich());
        contractsEntity.setKhoiLuongMotMetVuong(contractsUpdateRequestDTO.getKhoiLuongMotMetVuong());
        contractsEntity.setGiaThue(contractsUpdateRequestDTO.getGiaThue());
        contractsEntity.setGiaThueVuotMotMetVuong(contractsUpdateRequestDTO.getGiaThueVuotMotMetVuong());
        contractsEntity.setChiPhiNhap(contractsUpdateRequestDTO.getChiPhiNhap());
        contractsEntity.setChiPhiXuat(contractsUpdateRequestDTO.getChiPhiXuat());
        contractsEntity.setTuNgay(contractsUpdateRequestDTO.getTuNgay());
        contractsEntity.setDenNgay(contractsUpdateRequestDTO.getDenNgay());

        ContractsEntity saved = contractsRepository.save(contractsEntity);
        return fromContractsEntityToResponseDTO(saved);
    }

    @Override
    public ContractsResponseDTO liquidateAContract(Integer id, LocalDateTime ngayThanhLy) {
        ContractsEntity contractsEntity = contractsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hợp đồng thuê kho với id là: " + id));

        if (contractsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hợp đồng vừa tìm đã xóa hoặc không còn hiệu lực");
        }
        if (ngayThanhLy == null) {
            throw new BadRequestException("Vui lòng nhập ngày thanh lý hợp đồng");
        }

        if (contractsEntity.getTuNgay() != null && ngayThanhLy.isBefore(contractsEntity.getTuNgay())) {
            throw new BadRequestException("Ngày thanh lý không được nhỏ hơn ngày bắt đầu");
        }

        contractsEntity.setNgayThanhLy(ngayThanhLy);
        contractsEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        ContractsEntity saved = contractsRepository.save(contractsEntity);
        return fromContractsEntityToResponseDTO(saved);
    }

    @Override
    public void deleteAContract(Integer id) {
        ContractsEntity contractsEntity = contractsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hợp đồng thuê kho với id là: " + id));

        if (contractsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hợp đồng vừa tìm đã xóa hoặc không còn hiệu lực");
        }
        contractsEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        contractsRepository.save(contractsEntity);
    }
}
