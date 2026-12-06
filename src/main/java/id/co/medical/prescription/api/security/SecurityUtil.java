package id.co.medical.prescription.api.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;
import java.util.UUID;

/**
 * Access the logged-in user from anywhere (services included), e.g.
 * {@code SecurityUtil.getCurrentUserId()} for created_by_id / updated_by_id.
 */
public final class SecurityUtil {

    private SecurityUtil() {
    }

    public static Optional<UserPrincipal> getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof UserPrincipal principal) {
            return Optional.of(principal);
        }
        return Optional.empty();
    }

    public static UUID getCurrentUserId() {
        return getCurrentUser().map(UserPrincipal::getId).orElse(null);
    }

    public static UUID getCurrentPharmacyId() {
        return getCurrentUser().map(UserPrincipal::getPharmacyId).orElse(null);
    }

}
