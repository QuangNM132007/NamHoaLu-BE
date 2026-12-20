package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.ProductGroupsRepository;
import com.example.namhoalu.repositories.ProductsRepository;
import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.ProductGroupsService;
import com.example.namhoalu.service.model.products_groups.ProductGroupsCreateRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsUpdateRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional
public class ProductsGroupServiceImpl implements ProductGroupsService {

    @Autowired
    private ProductGroupsRepository productGroupsRepository;

    @Autowired
    private ProductsRepository productsRepository;

    private ProductGroupsResponseDTO fromProductsGroupsEntityToResponseDTO(ProductGroupsEntity productsGroupsEntity) {
        return ProductGroupsResponseDTO.builder()
                .maNhomHangHoa(productsGroupsEntity.getMaNhomHangHoa())
                .tenNhomHangHoa(StringUtils.hasText(productsGroupsEntity.getTenNhomHangHoa()) ? productsGroupsEntity.getTenNhomHangHoa() : "")
                .status(productsGroupsEntity.getStatus())
                .build();
    }

    @Override
    public List<ProductGroupsResponseDTO> getProductGroupsDynamic
            (ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO) {
        boolean hasName = StringUtils.hasText(productGroupsSearchRequestDTO.getTenNhomHangHoa());
        boolean hasStatus = productGroupsSearchRequestDTO.getStatus() != null;

        List<ProductGroupsEntity> entities;
        if (hasName && hasStatus) {
            entities = productGroupsRepository.findByTenNhomHangHoaContainingAndStatus(
                    productGroupsSearchRequestDTO.getTenNhomHangHoa().trim(),
                    productGroupsSearchRequestDTO.getStatus()
            );
        } else if (hasName) {
            entities = productGroupsRepository.findByTenNhomHangHoaContaining(productGroupsSearchRequestDTO.getTenNhomHangHoa().trim());
        } else if (hasStatus) {
            entities = productGroupsRepository.findByStatus(productGroupsSearchRequestDTO.getStatus());
        } else {
            entities = productGroupsRepository.findAll();
        }

        return entities.stream().map(this::fromProductsGroupsEntityToResponseDTO).toList();
    }

    @Override
    public ProductGroupsResponseDTO getAProductGroup(Integer id) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));
        return fromProductsGroupsEntityToResponseDTO(productGroupsEntity);
    }

    @Override
    public ProductGroupsResponseDTO updateAProductGroup(Integer id, ProductGroupsUpdateRequestDTO productGroupsUpdateRequestDTO) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));

        if (productGroupsUpdateRequestDTO.getTenNhomHangHoa() != null) {
            productGroupsEntity.setTenNhomHangHoa(productGroupsUpdateRequestDTO.getTenNhomHangHoa().trim());
        }
      

        ProductGroupsEntity saved = productGroupsRepository.save(productGroupsEntity);
        return fromProductsGroupsEntityToResponseDTO(saved);
    }

    @Override
    public ProductGroupsResponseDTO createAProductGroup(ProductGroupsCreateRequestDTO productGroupsCreateRequestDTO) {
        ProductGroupsEntity productGroupsEntity = ProductGroupsEntity.builder()
                .tenNhomHangHoa(productGroupsCreateRequestDTO.getTenNhomHangHoa().trim())
                .build();

        ProductGroupsEntity saved = productGroupsRepository.save(productGroupsEntity);
        return fromProductsGroupsEntityToResponseDTO(saved);
    }

    @Override
    public void deleteAProductGroup(Integer id) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));


        long activeCount = productsRepository.countByStatusAndProductGroupsEntity_MaNhomHangHoa(ActiveInactiveStatus.ACTIVE, id);
        if (activeCount > 0) {
            throw new BadRequestException("Nhóm hàng hóa này còn " + activeCount + " hàng hóa đang hoạt động, không thể xóa được");
        }

        productGroupsEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        productGroupsRepository.save(productGroupsEntity);
    }

    @Override
    public void deleteAllProductsInProductGroup(Integer id) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));

        List<ProductsEntity> productsEntities = productsRepository.findAllByProductGroupsEntity_MaNhomHangHoa(id);

        productsEntities.stream().forEach((productsEntity -> productsEntity.setStatus(ActiveInactiveStatus.INACTIVE)));

        productsRepository.saveAll(productsEntities);
    }
}
