package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.service.ServiceLocator;
import com.ve.sb.starter.web.constant.WebConstants;
import jakarta.faces.context.FacesContext;
import org.springframework.web.jsf.FacesContextUtils;

/**
 * Classe parente de l'ensemble des controllers
 *
 * @author alexis.guiberteau
 */
public class CommonController {

    /**
     * Le ServiceLocator.
     *
     * @return ServiceLocator
     */
    protected ServiceLocator getServiceLocator() {
        return (ServiceLocator) FacesContextUtils.getWebApplicationContext(FacesContext.getCurrentInstance()).getBean(WebConstants.SERVICE_LOCATOR);
    }

}
