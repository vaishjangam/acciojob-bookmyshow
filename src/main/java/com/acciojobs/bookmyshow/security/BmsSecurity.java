package com.acciojobs.bookmyshow.security;

import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Configuration

public class BmsSecurity {
//    @Bean
//    PasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder();
//    }
    @Bean
    SecretKey jwtKey(@Value("${BMS_JWT_SECRET_BASE64}") String encoded){
        byte[] key = Base64.getDecoder().decode(encoded);

        if(key.length < 32){
            throw new IllegalArgumentException("BASE 64 SECRETE KEY should be atleast 32 bytes.");
        }

        return new SecretKeySpec(key, "HmacSHA256");
    }

//    Encoder
    @Bean
    JwtEncoder jwtEncoder(SecretKey key){
        return NimbusJwtEncoder
                .withSecretKey(key)
                .algorithm(MacAlgorithm.HS256)
                .build();
    }

//    DECODER
    @Bean
    JwtDecoder jwtDecoder(SecretKey key){
        NimbusJwtDecoder decoder = NimbusJwtDecoder
            .withSecretKey(key)
            .macAlgorithm(MacAlgorithm.HS256)
            .build();

        decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer("bookmyshow"));
        return decoder;
}
    @Bean
    SecurityFilterChain useToken(HttpSecurity http){
        JwtGrantedAuthoritiesConverter roles = new JwtGrantedAuthoritiesConverter();

        roles.setAuthoritiesClaimName("roles");
        roles.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter jwt = new JwtAuthenticationConverter();
        jwt.setJwtGrantedAuthoritiesConverter(roles);

        return http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(routes -> routes
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers(HttpMethod.GET, "/", "/cinema", "/cinema/**", "/swagger-ui.html", "/swagger-ui/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/bms/auth/login", "/bms/customer").permitAll()
                        .requestMatchers(HttpMethod.GET, "/bms/movies", "/bms/movies/*",
                                "/bms/theatre/*", "/bms/shows", "/bms/shows/*/seat").permitAll()
                        . requestMatchers(HttpMethod.POST, "/bms/movies", "/bms/theatre", "/bms/theatres/*/layout",
                                "/bms/schedule").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/bms/customer/*").hasRole("ADMIN")
                        .requestMatchers("/bms/customer").permitAll()
                        .requestMatchers(HttpMethod.POST, "/bms/shows/*/holds").authenticated()
                        .requestMatchers("/bms/bookings", "/bms/bookings/**").authenticated()
                        .anyRequest().denyAll())
                .oauth2ResourceServer(resource -> resource.jwt(
                        config -> config.jwtAuthenticationConverter(jwt)
                ))
                .build();

    }

}
