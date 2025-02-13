package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.dto.FilterDto;
import com.ve.modsi.showcase.backoffice.dto.IndexModel;
import com.ve.modsi.showcase.backoffice.dto.LazyArticleReadDataModel;
import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.ArticleSave;
import com.ve.sb.starter.web.util.VeServletUtils;
import jakarta.annotation.PostConstruct;
import jakarta.faces.component.UIInput;
import jakarta.faces.event.AjaxBehaviorEvent;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import org.apache.commons.lang3.math.NumberUtils;
import org.joinfaces.viewscope.ViewScope;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Controller;

/**
 * Page de la liste des articles.
 *
 * @author thibaud.bioulac
 */
@Controller
@Scope (scopeName = ViewScope.SCOPE_VIEW, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class IndexController extends CommonController implements Serializable {

    /**
     * Le numéro de version de la classe.
     */
    private static final long serialVersionUID = -2995128817303381448L;

    private IndexModel indexModel;

    /**
     * Le {@link PostConstruct}.
     */
    @PostConstruct
    public void postConstruct() {
        // Récupération des paramètres en entrée
        String categoryId = (String) this.getServiceLocator().getJsfHelper().getRequestParameter("categoryId");
        String subCategoryId = (String) this.getServiceLocator().getJsfHelper().getRequestParameter("subCategoryId");

        // Initialisation du filtre
        final FilterDto filterDto = new FilterDto();
        filterDto.setCategoryId(NumberUtils.createLong(categoryId));
        filterDto.setSubCategoryId(NumberUtils.createLong(subCategoryId));

        // Initialisation du model
        this.indexModel = new IndexModel();
        this.indexModel.setFilter(filterDto);
        this.indexModel.setArticles(new LazyArticleReadDataModel(filterDto));
        this.indexModel.setCategories(this.getServiceLocator().getCategoryControllerApi().internalCategoriesGet(null, null));

    }

    /**
     * Chargement des sous-catégories en fonction de la catégorie sélectionnée.
     */
    public void loadSubCategories() {
        if (this.indexModel.getFilter().getCategoryId() == null) {
            this.indexModel.getSubCategories().clear();
        } else {
            this.indexModel.setSubCategories(
                    this.getServiceLocator().getSubCategoryControllerApi().internalSubcategoriesCategoryCategoryidGet(
                            this.indexModel.getFilter().getCategoryId(), null, 0, null, Integer.MAX_VALUE, new ArrayList<>()).getContent());
        }
        this.indexModel.getFilter().setSubCategoryId(null);

    }

    /**
     * Chargement de l'article sélectionné
     *
     * @param selectedArticle
     */
    public void loadSelectedArticle(ArticleRead selectedArticle) {
        this.indexModel.setSelectedArticle(selectedArticle);
    }

    /**
     * Suppression d'un article par le menu contextuel.
     */
    public void deleteArticle() {
        this.getServiceLocator().getArticleControllerApi().internalArticlesIdDelete(this.indexModel.getSelectedArticle().getId(), null, null);
        this.getServiceLocator().getJsfHelper().addInfoMessage("Succès", "L'article n°" + this.indexModel.getSelectedArticle().getId() + " a été supprimé avec succès.");
        this.indexModel.setSelectedArticle(null);
    }

    /**
     * Redirection vers la mise à jour d'un article.
     *
     * @throws IOException
     */
    public void redirect(Long articleId) throws IOException {
        this.getServiceLocator().getJsfHelper().redirect("articleForm.xhtml?articleId=" + articleId);
    }

    /**
     * Mise à jour d'un article par l'intermédiaire des checkboxes.
     *
     * @param articleRead
     */
    public void updateArticle(ArticleRead articleRead) {
        try {
            this.getServiceLocator().getArticleControllerApi().internalArticlesIdPut(this.getArticleSave(articleRead), articleRead.getId(), null, null);
            this.getServiceLocator().getJsfHelper().addInfoMessage("Succès", "L'article n°" + articleRead.getId() + " a été mis à jour avec succès.");
        } catch (Exception e) {
            this.getServiceLocator().getJsfHelper().addInfoMessage("Erreur", "Une erreur est survenue lors de la mise à jour de l'article n°" + articleRead.getId() + ".");

        }
    }

    /**
     * Mise à jour d'un article par l'intermédiaire de la checkbox du tableau.
     *
     * @param event
     */
    public void updateArticles(AjaxBehaviorEvent event) {
        final Boolean value = (Boolean) ((UIInput) event.getComponent()).getValue();
        for (ArticleRead articleRead : this.indexModel.getArticles().getArticleReads()) {
            ArticleSave articleSave = this.getArticleSave(articleRead);
            articleSave.setActive(value);
            try {
                this.getServiceLocator().getArticleControllerApi().internalArticlesIdPut(articleSave, articleRead.getId(), null, null);
            } catch (Exception e) {
                this.getServiceLocator().getJsfHelper().addErrorMessage("Erreur", "Une erreur est survenue lors de la mise à jour de l'article n°" + articleRead.getId() + ".");
            }
        }
    }

    /**
     * Mapping vers l'objet à sauvegarder.
     *
     * @param articleRead
     *
     * @return {@link ArticleSave}
     */
    private ArticleSave getArticleSave(ArticleRead articleRead) {
        ArticleSave articleSave = new ArticleSave();
        articleSave.setActive(articleRead.getActive());
        articleSave.setCreatedBy(articleRead.getCreatedBy());
        articleSave.setImageUrl(articleRead.getImageUrl());
        articleSave.setSubCategoryId(articleRead.getSubCategoryId());
        articleSave.setSubTitle(articleRead.getSubTitle());
        articleSave.setTitle(articleRead.getTitle());
        articleSave.setDescription(articleRead.getDescription());
        return articleSave;
    }

    public IndexModel getIndexModel() {
        return this.indexModel;
    }

    public void setIndexModel(IndexModel indexModel) {
        this.indexModel = indexModel;
    }

    public String getSessiondata() {
        if (VeServletUtils.getSessionAttribute("sessiondata") == null) {
            VeServletUtils.setSessionAttribute("sessiondata", "test  " + Calendar.getInstance().getTime());
        }
        return (String) VeServletUtils.getSessionAttribute("sessiondata");
    }

}
