package id.co.medical.prescription.api.dto.response;

import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.util.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private boolean globalUser;
    private Status status;
    private RoleResponseDto role;

    public static UserDetailResponseDto from(UserPrincipal p) {
        return UserDetailResponseDto.builder()
                .id(p.getId())
                .pharmacyId(p.getPharmacyId())
                .username(p.getUsername())
                .email(p.getEmail())
                .firstName(p.getFirstName())
                .lastName(p.getLastName())
                .phoneNumber(p.getPhoneNumber())
                .globalUser(p.isGlobalUser())
                .status(p.getStatus())
                .role(p.getRoleId() == null ? null
                        : new RoleResponseDto(p.getRoleId(), p.getRoleCode(), p.getRoleName()))
                .build();
    }

    public record RoleResponseDto(UUID id, String code, String name) {
    }

}
