package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import org.primefaces.model.TreeNode;

/**
 *
 * @author alexis.guiberteau
 */
public class ArticleModel {

    private ArticleRead articleRead;

    private final TreeNode categories;

    private TreeNode selectedSubCategory;

    private final StringBuilder errorFileContent;

    public ArticleModel(ArticleRead articleRead, TreeNode categories) {
        this.articleRead = articleRead;
        this.categories = categories;
        this.errorFileContent = new StringBuilder();
    }

    public ArticleRead getArticleRead() {
        return articleRead;
    }

    public void setArticleRead(ArticleRead articleRead) {
        this.articleRead = articleRead;
    }

    public TreeNode getSelectedSubCategory() {
        return selectedSubCategory;
    }

    public void setSelectedSubCategory(TreeNode selectedSubCategory) {
        this.selectedSubCategory = selectedSubCategory;
    }

    public StringBuilder getErrorFileContent() {
        return errorFileContent;
    }

    public TreeNode getCategories() {
        return categories;
    }

}
