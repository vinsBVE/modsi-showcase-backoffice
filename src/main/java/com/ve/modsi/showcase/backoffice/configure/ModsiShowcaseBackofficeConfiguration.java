package com.ve.modsi.showcase.backoffice.configure;

import org.joinfaces.i18n.MessageSourceBridge;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.core.Ordered;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 *
 * @author alexis.guiberteau
 */
@Configuration
public class ModsiShowcaseBackofficeConfiguration implements WebMvcConfigurer {

    @Value ("${joinfaces.faces.default-suffix}")
    private String defaultSuffix;

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:index" + this.defaultSuffix);
        registry.setOrder(Ordered.HIGHEST_PRECEDENCE);
    }

    @Bean
    public MessageSource messageBundle() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("msg.locale");
        messageSource.setUseCodeAsDefaultMessage(true);
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }

    @Bean ("msg")
    public MessageSourceBridge messageSourceBridge(MessageSource messageBundle) {
        return new MessageSourceBridge(messageBundle);
    }

}
