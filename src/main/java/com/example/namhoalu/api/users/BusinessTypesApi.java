package com.example.namhoalu.api.users;

import com.example.namhoalu.service.BusinessTypesService;
import com.example.namhoalu.service.model.business_types.BusinessTypesCreateRequestDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesResponseDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BusinessTypesApi {
    @Autowired
    private BusinessTypesService businessTypesService;

    @GetMapping("/api/users/business-types")
    public ResponseEntity<List<BusinessTypesResponseDTO>> findActiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO) {
        List<BusinessTypesResponseDTO> businessTypesResponseDTOS = businessTypesService.findActiveBusinessTypesDynamic(businessTypesSearchRequestDTO);
        return ResponseEntity.ok().body(businessTypesResponseDTOS);
    }

    @GetMapping("/api/users/business-types/inactive")
    public ResponseEntity<List<BusinessTypesResponseDTO>> findInactiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO) {
        List<BusinessTypesResponseDTO> businessTypesResponseDTOS = businessTypesService.findInactiveBusinessTypesDynamic(businessTypesSearchRequestDTO);
        return ResponseEntity.ok().body(businessTypesResponseDTOS);
    }

    @PostMapping("/api/users/business-types")
    public ResponseEntity<BusinessTypesResponseDTO> createABusinessTypes(@RequestBody @Valid BusinessTypesCreateRequestDTO businessTypesCreateRequestDTO) {
        BusinessTypesResponseDTO businessTypesResponseDTO = businessTypesService.createABusinessTypes(businessTypesCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(businessTypesResponseDTO);
    }

    @PatchMapping("/api/users/business-types/{maNghiepVu}/restore")
    public ResponseEntity<BusinessTypesResponseDTO> reactivateABusinessType(@PathVariable(value = "maNghiepVu") String maNghiepVu) {
        BusinessTypesResponseDTO businessTypesResponseDTO = businessTypesService.reactivateABusinessType(maNghiepVu);
        return ResponseEntity.ok().body(businessTypesResponseDTO);
    }

    @GetMapping("/api/users/business-types/{maNghiepVu}")
    public ResponseEntity<BusinessTypesResponseDTO> getABusinessType(@PathVariable(value = "maNghiepVu") String maNghiepVu) {
        BusinessTypesResponseDTO businessTypesResponseDTO = businessTypesService.getABusinessType(maNghiepVu);
        return ResponseEntity.ok().body(businessTypesResponseDTO);
    }

    @PutMapping("/api/users/business-types/{maNghiepVu}")
    public ResponseEntity<BusinessTypesResponseDTO> updateABusinessType(@PathVariable(value = "maNghiepVu") String maNghiepVu, @RequestBody @Valid BusinessTypesUpdateRequestDTO businessTypesUpdateRequestDTO) {
        BusinessTypesResponseDTO businessTypesResponseDTO = businessTypesService.updateABusinessType(maNghiepVu, businessTypesUpdateRequestDTO);
        return ResponseEntity.ok().body(businessTypesResponseDTO);
    }

    @DeleteMapping("/api/users/business-types/{maNghiepVu}")
    public ResponseEntity<Void> deleteABusinessType(@PathVariable(value = "maNghiepVu") String maNghiepVu) {
        businessTypesService.deleteABusinessType(maNghiepVu);
        return ResponseEntity.noContent().build();
    }

}
