package com.example.namhoalu.service.impl;

import com.example.namhoalu.repositories.ContractsRepository;
import com.example.namhoalu.repositories.entity.ContractsEntity;
import com.example.namhoalu.service.ContractsService;
import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional
public class ContractsServiceImpl implements ContractsService {

    @Autowired
    private ContractsRepository contractsRepository;

    private ContractsResponseDTO fromContractsEntityToResponseDTO(ContractsEntity contractsEntity) {
        ContractsResponseDTO contractsResponseDTO = ContractsResponseDTO.builder().soHopDong(contractsEntity.getSoHopDong()).ngay(contractsEntity.getNgay()).maKh(contractsEntity.getCustomersEntity().getMaKh()).tenKh(contractsEntity.getCustomersEntity().getTenKh()).noiDung(StringUtils.hasText(contractsEntity.getNoiDung()) ? contractsEntity.getNoiDung() : "").dienTich(contractsEntity.getDienTich()).khoiLuongMotMetVuong(contractsEntity.getKhoiLuongMotMetVuong()).giaThue(contractsEntity.getGiaThue()).giaThueVuotMotMetVuong(contractsEntity.getGiaThueVuotMotMetVuong()).chiPhiNhap(contractsEntity.getChiPhiNhap()).chiPhiXuat(contractsEntity.getChiPhiXuat()).tuNgay(contractsEntity.getTuNgay()).denNgay(contractsEntity.getDenNgay()).ngayThanhLy(contractsEntity.getNgayThanhLy()).status(contractsEntity.getStatus()).build();
        return contractsResponseDTO;
    }

    public List<ContractsResponseDTO> findContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO) {
        List<ContractsEntity> contractsEntities = contractsRepository.findContractsDynamic(contractsSearchRequestDTO);
        return contractsEntities.stream().map(this::fromContractsEntityToResponseDTO).toList();
    }
}
