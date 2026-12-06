package id.co.medical.prescription.api.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public final class TokenUtil {

    private TokenUtil() {
    }

    /** Constant-time comparison of a presented token with the stored one. */
    public static boolean matches(String presented, String stored) {
        if (presented == null || stored == null) return false;
        return MessageDigest.isEqual(
                presented.getBytes(StandardCharsets.UTF_8),
                stored.getBytes(StandardCharsets.UTF_8));
    }

}
