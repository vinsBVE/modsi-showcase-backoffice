/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ve.modsi.showcase.backoffice.configure;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

/**
 *
 * @author alexis.guiberteau
 */
@Configuration
public class ModsiShowcaseBackofficeConfiguration {

    @Bean
    public Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> authorizations() {
        return (authorize) -> authorize
                .requestMatchers("/index.xhtml").hasAnyRole("token_role", "customer_role", "GS-Informatique")
                .requestMatchers("/articleForm.xhtml").hasAnyRole("customer_role", "GS-Informatique");
    }
}
