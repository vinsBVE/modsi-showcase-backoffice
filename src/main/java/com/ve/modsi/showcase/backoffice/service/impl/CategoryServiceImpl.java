package com.ve.modsi.showcase.backoffice.service.impl;

import com.ve.modsi.showcase.backoffice.enumeration.CatType;
import com.ve.modsi.showcase.backoffice.service.CategoryService;
import com.ve.modsi.showcase.rest.client.api.CategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.model.CategoryTree;
import com.ve.modsi.showcase.rest.client.api.model.SubCategoryTree;
import java.util.List;
import java.util.Objects;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de gestion des catégories
 *
 * @author alexis.guiberteau
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryControllerApi categoryControllerApi;

    @Override
    public TreeNode getCategories(Long selectedSubCatId) {

        List<CategoryTree> categoryTrees = this.categoryControllerApi.internalCategoriesGet(null, null);

        CategoryTree root = new CategoryTree();
        root.setLabel("Root");
        TreeNode rootNode = new DefaultTreeNode(root, null);
        rootNode.setExpanded(true);
        CategoryTree rootCategory = new CategoryTree();
        rootCategory.setLabel("Root");
        TreeNode rootCategoryTree = new DefaultTreeNode(rootCategory, rootNode);
        rootCategoryTree.setExpanded(true);
        rootCategoryTree.setSelectable(false);
        for (CategoryTree categoryTree : categoryTrees) {
            TreeNode category = new DefaultTreeNode(categoryTree, rootCategoryTree);
            category.setType(CatType.CATEGORY.getCode());
            category.setExpanded(true);
            category.setSelectable(false);
            for (SubCategoryTree subCategoryTree : categoryTree.getSubCategoryTreeDto()) {
                TreeNode subCategory = new DefaultTreeNode(subCategoryTree, category);
                subCategory.setSelected(Objects.equals(selectedSubCatId, subCategoryTree.getId()));
                subCategory.setType(CatType.SUB_CATEGORY.getCode());
            }

        }
        return rootNode;
    }

}
