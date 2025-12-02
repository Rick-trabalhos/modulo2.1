package br.com.gateway.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RegrasAcessoConfig {

    @Bean
    public SecurityWebFilterChain cadeiaSeguranca(ServerHttpSecurity security) {
        return security
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(regras -> regras
                        .pathMatchers(
                                "/auth/v1/login/**",
                                "/auth/v1/salvar/**"
                        ).permitAll()
                        .anyExchange()
                        .authenticated()
                )
                .oauth2ResourceServer(resource -> resource.jwt())
                .build();
    }

}
