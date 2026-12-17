package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.request.DoctorRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.dto.response.DoctorResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.service.DoctorService;
import id.co.medical.prescription.api.util.CommonCons;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("doctors")
@Slf4j
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public ResponseEntity getListPagination(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortOrder,
            @RequestParam(required = false, defaultValue = "") String keyword
    ) {
        try {
            PaginationRequestDto pageRequest = new PaginationRequestDto(page, size, sortBy, sortOrder);
            PaginatedResponseDto<DoctorResponseDto> res = doctorService.getListPagination(pageRequest, CommonCons.PHARMACY_ID, keyword);

            return ResponseEntity.ok(
                    ApiResponseDto.builder()
                            .code(CommonCons.RES_SUCCESS_CODE)
                            .message(CommonCons.RES_SUCCESS_MSG)
                            .data(res)
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponseDto.error("500", "Error retrieving Doctor Data"));
        }
    }

    @PostMapping
    public ResponseEntity save(@RequestBody DoctorRequestDto request, @AuthenticationPrincipal UserPrincipal principal) {
        request.setPharmacyId(CommonCons.PHARMACY_ID);
        DoctorResponseDto res = doctorService.save(request, principal);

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
            @RequestBody DoctorRequestDto request,
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        request.setId(id);
        request.setPharmacyId(CommonCons.PHARMACY_ID);
        DoctorResponseDto res = doctorService.update(request, principal);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @GetMapping("{id}")
    public ResponseEntity getById(@PathVariable UUID id) {
        DoctorResponseDto res = doctorService.getById(id);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @DeleteMapping
    public ResponseEntity deleteById(@RequestParam UUID id, @AuthenticationPrincipal UserPrincipal principal) {
        doctorService.deleteById(id, principal);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(null)
                        .build());
    }


    @GetMapping("list")
    public ResponseEntity getList() {
        List<DoctorResponseDto> res = doctorService.getList(CommonCons.PHARMACY_ID);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

}
