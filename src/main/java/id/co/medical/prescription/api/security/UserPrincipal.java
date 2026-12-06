package id.co.medical.prescription.api.security;

import com.fasterxml.jackson.annotation.JsonIgnore;
import id.co.medical.prescription.api.model.RoleData;
import id.co.medical.prescription.api.model.UserData;
import id.co.medical.prescription.api.util.Status;
import lombok.Builder;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * The authenticated user, available on every secured request via
 * {@code @AuthenticationPrincipal UserPrincipal principal} or {@link SecurityUtil#getCurrentUser()}.
 */
@Getter
@Builder
public class UserPrincipal implements UserDetails {

    private final UUID id;
    private final UUID pharmacyId;
    private final UUID roleId;
    private final String roleCode;
    private final String roleName;
    private final String username;
    private final String email;
    private final String firstName;
    private final String lastName;
    private final String phoneNumber;
    private final boolean globalUser;
    private final Status status;

    @JsonIgnore
    private final String password;

    public static UserPrincipal from(UserData user) {
        RoleData role = user.getRoleData();

        return UserPrincipal.builder()
                .id(user.getId())
                .pharmacyId(user.getPharmacyId())
                .roleId(user.getRoleId())
                .roleCode(role != null ? role.getCode() : null)
                .roleName(role != null ? role.getName() : null)
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phoneNumber(user.getPhoneNumber())
                .globalUser(user.isGlobalUser())
                .status(user.getStatus())
                .password(user.getPassword())
                .build();
    }

    /** Authorities are "ROLE_" + role code, so {@code @PreAuthorize("hasRole('ADMIN')")} works. */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (roleCode == null) return List.of();
        return List.of(new SimpleGrantedAuthority("ROLE_" + roleCode.toUpperCase()));
    }

    @Override
    public boolean isEnabled() {
        return status == Status.ACTIVE;
    }

    @Override
    public boolean isAccountNonLocked() {
        return status != Status.SUSPEND;
    }

}
