package com.ve.modsi.showcase.backoffice.configure;

import org.joinfaces.i18n.MessageSourceBridge;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

/**
 *
 * @author alexis.guiberteau
 */
@Configuration
public class ModsiShowcaseBackofficeConfiguration {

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
