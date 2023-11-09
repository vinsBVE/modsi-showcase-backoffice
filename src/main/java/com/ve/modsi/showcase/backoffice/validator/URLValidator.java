package com.ve.modsi.showcase.backoffice.validator;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;

/**
 *
 * @author alexis.guiberteau
 */
@FacesValidator ("com.ve.modsi.showcase.backoffice.validator.URLValidator")
public class URLValidator implements Validator {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (StringUtils.isNotBlank((String) value)) {
            boolean isUrlOk = Boolean.FALSE;
            HttpURLConnection connection = null;
            try {
                URL url = new URL(value.toString());
                connection = (HttpURLConnection) url.openConnection();
                isUrlOk = HttpStatus.OK == HttpStatus.resolve(connection.getResponseCode());
            } catch (IOException e) {

            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
            if (!isUrlOk) {
                throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erreur", "Url invalide"));
            }
        }

    }

}
