package com.example.namhoalu.service.impl;

import com.example.namhoalu.repositories.ProductGroupsRepository;
import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import com.example.namhoalu.service.ProductGroupsService;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductsGroupServiceImpl implements ProductGroupsService {

    @Autowired
    private ProductGroupsRepository productGroupsRepository;

    private ProductGroupsResponseDTO fromProductsGroupsEntityToResponseDTO(ProductGroupsEntity productsGroupsEntity) {
        ProductGroupsResponseDTO productGroupsResponseDTO = ProductGroupsResponseDTO.builder().maNhomHangHoa(productsGroupsEntity.getMaNhomHangHoa()).tenNhomHangHoa(StringUtils.hasText(productsGroupsEntity.getTenNhomHangHoa()) ? productsGroupsEntity.getTenNhomHangHoa() : "").build();
        return productGroupsResponseDTO;
    }

    @Override
    public List<ProductGroupsResponseDTO> getProductGroupsDynamic
            (ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO) {
        if (StringUtils.hasText(productGroupsSearchRequestDTO.getTenNhomHangHoa())) {

            Optional<ProductGroupsEntity> productsGroupsEntities = productGroupsRepository.findByTenNhomHangHoaContaining(productGroupsSearchRequestDTO.getTenNhomHangHoa());

            if (productsGroupsEntities.isPresent()) {
                return productsGroupsEntities.stream()
                        .map(this::fromProductsGroupsEntityToResponseDTO)
                        .toList();
            }
        }
        List<ProductGroupsEntity> productGroupsEntities = productGroupsRepository.findAll();
        return productGroupsEntities.stream().map(this::fromProductsGroupsEntityToResponseDTO).toList();
    }

}
