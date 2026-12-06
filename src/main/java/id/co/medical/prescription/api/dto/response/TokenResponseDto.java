package id.co.medical.prescription.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenResponseDto {

    private String tokenType;
    private String accessToken;
    /** Access token lifetime in seconds. */
    private long expiresIn;
    private String refreshToken;
    /** Refresh token lifetime in seconds. */
    private long refreshExpiresIn;
    private UserDetailResponseDto user;

}
