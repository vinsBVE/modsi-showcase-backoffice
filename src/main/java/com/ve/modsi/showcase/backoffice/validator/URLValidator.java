package com.ve.modsi.showcase.backoffice.validator;

import com.ve.modsi.showcase.backoffice.service.ServiceLocator;
import com.ve.sb.starter.web.constant.WebConstants;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestClientException;
import org.springframework.web.jsf.FacesContextUtils;

/**
 *
 * @author alexis.guiberteau
 */
@FacesValidator ("com.ve.modsi.showcase.backoffice.validator.URLValidator")
public class URLValidator implements Validator {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (StringUtils.isNotBlank((String) value)) {
            try {
                if (!((ServiceLocator) FacesContextUtils.getWebApplicationContext(FacesContext.getCurrentInstance())
                      .getBean(WebConstants.SERVICE_LOCATOR)).getRestTemplate()
                        .exchange((String) value, HttpMethod.GET, HttpEntity.EMPTY, String.class).getStatusCode().is2xxSuccessful()) {
                    throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erreur", "Url invalide"));
                }
            } catch (RestClientException clientException) {
                throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erreur", "Url invalide"));
            }
        }

    }

}
