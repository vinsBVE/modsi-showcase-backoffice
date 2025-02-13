package com.ve.modsi.showcase.backoffice.service;

import org.primefaces.model.TreeNode;

/**
 * Interface de gestion des catégories
 *
 * @author alexis.guiberteau
 */
public interface CategoryService {

    TreeNode getCategories(Long selectedSubCatId);

}
