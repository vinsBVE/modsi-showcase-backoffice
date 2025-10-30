package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.model.Article;
import com.ve.modsi.showcase.rest.client.api.model.Category;
import com.ve.modsi.showcase.rest.client.api.model.SubCategory;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author thibaud.bioulac
 */
public class IndexModel implements Serializable {

    private static final long serialVersionUID = 6798795895522999953L;

    private LazyArticleDataModel articles;

    private Article selectedArticle;

    private FilterDto filter;

    private List<Category> categories;

    private List<SubCategory> subCategories;

    public IndexModel() {

    }

    public LazyArticleDataModel getArticles() {
        if (!Objects.equals(this.filter, this.articles.getFilter())) {
            this.articles.setFilter(this.filter);
        }
        return this.articles;
    }

    public void setArticles(LazyArticleDataModel articles) {
        this.articles = articles;
    }

    public Article getSelectedArticle() {
        return this.selectedArticle;
    }

    public void setSelectedArticle(Article selectedArticle) {
        this.selectedArticle = selectedArticle;
    }

    public FilterDto getFilter() {
        return this.filter;
    }

    public void setFilter(FilterDto filter) {
        this.filter = filter;
    }

    /**
     * Définit la propriété subCategories.
     *
     * @param subCategories la propriété subCategories à définir.
     */
    public void setSubCategories(List<SubCategory> subCategories) {
        this.subCategories = subCategories;
    }

    /**
     * Retourne la propriété subCategories.
     *
     * @return la propriété subCategories
     */
    public List<SubCategory> getSubCategories() {
        return this.subCategories;
    }

    /**
     * Définit la propriété categories.
     *
     * @param categories la propriété categories à définir.
     */
    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    /**
     * Retourne la propriété categories.
     *
     * @return la propriété categories
     */
    public List<Category> getCategories() {
        return this.categories;
    }

}
