package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.dto.response.PatientRegistrationResponseDto;
import id.co.medical.prescription.api.service.PatientRegistrationService;
import id.co.medical.prescription.api.util.CommonCons;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("patient-registrations")
@Slf4j
@RequiredArgsConstructor
public class PatientRegistrationController {

    private final PatientRegistrationService patientRegistrationService;

    @GetMapping
    public ResponseEntity getListPagination(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortOrder,
            @RequestParam(required = false, defaultValue = "") String keyword,
            @RequestParam(required = false) UUID doctorId,
            @RequestParam(required = false) UUID patientId
    ) {
        try {
            PaginationRequestDto pageRequest = new PaginationRequestDto(page, size, sortBy, sortOrder);
            PaginatedResponseDto<PatientRegistrationResponseDto> res = patientRegistrationService.getListPagination(
                    pageRequest,
                    CommonCons.PHARMACY_ID,
                    keyword,
                    doctorId,
                    patientId);

            return ResponseEntity.ok(
                    ApiResponseDto.builder()
                            .code(CommonCons.RES_SUCCESS_CODE)
                            .message(CommonCons.RES_SUCCESS_MSG)
                            .data(res)
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponseDto.error("500", "Error retrieving Patient Registration Data"));
        }
    }

}
