package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.LoginRequestDto;
import id.co.medical.prescription.api.dto.response.TokenResponseDto;
import id.co.medical.prescription.api.dto.response.UserDetailResponseDto;
import id.co.medical.prescription.api.exception.UnauthorizedException;
import id.co.medical.prescription.api.model.UserData;
import id.co.medical.prescription.api.repository.UserDataRepository;
import id.co.medical.prescription.api.security.JwtService;
import id.co.medical.prescription.api.security.TokenUtil;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.util.CommonUtil;
import id.co.medical.prescription.api.util.Status;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private static final String INVALID_CREDENTIALS = "Invalid username or password";

    private final UserDataRepository userDataRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Transactional(noRollbackFor = UnauthorizedException.class)
    public TokenResponseDto login(LoginRequestDto request) {
        if (request == null || CommonUtil.isBlank(request.getUsername()) || CommonUtil.isBlank(request.getPassword())) {
            throw new UnauthorizedException(INVALID_CREDENTIALS);
        }

        UserData user = userDataRepo.findByUsernameOrEmail(request.getUsername().trim()).orElse(null);
        if (user == null) {
            throw new UnauthorizedException(INVALID_CREDENTIALS);
        }

        user.setLastLoginAttempt(LocalDateTime.now());

        if (user.getPassword() == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            userDataRepo.save(user);
            throw new UnauthorizedException(INVALID_CREDENTIALS);
        }
        if (user.getStatus() != Status.ACTIVE) {
            userDataRepo.save(user);
            throw new UnauthorizedException("User is not active");
        }

        return issueTokens(user);
    }

    @Transactional
    public TokenResponseDto refresh(String refreshToken) {
        if (CommonUtil.isBlank(refreshToken)) {
            throw new UnauthorizedException("Refresh token is required");
        }

        Claims claims;
        try {
            claims = jwtService.parse(refreshToken, JwtService.TYPE_REFRESH);
        } catch (ExpiredJwtException e) {
            throw new UnauthorizedException("Refresh token expired");
        } catch (JwtException | IllegalArgumentException e) {
            throw new UnauthorizedException("Invalid refresh token");
        }

        UserData user = userDataRepo.findById(UUID.fromString(claims.getSubject()))
                .orElseThrow(() -> new UnauthorizedException("Invalid refresh token"));

        // Refresh tokens are single-use: once rotated (or after logout) the old one is rejected.
        if (!TokenUtil.matches(refreshToken, user.getRefreshToken())) {
            throw new UnauthorizedException("Refresh token has been revoked");
        }
        if (user.getStatus() != Status.ACTIVE) {
            throw new UnauthorizedException("User is not active");
        }

        return issueTokens(user);
    }

    @Transactional
    public void logout(UserPrincipal principal) {
        userDataRepo.findById(principal.getId()).ifPresent(user -> {
            user.setAccessToken(null);
            user.setRefreshToken(null);
            userDataRepo.save(user);
        });
    }

    public UserDetailResponseDto getUserDetail(UserPrincipal principal) {
        return UserDetailResponseDto.from(principal);
    }

    private TokenResponseDto issueTokens(UserData user) {
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        user.setAccessToken(accessToken);
        user.setRefreshToken(refreshToken);
        userDataRepo.save(user);

        return TokenResponseDto.builder()
                .tokenType("Bearer")
                .accessToken(accessToken)
                .expiresIn(jwtService.getAccessTokenExpirationMs() / 1000)
                .refreshToken(refreshToken)
                .refreshExpiresIn(jwtService.getRefreshTokenExpirationMs() / 1000)
                .user(UserDetailResponseDto.from(UserPrincipal.from(user)))
                .build();
    }

}
