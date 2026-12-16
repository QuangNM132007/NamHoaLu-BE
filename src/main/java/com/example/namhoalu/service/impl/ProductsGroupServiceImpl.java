package com.example.namhoalu.service.impl;

import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.ProductGroupsRepository;
import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import com.example.namhoalu.service.ProductGroupsService;
import com.example.namhoalu.service.model.products_groups.ProductGroupsRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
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

    private ProductGroupsResponseDTO fromProductsGroupsEntityToResponseDTO(ProductGroupsEntity productsGroupsEntity) {
        ProductGroupsResponseDTO productGroupsResponseDTO = ProductGroupsResponseDTO.builder().maNhomHangHoa(productsGroupsEntity.getMaNhomHangHoa()).tenNhomHangHoa(StringUtils.hasText(productsGroupsEntity.getTenNhomHangHoa()) ? productsGroupsEntity.getTenNhomHangHoa() : "").build();
        return productGroupsResponseDTO;
    }

    @Override
    public List<ProductGroupsResponseDTO> getProductGroupsDynamic
            (ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO) {
        List<ProductGroupsEntity> entities = StringUtils.hasText(productGroupsSearchRequestDTO.getTenNhomHangHoa()) ? productGroupsRepository.findByTenNhomHangHoaContaining(productGroupsSearchRequestDTO.getTenNhomHangHoa()) : productGroupsRepository.findAll();

        return entities.stream().map(this::fromProductsGroupsEntityToResponseDTO).toList();
    }

    public ProductGroupsResponseDTO getAProductGroup(Integer id) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));
        return fromProductsGroupsEntityToResponseDTO(productGroupsEntity);
    }

    public ProductGroupsResponseDTO updateAProductGroup(Integer id, ProductGroupsRequestDTO productGroupsRequestDTO) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));

        if (productGroupsRequestDTO.getTenNhomHangHoa() != null) {
            productGroupsEntity.setTenNhomHangHoa(productGroupsRequestDTO.getTenNhomHangHoa());
        }
        ProductGroupsResponseDTO productGroupsResponseDTO = fromProductsGroupsEntityToResponseDTO(productGroupsEntity);
        productGroupsRepository.save(productGroupsEntity);
        return productGroupsResponseDTO;
    }

    public ProductGroupsResponseDTO createAProductGroup(ProductGroupsRequestDTO productGroupsRequestDTO) {
        ProductGroupsEntity productGroupsEntity = new ProductGroupsEntity();
        if (productGroupsRequestDTO.getTenNhomHangHoa() != null) {
            productGroupsEntity.setTenNhomHangHoa(productGroupsRequestDTO.getTenNhomHangHoa());
        }

        ProductGroupsEntity saved = productGroupsRepository.save(productGroupsEntity);
        return fromProductsGroupsEntityToResponseDTO(saved);
    }

    public void deleteAProductGroup(Integer id) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa có id là " + id));
        productGroupsRepository.delete(productGroupsEntity);

    }
}
