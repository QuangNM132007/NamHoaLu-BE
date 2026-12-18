package com.example.namhoalu.service.impl;

import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.ProductGroupsRepository;
import com.example.namhoalu.repositories.ProductsRepository;
import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.ProductsService;
import com.example.namhoalu.service.model.products.ProductsRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductsServiceImpl implements ProductsService {
    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private ProductGroupsRepository productGroupsRepository;

    private ProductsResponseDTO fromProductsEntityToResponseDTO(ProductsEntity productsEntity) {
        return ProductsResponseDTO.builder().maHangHoa(productsEntity.getMaHangHoa()).tenHangHoa(productsEntity.getTenHangHoa()).donViTinh(StringUtils.hasText(productsEntity.getDonViTinh()) ? productsEntity.getDonViTinh() : "").dai(productsEntity.getDai() != null ? productsEntity.getDai() : BigDecimal.ZERO).rong(productsEntity.getRong() != null ? productsEntity.getRong() : BigDecimal.ZERO).cao(productsEntity.getCao() != null ? productsEntity.getCao() : BigDecimal.ZERO).khoiLuong(productsEntity.getKhoiLuong() != null ? productsEntity.getKhoiLuong() : BigDecimal.ZERO).gia(productsEntity.getGia() != null ? productsEntity.getGia() : BigDecimal.ZERO).maNhomHangHoa(productsEntity.getProductGroupsEntity().getMaNhomHangHoa()).tenNhomHangHoa(StringUtils.hasText(productsEntity.getProductGroupsEntity().getTenNhomHangHoa()) ? productsEntity.getProductGroupsEntity().getTenNhomHangHoa() : "").build();
    }

    public List<ProductsResponseDTO> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO) {
        List<ProductsEntity> productsEntities = productsRepository.findProductsDynamic(productsSearchRequestDTO);

        return productsEntities.stream().map(this::fromProductsEntityToResponseDTO).toList();
    }

    public ProductsResponseDTO findAProduct(Integer id) {
        ProductsEntity productsEntity = productsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa có id là " + id));
        return fromProductsEntityToResponseDTO(productsEntity);
    }

    public ProductsResponseDTO createAProduct(ProductsRequestDTO productsRequestDTO) {
        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(productsRequestDTO.getMaNhomHangHoa()).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa với id là " + productsRequestDTO.getMaNhomHangHoa()));

        ProductsEntity productsEntity = ProductsEntity.builder().tenHangHoa(productsRequestDTO.getTenHangHoa()).donViTinh(StringUtils.hasText(productsRequestDTO.getDonViTinh()) ? productsRequestDTO.getDonViTinh() : "").dai(productsRequestDTO.getDai() != null ? productsRequestDTO.getDai() : BigDecimal.ZERO).rong(productsRequestDTO.getRong() != null ? productsRequestDTO.getRong() : BigDecimal.ZERO).cao(productsRequestDTO.getCao() != null ? productsRequestDTO.getCao() : BigDecimal.ZERO).khoiLuong(productsRequestDTO.getKhoiLuong() != null ? productsRequestDTO.getKhoiLuong() : BigDecimal.ZERO).gia(productsRequestDTO.getGia() != null ? productsRequestDTO.getGia() : BigDecimal.ZERO).productGroupsEntity(productGroupsEntity).build();

        ProductsEntity saved = productsRepository.save(productsEntity);
        return fromProductsEntityToResponseDTO(saved);
    }

    public ProductsResponseDTO updateAProduct(Integer id, ProductsRequestDTO productsRequestDTO) {
        ProductsEntity productsEntity = productsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với id là " + id));

        ProductGroupsEntity productGroupsEntity = productGroupsRepository.findById(productsRequestDTO.getMaNhomHangHoa()).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhóm hàng hóa với id là " + productsRequestDTO.getMaNhomHangHoa()));

        productsEntity.setTenHangHoa(productsRequestDTO.getTenHangHoa());
        productsEntity.setDonViTinh(StringUtils.hasText(productsRequestDTO.getDonViTinh()) ? productsRequestDTO.getDonViTinh() : "");
        productsEntity.setDai(productsRequestDTO.getDai() != null ? productsRequestDTO.getDai() : BigDecimal.ZERO);
        productsEntity.setRong(productsRequestDTO.getRong() != null ? productsRequestDTO.getRong() : BigDecimal.ZERO);
        productsEntity.setCao(productsRequestDTO.getCao() != null ? productsRequestDTO.getCao() : BigDecimal.ZERO);
        productsEntity.setKhoiLuong(productsRequestDTO.getKhoiLuong() != null ? productsRequestDTO.getKhoiLuong() : BigDecimal.ZERO);
        productsEntity.setGia(productsRequestDTO.getGia() != null ? productsRequestDTO.getGia() : BigDecimal.ZERO);
        productsEntity.setProductGroupsEntity(productGroupsEntity);

        ProductsEntity saved = productsRepository.save(productsEntity);
        return fromProductsEntityToResponseDTO(saved);
    }

    public void deleteAProduct(Integer id) {
        ProductsEntity productsEntity = productsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hàng hóa với id là " + id));

        productsRepository.delete(productsEntity);
    }
}
