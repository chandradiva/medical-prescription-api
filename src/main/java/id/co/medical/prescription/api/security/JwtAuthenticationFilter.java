package id.co.medical.prescription.api.security;

import id.co.medical.prescription.api.model.UserData;
import id.co.medical.prescription.api.repository.UserDataRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * Reads "Authorization: Bearer &lt;token&gt;", validates it and puts a {@link UserPrincipal}
 * into the SecurityContext. Not a Spring bean on purpose, so it only runs inside the security chain.
 * <p>
 * A token is only accepted if it is still the one stored in user_data.access_token,
 * so logout / re-login / refresh immediately revoke older tokens.
 */
@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    /** Request attribute read by {@link RestAuthenticationEntryPoint} to explain a 401. */
    public static final String AUTH_ERROR_ATTR = "auth_error";

    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtService jwtService;
    private final UserDataRepository userDataRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (header == null || !header.startsWith(BEARER_PREFIX)) {
            chain.doFilter(request, response);
            return;
        }

        String token = header.substring(BEARER_PREFIX.length()).trim();
        try {
            Claims claims = jwtService.parse(token, JwtService.TYPE_ACCESS);
            UserData user = userDataRepository.findById(UUID.fromString(claims.getSubject())).orElse(null);

            if (user == null || !TokenUtil.matches(token, user.getAccessToken())) {
                request.setAttribute(AUTH_ERROR_ATTR, "Token has been revoked");
            } else {
                UserPrincipal principal = UserPrincipal.from(user);
                if (!principal.isEnabled() || !principal.isAccountNonLocked()) {
                    request.setAttribute(AUTH_ERROR_ATTR, "User is not active");
                } else {
                    var authentication = new UsernamePasswordAuthenticationToken(
                            principal, null, principal.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        } catch (ExpiredJwtException e) {
            request.setAttribute(AUTH_ERROR_ATTR, "Token expired");
        } catch (JwtException | IllegalArgumentException e) {
            log.debug("Invalid JWT: {}", e.getMessage());
            request.setAttribute(AUTH_ERROR_ATTR, "Invalid token");
        }

        chain.doFilter(request, response);
    }

}
