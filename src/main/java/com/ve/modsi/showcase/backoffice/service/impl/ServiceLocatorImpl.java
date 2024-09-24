package com.ve.modsi.showcase.backoffice.service.impl;

import com.ve.modsi.showcase.backoffice.service.CategoryService;
import com.ve.modsi.showcase.backoffice.service.ServiceLocator;
import com.ve.modsi.showcase.rest.client.api.ArticleControllerApi;
import com.ve.modsi.showcase.rest.client.api.CategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.SubCategoryControllerApi;
import com.ve.sb.starter.web.constant.WebConstants;
import com.ve.sb.starter.web.helper.JsfHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author thibaud.bioulac
 */
@Service (WebConstants.SERVICE_LOCATOR)
public class ServiceLocatorImpl implements ServiceLocator {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryControllerApi categoryControllerApi;

    @Autowired
    private SubCategoryControllerApi subCategoryControllerApi;

    @Autowired
    private ArticleControllerApi articleControllerApi;

    @Autowired
    private JsfHelper jsfHelper;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public CategoryService getCategoryService() {
        return this.categoryService;
    }

    @Override
    public CategoryControllerApi getCategoryControllerApi() {
        return this.categoryControllerApi;
    }

    @Override
    public SubCategoryControllerApi getSubCategoryControllerApi() {
        return this.subCategoryControllerApi;
    }

    @Override
    public ArticleControllerApi getArticleControllerApi() {
        return this.articleControllerApi;
    }

    @Override
    public JsfHelper getJsfHelper() {
        return this.jsfHelper;
    }

    @Override
    public RestTemplate getRestTemplate() {
        return this.restTemplate;
    }

}
