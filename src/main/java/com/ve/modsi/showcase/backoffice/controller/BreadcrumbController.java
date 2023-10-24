package com.ve.modsi.showcase.backoffice.controller;

import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.Map;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.MenuModel;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

/**
 * Controller de gestion du fil d'ariane
 *
 * @author alexis.guiberteau
 */
@Controller
@Scope ("view")
public class BreadcrumbController implements Serializable {

    /**
     * Le numéro de version de la classe.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Construction du fil d'ariane
     */
    public MenuModel getModel() {
        Map<String, Object> params = FacesContext.getCurrentInstance().getExternalContext().getRequestMap();
        Object homeOutcome = params.get("homeOutcome");
        Object value = params.get("value");
        Object outcome = params.get("outcome");

        MenuModel model = new DefaultMenuModel();

        DefaultMenuItem item = new DefaultMenuItem();
        item.setIcon("pi pi-home");
        if (homeOutcome != null) {
            item.setOutcome(String.valueOf(homeOutcome));
        }

        model.getElements().add(item);

        if (value != null) {
            String[] parts = String.valueOf(value).split(",");

            for (int i = 0; i < parts.length; i++) {
                DefaultMenuItem pageItem = new DefaultMenuItem();

                pageItem.setValue(parts[i]);
                if (outcome != null && i == (parts.length - 1)) {
                    pageItem.setOutcome(String.valueOf(outcome));
                }

                model.getElements().add(pageItem);
            }
        }

        return model;
    }

}
