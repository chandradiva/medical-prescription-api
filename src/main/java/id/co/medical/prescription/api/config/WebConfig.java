package id.co.medical.prescription.api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring MVC customizations.
 * CORS is configured in {@link SecurityConfig#corsConfigurationSource()} so it also applies
 * to preflight requests and to 401/403 responses produced by Spring Security.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

}
