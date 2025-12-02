package br.com.gateway.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.reactive.CorsWebFilter;

import java.util.List;

@Configuration
public class ConfiguracaoCorsGateway {

    @Bean
    public CorsWebFilter filtroCors() {
        CorsConfiguration configuracaoCors = new CorsConfiguration();
        configuracaoCors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH"));
        configuracaoCors.setAllowedHeaders(List.of("*"));
        configuracaoCors.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource fonteCors = new UrlBasedCorsConfigurationSource();
        fonteCors.registerCorsConfiguration("/**", configuracaoCors);

        return new CorsWebFilter(fonteCors);
    }
}
