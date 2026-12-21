package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.ProductGroupsRepository;
import com.example.namhoalu.repositories.ProductsRepository;
import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.ProductsService;
import com.example.namhoalu.service.model.products.ProductsCreateRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import com.example.namhoalu.service.model.products.ProductsUpdateRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;

@Service
@Transactional
public class ProductsServiceImpl implements ProductsService {
    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private ProductGroupsRepository productGroupsRepository;

    private ProductsResponseDTO fromProductsEntityToResponseDTO(ProductsEntity productsEntity) {
        return ProductsResponseDTO.builder()
                .maHangHoa(productsEntity.getMaHangHoa())
                .tenHangHoa(productsEntity.getTenHangHoa())
                .donViTinh(StringUtils.hasText(productsEntity.getDonViTinh()) ? productsEntity.getDonViTinh() : "")
                .dai(productsEntity.getDai() != null ? productsEntity.getDai() : BigDecimal.ZERO)
                .rong(productsEntity.getRong() != null ? productsEntity.getRong() : BigDecimal.ZERO)
                .cao(productsEntity.getCao() != null ? productsEntity.getCao() : BigDecimal.ZERO)
                .khoiLuong(productsEntity.getKhoiLuong() != null ? productsEntity.getKhoiLuong() : BigDecimal.ZERO)
                .gia(productsEntity.getGia() != null ? productsEntity.getGia() : BigDecimal.ZERO)
                .maNhomHangHoa(productsEntity.getProductGroupsEntity().getMaNhomHangHoa())
                .tenNhomHangHoa(StringUtils.hasText(productsEntity.getProductGroupsEntity().getTenNhomHangHoa()) ? productsEntity.getProductGroupsEntity().getTenNhomHangHoa() : "")
                .status(productsEntity.getStatus())
                .build();
    }

    @Override
    public Page<ProductsResponseDTO> findActiveProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, Pageable pageable) {
        productsSearchRequestDTO.setStatus(ActiveInactiveStatus.ACTIVE);
        Page<ProductsEntity> productsEntityPage = productsRepository.findProductsDynamic(productsSearchRequestDTO, pageable);
        return productsEntityPage.map(this::fromProductsEntityToResponseDTO);
    }

    @Override
    public Page<ProductsResponseDTO> findInactiveProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, Pageable pageable) {
        productsSearchRequestDTO.setStatus(ActiveInactiveStatus.INACTIVE);
        Page<ProductsEntity> productsEntityPage = productsRepository.findProductsDynamic(productsSearchRequestDTO, pageable);
        return productsEntityPage.map(this::fromProductsEntityToResponseDTO);
    }

    @Override
    public ProductsResponseDTO findAProduct(Integer id) {
        ProductsEntity productsEntity = productsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa có id là " + id));
        if (productsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Hàng hóa vừa tìm đã bị xóa hoặc không còn hoạt động");
        }
        return fromProductsEntityToResponseDTO(productsEntity);
    }

    @Override
    public ProductsResponseDTO createAProduct(ProductsCreateRequestDTO productsCreateRequestDTO) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(productsCreateRequestDTO.getMaNhomHangHoa()).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa với id là " + productsCreateRequestDTO.getMaNhomHangHoa()));

        if (productGroupsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Không được gán hàng hóa vào nhóm đã ngừng hoạt động");
        }

        ProductsEntity productsEntity = ProductsEntity.builder()
                .tenHangHoa(productsCreateRequestDTO.getTenHangHoa().trim())
                .donViTinh(StringUtils.hasText(productsCreateRequestDTO.getDonViTinh()) ? productsCreateRequestDTO.getDonViTinh().trim() : "")
                .dai(productsCreateRequestDTO.getDai() != null ? productsCreateRequestDTO.getDai() : BigDecimal.ZERO)
                .rong(productsCreateRequestDTO.getRong() != null ? productsCreateRequestDTO.getRong() : BigDecimal.ZERO)
                .cao(productsCreateRequestDTO.getCao() != null ? productsCreateRequestDTO.getCao() : BigDecimal.ZERO)
                .khoiLuong(productsCreateRequestDTO.getKhoiLuong() != null ? productsCreateRequestDTO.getKhoiLuong() : BigDecimal.ZERO)
                .gia(productsCreateRequestDTO.getGia() != null ? productsCreateRequestDTO.getGia() : BigDecimal.ZERO)
                .productGroupsEntity(productGroupsEntity)
                .build();

        ProductsEntity saved = productsRepository.save(productsEntity);
        return fromProductsEntityToResponseDTO(saved);
    }

    @Override
    public ProductsResponseDTO updateAProduct(Integer id, ProductsUpdateRequestDTO productsUpdateRequestDTO) {
        ProductsEntity productsEntity = productsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với id là " + id));

        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(productsUpdateRequestDTO.getMaNhomHangHoa()).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa với id là " + productsUpdateRequestDTO.getMaNhomHangHoa()));

        if (productGroupsEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Không được gán hàng hóa vào nhóm đã ngừng hoạt động");
        }

        productsEntity.setTenHangHoa(productsUpdateRequestDTO.getTenHangHoa().trim());
        productsEntity.setDonViTinh(StringUtils.hasText(productsUpdateRequestDTO.getDonViTinh()) ? productsUpdateRequestDTO.getDonViTinh().trim() : "");
        productsEntity.setDai(productsUpdateRequestDTO.getDai() != null ? productsUpdateRequestDTO.getDai() : BigDecimal.ZERO);
        productsEntity.setRong(productsUpdateRequestDTO.getRong() != null ? productsUpdateRequestDTO.getRong() : BigDecimal.ZERO);
        productsEntity.setCao(productsUpdateRequestDTO.getCao() != null ? productsUpdateRequestDTO.getCao() : BigDecimal.ZERO);
        productsEntity.setKhoiLuong(productsUpdateRequestDTO.getKhoiLuong() != null ? productsUpdateRequestDTO.getKhoiLuong() : BigDecimal.ZERO);
        productsEntity.setGia(productsUpdateRequestDTO.getGia() != null ? productsUpdateRequestDTO.getGia() : BigDecimal.ZERO);
        productsEntity.setProductGroupsEntity(productGroupsEntity);


        ProductsEntity saved = productsRepository.save(productsEntity);
        return fromProductsEntityToResponseDTO(saved);
    }

    @Override
    public void deleteAProduct(Integer id) {
        ProductsEntity productsEntity = productsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với id là " + id));

        productsEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        productsRepository.save(productsEntity);
    }
}
