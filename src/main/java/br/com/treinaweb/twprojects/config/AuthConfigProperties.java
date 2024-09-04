package br.com.treinaweb.twprojects.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@NoArgsConstructor
@AllArgsConstructor
@ConfigurationProperties(prefix = "br.com.treinaweb.twprojects.auth")
public class AuthConfigProperties {
    private String remememberMeToken;
    private Integer rememberMeValiditySeconds;
}
