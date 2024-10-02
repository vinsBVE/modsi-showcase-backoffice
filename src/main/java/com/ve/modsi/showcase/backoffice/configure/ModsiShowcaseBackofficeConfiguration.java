package com.ve.modsi.showcase.backoffice.configure;

import com.ve.sb.starter.security.authrization.AuthBackofficeInternalAuthorizationManager;
import com.ve.sb.starter.security.userdetails.VeInMemoryUserDetailsManager;
import com.ve.sb.starter.security.userdetails.VeUser;
import com.ve.sb.starter.security.userdetails.VeUserDetails;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Gestion des accès aux différents path de l'application
 *
 * @author alexis.guiberteau
 */
@Configuration
public class ModsiShowcaseBackofficeConfiguration {

    /**
     * Dans cette exemple seuls les utilisateurs avec le role GS-Informatique peuvent ajouter ou modifier un article
     *
     * @return {@link Customizer}
     */
    @Bean
    public Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> authorizations() {
        return (authorize) -> authorize
                .requestMatchers("/denied.xhtml").authenticated()
                .requestMatchers("/*.xhtml").access(new AuthBackofficeInternalAuthorizationManager())
                .requestMatchers("/index.xhtml").hasAnyRole("customer", "GS-Informatique", "distributor", "internal")
                .requestMatchers("/articleForm.xhtml").hasAnyRole("GS-Informatique");
    }

    @Bean
    @Profile ("inmemoryauthentication")
    public UserDetailsService userDetailsService() {
        VeUserDetails customer = VeUser.veUserBuilder().username("customer").password(passwordEncoder().encode("customer"))
                .roles("customer").organizationId(46l).build();

        VeUserDetails admin = VeUser.veUserBuilder().username("admin").password(passwordEncoder().encode("admin"))
                .roles("GS-Informatique", "internal").build();

        VeUserDetails distributor = VeUser.veUserBuilder().username("distributor").password(passwordEncoder().encode("distributor"))
                .roles("distributor").organizationId(3796190L).build();
        return new VeInMemoryUserDetailsManager(customer, admin, distributor);

    }

    @Bean
    @Profile ("inmemoryauthentication")
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

}
