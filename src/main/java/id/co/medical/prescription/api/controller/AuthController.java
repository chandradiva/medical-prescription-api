package id.co.medical.prescription.api.controller;

import id.co.medical.prescription.api.dto.request.LoginRequestDto;
import id.co.medical.prescription.api.dto.request.RefreshTokenRequestDto;
import id.co.medical.prescription.api.dto.response.ApiResponseDto;
import id.co.medical.prescription.api.dto.response.TokenResponseDto;
import id.co.medical.prescription.api.dto.response.UserDetailResponseDto;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.service.AuthService;
import id.co.medical.prescription.api.util.CommonCons;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@Slf4j
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /** Public. Body: { "username": "username or email", "password": "..." } */
    @PostMapping("login")
    public ResponseEntity<ApiResponseDto<TokenResponseDto>> login(@RequestBody LoginRequestDto request) {
        return ResponseEntity.ok(ApiResponseDto.success(
                CommonCons.RES_SUCCESS_CODE, CommonCons.RES_SUCCESS_MSG, authService.login(request)));
    }

    /** Public. Body: { "refreshToken": "..." }. Returns a new access + refresh token pair. */
    @PostMapping("refresh")
    public ResponseEntity<ApiResponseDto<TokenResponseDto>> refresh(@RequestBody RefreshTokenRequestDto request) {
        return ResponseEntity.ok(ApiResponseDto.success(
                CommonCons.RES_SUCCESS_CODE, CommonCons.RES_SUCCESS_MSG, authService.refresh(request.getRefreshToken())));
    }

    /** Requires "Authorization: Bearer &lt;accessToken&gt;". Revokes both tokens. */
    @PostMapping("logout")
    public ResponseEntity<ApiResponseDto<Object>> logout(@AuthenticationPrincipal UserPrincipal principal) {
        authService.logout(principal);
        return ResponseEntity.ok(ApiResponseDto.success(
                CommonCons.RES_SUCCESS_CODE, CommonCons.RES_SUCCESS_MSG, null));
    }

    /** Requires "Authorization: Bearer &lt;accessToken&gt;". */
    @GetMapping("me")
    public ResponseEntity<ApiResponseDto<UserDetailResponseDto>> me(@AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(ApiResponseDto.success(
                CommonCons.RES_SUCCESS_CODE, CommonCons.RES_SUCCESS_MSG, authService.getUserDetail(principal)));
    }

}
