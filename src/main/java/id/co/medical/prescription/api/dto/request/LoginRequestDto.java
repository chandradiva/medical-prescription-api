package id.co.medical.prescription.api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {

    /** Username or email. */
    private String username;
    private String password;

}
