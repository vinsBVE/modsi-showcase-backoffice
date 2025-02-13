package com.ve.modsi.showcase.backoffice.service;

import com.ve.modsi.showcase.rest.client.api.ArticleControllerApi;
import com.ve.modsi.showcase.rest.client.api.CategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.SubCategoryControllerApi;
import com.ve.sb.starter.web.helper.JsfHelper;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author thibaud.bioulac
 */
public interface ServiceLocator {

    CategoryService getCategoryService();

    CategoryControllerApi getCategoryControllerApi();

    SubCategoryControllerApi getSubCategoryControllerApi();

    ArticleControllerApi getArticleControllerApi();

    JsfHelper getJsfHelper();

    RestTemplate getRestTemplate();

}
