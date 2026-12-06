package id.co.medical.prescription.api.dto.request;

import java.util.UUID;

public record UserDataRequestDto(
        UUID id,
        UUID pharmacyId,
        UUID roleId,
        String username,
        String email,
        String plainPassword,
        String firstName,
        String lastName,
        Boolean isGlobalUser,
        String phoneNumber
) {
}
