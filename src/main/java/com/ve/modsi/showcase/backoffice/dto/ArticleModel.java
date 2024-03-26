package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.CategoryTree;
import jakarta.faces.model.SelectItem;
import jakarta.faces.model.SelectItemGroup;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alexis.guiberteau
 */
public class ArticleModel implements Serializable {

    private static final long serialVersionUID = 1978536969104517530L;

    private ArticleRead articleRead;

    private List<SelectItem> categories;

    private Long subCategorySelection;

    private final StringBuilder errorFileContent;

    public ArticleModel(ArticleRead articleRead) {
        this.articleRead = articleRead;
        this.errorFileContent = new StringBuilder();
    }

    public ArticleRead getArticleRead() {
        return articleRead;
    }

    public void setArticleRead(ArticleRead articleRead) {
        this.articleRead = articleRead;
    }

    public StringBuilder getErrorFileContent() {
        return errorFileContent;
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
     * Définit la propriété categories.
     *
     * @param categoryTrees
     */
    public void setCategoriesAndTransform(List<CategoryTree> categoryTrees) {
        this.categories = new ArrayList<>();
        categoryTrees.stream().forEach(category -> {

            List<SelectItem> subCats = new ArrayList();
            category.getSubCategoryTreeDto().stream().forEach(subCategory -> {
                SelectItem subCat = new SelectItem(subCategory.getId(), subCategory.getLabel());
                subCats.add(subCat);
            });

            SelectItemGroup cat = new SelectItemGroup(category.getLabel());
            cat.setSelectItems(subCats);
            this.categories.add(cat);
        });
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
