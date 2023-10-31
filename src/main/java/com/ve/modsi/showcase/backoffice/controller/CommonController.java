package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.service.CategoryService;
import com.ve.modsi.showcase.rest.client.api.ArticleControllerApi;
import com.ve.modsi.showcase.rest.client.api.CategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.SubCategoryControllerApi;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.IOException;
import org.primefaces.PrimeFaces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.web.servlet.LocaleResolver;

/**
 * Classe parente de l'ensemble des controllers
 *
 * @author alexis.guiberteau
 */
public class CommonController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryControllerApi categoryControllerApi;

    @Autowired
    private SubCategoryControllerApi subCategoryControllerApi;

    @Autowired
    private ArticleControllerApi articleControllerApi;

    @Autowired
    private MessageSource messageBundle;

    @Autowired
    private LocaleResolver localeResolver;

    @PostConstruct
    public void postConstruct() {

    }

    public Object getRequestParameter(String requestParameterId) {
        return FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(requestParameterId);
    }

    public void addMessage(String messageComponentId, FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().
                addMessage(messageComponentId, new FacesMessage(severity, summary, detail));
    }

    public void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        this.addMessage(null, severity, summary, detail);
    }

    public void executeScript(String componentId, String function) {
        PrimeFaces.current().executeScript(String.format("PF('%s').%s()", componentId, function));
    }

    public void executeUpdateAjax(String componentId) {
        PrimeFaces.current().ajax().update(componentId);
    }

    public void redirect(String redirect) throws IOException {
        FacesContext.getCurrentInstance().getExternalContext().redirect(redirect);
    }

    public CategoryService getCategoryService() {
        return categoryService;
    }

    public CategoryControllerApi getCategoryControllerApi() {
        return categoryControllerApi;
    }

    public void setCategoryControllerApi(CategoryControllerApi categoryControllerApi) {
        this.categoryControllerApi = categoryControllerApi;
    }

    public SubCategoryControllerApi getSubCategoryControllerApi() {
        return subCategoryControllerApi;
    }

    public void setSubCategoryControllerApi(SubCategoryControllerApi subCategoryControllerApi) {
        this.subCategoryControllerApi = subCategoryControllerApi;
    }

    public ArticleControllerApi getArticleControllerApi() {
        return articleControllerApi;
    }

    public MessageSource getMessageBundle() {
        return messageBundle;
    }

    public void setMessageBundle(MessageSource messageBundle) {
        this.messageBundle = messageBundle;
    }

    public LocaleResolver getLocaleResolver() {
        return localeResolver;
    }

}
