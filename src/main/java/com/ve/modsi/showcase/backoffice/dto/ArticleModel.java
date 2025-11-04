package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.model.Article;
import jakarta.faces.model.SelectItem;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author alexis.guiberteau
 */
public class ArticleModel implements Serializable {

    private static final long serialVersionUID = 1978536969104517530L;

    private Article article;

    private List<SelectItem> categories;

    private Long subCategorySelection;

    private final StringBuilder errorFileContent;

    public ArticleModel(Article article) {
        this.article = article;
        this.errorFileContent = new StringBuilder();
    }

    public Article getArticle() {
        return this.article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public StringBuilder getErrorFileContent() {
        return this.errorFileContent;
    }

    /**
     * Définit la propriété categories.
     *
     * @param categories la propriété categories à définir.
     */
    public void setCategories(List<SelectItem> categories) {
        this.categories = categories;
    }

    /**
     * Retourne la propriété categories.
     *
     * @return la propriété categories
     */
    public List<SelectItem> getCategories() {
        return this.categories;
    }

    /**
     * Définit la propriété subCategorySelection.
     *
     * @param subCategorySelection la propriété subCategorySelection à définir.
     */
    public void setSubCategorySelection(Long subCategorySelection) {
        this.subCategorySelection = subCategorySelection;
    }

    /**
     * Retourne la propriété subCategorySelection.
     *
     * @return la propriété subCategorySelection
     */
    public Long getSubCategorySelection() {
        return this.subCategorySelection;
    }

}
