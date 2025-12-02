package br.com.gateway.configuracao;

import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

import javax.crypto.spec.SecretKeySpec;

@Configuration
public class ConfiguracaoDecodificadorToken {

    @Bean
    public ReactiveJwtDecoder obterDecoderJwt() {
        final String chavePrivada = "u7x!A$9zLq#2vNf@eR6tYpWmZcXbGdQh";
        final SecretKeySpec especificacaoChave = new SecretKeySpec(chavePrivada.getBytes(), "HmacSHA256");

        return NimbusReactiveJwtDecoder
                .withSecretKey(
                especificacaoChave)
                .build();
    }
}