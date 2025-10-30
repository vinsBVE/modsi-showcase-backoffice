package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.dto.ArticleModel;
import com.ve.modsi.showcase.rest.client.api.model.Article;
import com.ve.sb.starter.layout.bo.constant.BackofficeConstants;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;
import java.io.IOException;
import java.io.Serializable;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.joinfaces.viewscope.ViewScope;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Controller;

/**
 * Page d'un article.
 *
 * @author alexis.guiberteau
 */
@Controller
@Scope (scopeName = ViewScope.SCOPE_VIEW, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class ArticleController extends CommonController implements Serializable {

    /**
     * Le numéro de version de la classe.
     */
    private static final long serialVersionUID = 5415300056459702419L;

    private ArticleModel articleModel;

    /**
     * Le {@link PostConstruct}.
     */
    @PostConstruct
    public void postConstruct() {
        // Récupération des paramètres en entrée
        String articleId = (String) this.getServiceLocator().getJsfHelper().getRequestParameter("articleId");
        String subCategoryId = (String) this.getServiceLocator().getJsfHelper().getRequestParameter("subCategoryId");
        // Récupération de l'article associé
        Article article = StringUtils.isNotBlank(articleId)
                          ? this.getServiceLocator().getArticleControllerApi().internalArticlesIdGet(Long.valueOf(articleId), null, null) : new Article();

        // Initialisation du model
        this.articleModel = new ArticleModel(article);
        this.articleModel.setCategories(this.getServiceLocator().getCategoryService().getSelectItemCategories());
        this.articleModel.setSubCategorySelection(article.getSubCategoryId() == null ? NumberUtils.createLong(subCategoryId) : article.getSubCategoryId());
    }

    /**
     * Construction dynamique du fil d'ariane en fonction s'il s'agit d'un ajout d'article ou bien d'une mise en joute
     */
    public void setBreadcrumb() {
        FacesContext.getCurrentInstance().getExternalContext().getRequestMap().put(BackofficeConstants.BREADCRUMB_VALUE, StringUtils.defaultIfBlank(
                this.articleModel.getArticle().getTitle(), "modsi.sc.bo.breadcrumb.article.add"));
        FacesContext.getCurrentInstance().getExternalContext().getRequestMap().put(BackofficeConstants.BREADCRUMB_OUTCOME, BackofficeConstants.BREADCRUMB_CURRENT_PAGE);
    }

    /**
     * Sauvegarde de l'article.
     */
    public void save() {
        if (this.articleModel.getArticle().getId() == null) {
            this.articleModel.getArticle().setCreatedBy("BO");
            this.articleModel.getArticle().setSubCategoryId(this.articleModel.getSubCategorySelection());
            this.getServiceLocator().getArticleControllerApi().internalArticlesPost(this.articleModel.getArticle(), null, null);
            this.articleModel.setArticle(new Article());
            this.articleModel.setSubCategorySelection(null);
            this.getServiceLocator().getJsfHelper().addInfoMessage("Succès", "L'article a été créé avec succès");
        } else {
            this.articleModel.setArticle(this.getServiceLocator().getArticleControllerApi().internalArticlesIdPut(this.articleModel.getArticle(), this.articleModel.getArticle().getId(), null, null));
            this.getServiceLocator().getJsfHelper().addInfoMessage("Succès", "L'article a été modifié avec succès");
        }

    }

    /**
     * Suppression d'un article.
     *
     * @param id
     *
     * @throws IOException
     */
    public void deleteArticle(Long id) throws IOException {
        this.getServiceLocator().getArticleControllerApi().internalArticlesIdDelete(id, null, null);
        final Flash flash = FacesContext.getCurrentInstance().getExternalContext().getFlash();
        flash.setKeepMessages(true);
        this.getServiceLocator().getJsfHelper().addInfoMessage("Succès", "L'article à été supprimé avec succés");
        this.getServiceLocator().getJsfHelper().redirect("index.xhtml?faces-redirect=true");
    }

    /**
     * Définit la propriété articleModel.
     *
     * @param articleModel la propriété articleModel à définir.
     */
    public void setArticleModel(ArticleModel articleModel) {
        this.articleModel = articleModel;
    }

    /**
     * Retourne la propriété articleModel.
     *
     * @return la propriété articleModel
     */
    public ArticleModel getArticleModel() {
        return this.articleModel;
    }

}
