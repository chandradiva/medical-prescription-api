package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.request.MedicationItemRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.dto.response.MedicationItemResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.service.MedicationItemService;
import id.co.medical.prescription.api.util.CommonCons;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("medications")
@Slf4j
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationItemService medicationItemService;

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
            PaginatedResponseDto<MedicationItemResponseDto> res = medicationItemService.getListPagination(pageRequest, CommonCons.PHARMACY_ID, keyword);

            return ResponseEntity.ok(
                    ApiResponseDto.builder()
                            .code(CommonCons.RES_SUCCESS_CODE)
                            .message(CommonCons.RES_SUCCESS_MSG)
                            .data(res)
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponseDto.error("500", "Error retrieving Medication Data"));
        }
    }

    @PostMapping
    public ResponseEntity save(@RequestBody MedicationItemRequestDto request, @AuthenticationPrincipal UserPrincipal principal) {
        request.setPharmacyId(CommonCons.PHARMACY_ID);
        MedicationItemResponseDto res = medicationItemService.save(request, principal);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @PutMapping("{id}")
    public ResponseEntity update(
            @PathVariable UUID id,
            @RequestBody MedicationItemRequestDto request,
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        request.setId(id);
        request.setPharmacyId(CommonCons.PHARMACY_ID);
        MedicationItemResponseDto res = medicationItemService.update(request, principal);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @GetMapping("{id}")
    public ResponseEntity getById(@PathVariable UUID id) {
        MedicationItemResponseDto res = medicationItemService.getById(id);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @DeleteMapping
    public ResponseEntity deleteById(@RequestParam UUID id, @AuthenticationPrincipal UserPrincipal principal) {
        medicationItemService.deleteById(id, principal);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(null)
                        .build());
    }

}
