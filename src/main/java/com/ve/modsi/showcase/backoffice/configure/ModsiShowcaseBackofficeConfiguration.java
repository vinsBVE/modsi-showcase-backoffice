package com.ve.modsi.showcase.backoffice.configure;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

/**
 * Gestion des accès aux différents path de l'application
 *
 * @author alexis.guiberteau
 */
@Configuration
public class ModsiShowcaseBackofficeConfiguration {

    /**
     * Dans cette exemple seule les utilisateurs avec le role GS-Informatique pour ajouter ou modifier
     *
     * @return
     */
    @Bean
    public Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> authorizations() {
        return (authorize) -> authorize
                .requestMatchers("/index.xhtml").hasAnyRole("customer_role", "GS-Informatique")
                .requestMatchers("/articleForm.xhtml").hasAnyRole("GS-Informatique");
    }
}
