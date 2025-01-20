package com.ve.modsi.showcase.backoffice.configure;

import com.ve.sb.starter.common.context.enumeration.Site;
import com.ve.sb.starter.common.enumeration.OrganizationType;
import com.ve.sb.starter.security.authorization.AuthBackofficeAuthorizationManager;
import com.ve.sb.starter.security.dto.Organization;
import com.ve.sb.starter.security.helper.UserContextHelper;
import com.ve.sb.starter.security.userdetails.VeInMemoryUserDetailsManager;
import com.ve.sb.starter.security.userdetails.VeUser;
import com.ve.sb.starter.security.userdetails.VeUserDetails;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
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
    public Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> authorizations(UserContextHelper userContextHelper) {
        return (authorize) -> authorize
                .requestMatchers("/*.xhtml").access(new AuthBackofficeAuthorizationManager(userContextHelper));

    }

    @Bean
    @Profile ("inmemoryauthentication")
    public UserDetailsService userDetailsService() {
        List<Organization> organizations = Arrays.asList(
                new Organization(Site.DI, 46l, OrganizationType.CUSTOMER, "", ""),
                new Organization(Site.ME, 67419l, OrganizationType.CUSTOMER, "", ""),
                new Organization(Site.VE, 5l, OrganizationType.COM_AGENCY, "", ""),
                new Organization(Site.VE, 3796190l, OrganizationType.DISTRIBUTOR, "", ""));

        VeUserDetails customer = VeUser.veUserBuilder().username("customer").password(passwordEncoder().encode("customer"))
                .locale(Locale.ENGLISH).organizations(organizations).build();

        VeUserDetails admin = VeUser.veUserBuilder().username("admin").password(passwordEncoder().encode("admin"))
                .roles("internal").build();

        List<Organization> organizationsCA = Arrays.asList(
                new Organization(Site.VE, 5l, OrganizationType.COM_AGENCY, "", "")
        );
        VeUserDetails comagency = VeUser.veUserBuilder().username("comagency").password(passwordEncoder().encode("comagency"))
                .locale(Locale.ENGLISH).organizations(organizationsCA).build();
        return new VeInMemoryUserDetailsManager(customer, admin, comagency);

    }

    @Bean
    @Profile ("inmemoryauthentication")
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

}
