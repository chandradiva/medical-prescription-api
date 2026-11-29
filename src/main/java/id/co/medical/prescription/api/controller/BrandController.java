package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.request.BrandRequestDto;
import id.co.medical.prescription.api.util.CommonCons;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.dto.response.BrandResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.service.BrandService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("brands")
@Slf4j
@RequiredArgsConstructor
public class BrandController {

    private final BrandService brandService;

    @GetMapping
    public ResponseEntity getList(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortOrder,
            @RequestParam(required = false, defaultValue = "") String keyword
    ) {
        try {
            PaginationRequestDto pageRequest = new PaginationRequestDto(page, size, sortBy, sortOrder);
            PaginatedResponseDto<BrandResponseDto> res = brandService.getListPagination(pageRequest, CommonCons.PHARMACY_ID, keyword);

            return ResponseEntity.ok(
                    ApiResponseDto.builder()
                            .code(CommonCons.RES_SUCCESS_CODE)
                            .message(CommonCons.RES_SUCCESS_MSG)
                            .data(res)
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponseDto.error("500", "Error retrieving Brand Data"));
        }
    }

    @PostMapping
    public ResponseEntity save(@RequestBody BrandRequestDto request) {
        request.setPharmacyId(CommonCons.PHARMACY_ID);
        BrandResponseDto res = brandService.save(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @PutMapping("{id}")
    public ResponseEntity update(@PathVariable UUID id, @RequestBody BrandRequestDto request) {
        request.setId(id);
        request.setPharmacyId(CommonCons.PHARMACY_ID);
        BrandResponseDto res = brandService.update(request);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @GetMapping("{id}")
    public ResponseEntity getById(@PathVariable UUID id) {
        BrandResponseDto res = brandService.getById(id);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @DeleteMapping
    public ResponseEntity deleteById(@RequestParam UUID id) {
        brandService.deleteById(id);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(null)
                        .build());
    }

}
