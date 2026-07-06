package bootcamp.hibernate_practical.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private static final String USER = "USER";
    private static final String ADMIN = "ADMIN";
    private static final String SUPER_ADMIN = "SUPERADMIN";

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/index.html").authenticated()// allow / and home page for authenticated
                        .requestMatchers("/favicon.ico", "/style.css" , "/mainScript.js").permitAll() // allow favicon and css :)
                        .requestMatchers("/api/auth/me").authenticated() // to get user permission status
                        .requestMatchers(HttpMethod.GET, "/api/books/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/books").hasAnyRole(ADMIN, SUPER_ADMIN)
                        .requestMatchers(HttpMethod.PUT, "/api/books/**").hasAnyRole(ADMIN, SUPER_ADMIN)
                        .requestMatchers(HttpMethod.DELETE, "/api/books/**").hasAnyRole(ADMIN, SUPER_ADMIN)
                        .anyRequest().denyAll()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails admin = User.builder()
                .username("admin")
                .password(encoder.encode("admin"))
                .roles(ADMIN)
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(encoder.encode("user"))
                .roles(USER)
                .build();

        UserDetails superAdmin = User.builder()
                .username("superAdmin")
                .password(encoder.encode("1234"))
                .roles(SUPER_ADMIN)
                .build();

        return new InMemoryUserDetailsManager(admin, user, superAdmin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
