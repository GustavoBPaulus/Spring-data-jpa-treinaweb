package br.com.treinaweb.twprojects.config;

import br.com.treinaweb.twprojects.core.services.auth.Authority;
import jakarta.security.auth.message.config.AuthConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
//permite configurar as permissões nos controllers
//@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    private final AuthConfigProperties authConfigProperties;

    private static final String[] ADMIN_MATCHERS ={
            "*/create", "*/edit/**", "*/delete/**"
          /*
            "clients/create", "clients/edit/**", "clients/delete/**",
            "employees/create", "employees/edit/**", "employees/delete/**",
            "projects/create", "projects/edit/**", "projects/delete/**",
            "positions/create", "positions/edit/**", "positions/delete/**"

            */
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(customizer -> customizer
                    /*
                        .anyRequest().authenticated())
                     */
                .requestMatchers(ADMIN_MATCHERS).hasAuthority(Authority.ADMIN.name())

                                //SE USASSE O prePostEnabled
                                //.anyRequest().permitAll()
                                .anyRequest().authenticated()
                )
                .formLogin(customizer -> customizer
                        .loginPage("/auth/login")
                        .defaultSuccessUrl("/")
                        /*
                        caso quisesse trocar no front o nome dos parâmetros de login padrões que é username e password
                        .usernameParameter("email")
                        .passwordParameter("senha")
                        */
                        .permitAll()
                )
                .logout(customizer ->{

                    customizer
                            /*
                            //faz o logout por GET
                            .logoutUrl("/auth/logout")
                             */
                            .logoutRequestMatcher(new AntPathRequestMatcher(
                                    "/auth/logout", "GET"
                            ))

                            .logoutSuccessUrl("/auth/login");
                })
                .rememberMe(customizer -> customizer
                        .key(authConfigProperties.getRemememberMeToken())
                        .tokenValiditySeconds(authConfigProperties.getRememberMeValiditySeconds())

                )

                .build();
    }
    @Bean
    WebSecurityCustomizer customizer() {

        return (web) -> web.ignoring()
                .requestMatchers("/webjars/**");

    }

}
