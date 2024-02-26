package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.service.CategoryService;
import com.ve.modsi.showcase.rest.client.api.ArticleControllerApi;
import com.ve.modsi.showcase.rest.client.api.CategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.SubCategoryControllerApi;
import com.ve.sb.starter.common.context.PortalContextHolder;
import com.ve.sb.starter.web.helper.JsfHelper;
import jakarta.annotation.PostConstruct;
import org.primefaces.context.PrimeFacesContext;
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

    @Autowired
    private JsfHelper jsfHelper;

    @PostConstruct
    public void postConstruct() {
        PrimeFacesContext.getCurrentInstance().getViewRoot().setLocale(PortalContextHolder.getLocale());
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

    public JsfHelper getJsfHelper() {
        return jsfHelper;
    }

    public void setJsfHelper(JsfHelper jsfHelper) {
        this.jsfHelper = jsfHelper;
    }

}
