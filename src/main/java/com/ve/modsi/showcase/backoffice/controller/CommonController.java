package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.service.ServiceLocator;
import jakarta.faces.context.FacesContext;
import org.springframework.web.jsf.FacesContextUtils;

/**
 * Classe parente de l'ensemble des controllers
 *
 * @author alexis.guiberteau
 */
public class CommonController {

//    @Autowired
//    private MessageSource messageSourceBundle;
//    @Autowired
//    private LocaleResolver localeResolver;
//    public MessageSource getMessageBundle() {
//        return messageSourceBundle;
//    }
//
//    public void setMessageBundle(MessageSource messageBundle) {
//        this.messageSourceBundle = messageBundle;
//    }
//    public LocaleResolver getLocaleResolver() {
//        return localeResolver;
//    }
    /**
     * Le ServiceLocator.
     *
     * @return ServiceLocator
     */
    protected ServiceLocator getServiceLocator() {
        return (ServiceLocator) FacesContextUtils.getWebApplicationContext(FacesContext.getCurrentInstance()).getBean("serviceLocator");
    }

}
