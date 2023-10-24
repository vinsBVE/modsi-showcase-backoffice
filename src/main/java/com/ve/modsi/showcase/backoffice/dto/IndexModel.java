package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.CategoryTree;
import com.ve.modsi.showcase.rest.client.api.model.SubCategoryRead;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author alexis.guiberteau
 */
public class IndexModel {

    private LazyArticleReadDataModel articles;

    private FilterDto filter;

    private ArticleRead selectedArticle;

    private List<CategoryTree> categories;

    private List<SubCategoryRead> subCategoryReads;

    public IndexModel() {

    }

    public LazyArticleReadDataModel getArticles() {
        if (!Objects.equals(this.filter, this.articles.getFilter())) {
            this.articles.setFilter(this.filter);
        }
        return this.articles;
    }

    public void setArticles(LazyArticleReadDataModel articles) {
        this.articles = articles;
    }

    public FilterDto getFilter() {
        return filter;
    }

    public void setFilter(FilterDto filter) {
        this.filter = filter;
    }

    public ArticleRead getSelectedArticle() {
        return selectedArticle;
    }

    public void setSelectedArticle(ArticleRead selectedArticle) {
        this.selectedArticle = selectedArticle;
    }

    public List<CategoryTree> getCategories() {
        return categories;
    }

    public void setCategories(List<CategoryTree> categories) {
        this.categories = categories;
    }

    /**
     * Définit la propriété subCategoryReads.
     *
     * @param subCategoryReads la propriété subCategoryReads à définir.
     */
    public void setSubCategoryReads(List<SubCategoryRead> subCategoryReads) {
        this.subCategoryReads = subCategoryReads;
    }

    /**
     * Retourne la propriété subCategoryReads.
     *
     * @return la propriété subCategoryReads
     */
    public List<SubCategoryRead> getSubCategoryReads() {
        return this.subCategoryReads;
    }

}
