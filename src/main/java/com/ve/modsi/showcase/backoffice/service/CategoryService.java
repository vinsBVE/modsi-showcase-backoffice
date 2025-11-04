package com.ve.modsi.showcase.backoffice.service;

import jakarta.faces.model.SelectItem;
import java.util.List;
import org.primefaces.model.TreeNode;

/**
 * Interface de gestion des catégories
 *
 * @author alexis.guiberteau
 */
public interface CategoryService {

    /**
     * Construction des données du treeview.
     *
     * @param selectedSubCatId
     *
     * @return {@link TreeNode}
     */
    TreeNode getCategories(Long selectedSubCatId);

    /**
     * Construction de la liste de catégories/sous-catégories pour affichage dans une liste sélectionnable.
     *
     * @return {@link List}
     */
    List<SelectItem> getSelectItemCategories();
}
