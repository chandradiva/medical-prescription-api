package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.request.UserDataRequestDto;
import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.service.UserDataService;
import id.co.medical.prescription.api.util.CommonCons;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
@Slf4j
@RequiredArgsConstructor
public class UserDataController {

    private final UserDataService userDataService;

    @PostMapping("register")
    public ResponseEntity register(@RequestBody UserDataRequestDto request) {
        userDataService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(null)
                        .build());
    }
}
