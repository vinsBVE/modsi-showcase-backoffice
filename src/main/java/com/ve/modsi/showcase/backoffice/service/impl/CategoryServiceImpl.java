package com.ve.modsi.showcase.backoffice.service.impl;

import com.ve.modsi.showcase.backoffice.enumeration.CatType;
import com.ve.modsi.showcase.backoffice.service.CategoryService;
import com.ve.modsi.showcase.rest.client.api.CategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.SubCategoryControllerApi;
import com.ve.modsi.showcase.rest.client.api.model.Category;
import com.ve.modsi.showcase.rest.client.api.model.Site;
import com.ve.modsi.showcase.rest.client.api.model.SubCategory;
import jakarta.faces.model.SelectItem;
import jakarta.faces.model.SelectItemGroup;
import java.util.ArrayList;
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

    @Autowired
    private SubCategoryControllerApi subCategoryControllerApi;

    @Override
    public TreeNode getCategories(Long selectedSubCatId) {

        List<Category> categoryTrees = this.categoryControllerApi.internalCategoriesGet(null, null, null, 0, Site.DI, Integer.MAX_VALUE, null, null).getContent();

        Category root = new Category();
        root.setLabel("Root");
        TreeNode rootNode = new DefaultTreeNode(root, null);
        rootNode.setExpanded(true);
        Category rootCategory = new Category();
        rootCategory.setLabel("Root");
        TreeNode rootCategoryTree = new DefaultTreeNode(rootCategory, rootNode);
        rootCategoryTree.setExpanded(true);
        rootCategoryTree.setSelectable(false);
        for (Category category : categoryTrees) {
            TreeNode newCategory = new DefaultTreeNode(category, rootCategoryTree);
            newCategory.setType(CatType.CATEGORY.getCode());
            newCategory.setExpanded(true);
            final List<SubCategory> subCategories = this.subCategoryControllerApi.internalCategoriesCategoryidCategoriesGet(category.getId(), null, 0, null, Integer.MAX_VALUE, null).getContent();
            for (SubCategory subCategory : subCategories) {
                TreeNode newSubCategory = new DefaultTreeNode(subCategory, newCategory);
                newSubCategory.setSelected(Objects.equals(selectedSubCatId, subCategory.getId()));
                newSubCategory.setType(CatType.SUB_CATEGORY.getCode());
            }

        }
        return rootNode;
    }

    @Override
    public List<SelectItem> getSelectItemCategories() {
        final List<Category> categories = this.categoryControllerApi.internalCategoriesGet(null, null, null, 0, null, Integer.MAX_VALUE, null, null).getContent();
        final List<SelectItem> selectItemCategories = new ArrayList();
        categories.stream().forEach(category -> {

            List<SelectItem> subCats = new ArrayList();
            this.subCategoryControllerApi.internalCategoriesCategoryidCategoriesGet(category.getId(), null, 0, null, Integer.MAX_VALUE, null).getContent().stream().forEach(subCategory -> {
                SelectItem subCat = new SelectItem(subCategory.getId(), subCategory.getLabel());
                subCats.add(subCat);
            });

            SelectItemGroup cat = new SelectItemGroup(category.getLabel());
            cat.setSelectItems(subCats);
            selectItemCategories.add(cat);
        });

        return selectItemCategories;
    }
}
