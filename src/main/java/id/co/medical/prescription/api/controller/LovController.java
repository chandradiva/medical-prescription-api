package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.dto.response.LovResponseDto;
import id.co.medical.prescription.api.service.LovService;
import id.co.medical.prescription.api.util.CommonCons;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("lovs")
@Slf4j
@RequiredArgsConstructor
public class LovController {

    private final LovService lovService;

    @GetMapping
    public ResponseEntity getList(@RequestParam String category) {
        List<LovResponseDto> res = lovService.getListByCategory(category);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @GetMapping("{id}")
    public ResponseEntity getById(@PathVariable UUID id) {
        LovResponseDto res = lovService.getById(id);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

    @GetMapping("by-category-key")
    public ResponseEntity getByCategoryKey(@RequestParam String category, @RequestParam String key) {
        LovResponseDto res = lovService.getByCategoryAndKey(category, key);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .code(CommonCons.RES_SUCCESS_CODE)
                        .message(CommonCons.RES_SUCCESS_MSG)
                        .data(res)
                        .build());
    }

}
