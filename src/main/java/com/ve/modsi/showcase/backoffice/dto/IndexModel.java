package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.CategoryTree;
import com.ve.modsi.showcase.rest.client.api.model.SubCategoryRead;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author thibaud.bioulac
 */
public class IndexModel implements Serializable {

    private static final long serialVersionUID = 6798795895522999953L;

    private LazyArticleReadDataModel articles;

    private ArticleRead selectedArticle;

    private FilterDto filter;

    private List<CategoryTree> categories;

    private List<SubCategoryRead> subCategories;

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

    public ArticleRead getSelectedArticle() {
        return selectedArticle;
    }

    public void setSelectedArticle(ArticleRead selectedArticle) {
        this.selectedArticle = selectedArticle;
    }

    public FilterDto getFilter() {
        return filter;
    }

    public void setFilter(FilterDto filter) {
        this.filter = filter;
    }

    /**
     * Définit la propriété subCategories.
     *
     * @param subCategories la propriété subCategories à définir.
     */
    public void setSubCategories(List<SubCategoryRead> subCategories) {
        this.subCategories = subCategories;
    }

    /**
     * Retourne la propriété subCategories.
     *
     * @return la propriété subCategories
     */
    public List<SubCategoryRead> getSubCategories() {
        return this.subCategories;
    }

    /**
     * Définit la propriété categories.
     *
     * @param categories la propriété categories à définir.
     */
    public void setCategories(List<CategoryTree> categories) {
        this.categories = categories;
    }

    /**
     * Retourne la propriété categories.
     *
     * @return la propriété categories
     */
    public List<CategoryTree> getCategories() {
        return this.categories;
    }

}
