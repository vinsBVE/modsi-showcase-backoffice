package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.dto.FilterDto;
import com.ve.modsi.showcase.backoffice.dto.IndexModel;
import com.ve.modsi.showcase.backoffice.dto.LazyArticleReadDataModel;
import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

/**
 *
 * @author alexis.guiberteau
 */
@Controller
@Scope ("view")
public class IndexController extends CommonController implements Serializable {

    private IndexModel indexModel;

    /**
     * Le numéro de version de la classe.
     */
    private static final long serialVersionUID = 1L;

    @Override
    @PostConstruct
    public void postConstruct() {
        this.indexModel = new IndexModel();
        this.indexModel.setFilter(new FilterDto());
        this.indexModel.setCategories(this.getCategoryControllerApi().internalCategoriesGet(null, null));
        this.indexModel.setArticles(new LazyArticleReadDataModel(new FilterDto(), this.getArticleControllerApi()));
    }

    public void loadSubCategories() {
        this.indexModel.setSubCategoryReads(
                this.getSubCategoryControllerApi().internalSubcategoriesCategoryCategoryidGet(
                        this.indexModel.getFilter().getCategoryId(), null, 0, null, Integer.MAX_VALUE, new ArrayList<>()).getContent());

    }

    public void loadSelectedArticle(ArticleRead selectedArticle) {
        this.indexModel.setSelectedArticle(selectedArticle);
    }

    public void deleteArticle() {
        this.getArticleControllerApi().internalArticlesIdDelete(this.indexModel.getSelectedArticle().getId(), null, null);

    }

    public void redirect(Long articleId) throws IOException {
        this.getJsfHelper().redirect("articleForm.xhtml?articleId=" + articleId);
    }

    public IndexModel getIndexModel() {
        return indexModel;
    }

    public void setIndexModel(IndexModel indexModel) {
        this.indexModel = indexModel;
    }

}
