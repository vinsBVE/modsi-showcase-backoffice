package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.dto.ArticleModel;
import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.ArticleSave;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;
import java.io.IOException;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;

/**
 * Page d'un article.
 *
 * @author alexis.guiberteau
 */
@Controller
@Scope ("view")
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
    @Override
    public void postConstruct() {
        // Récupération des paramètres en entrée
        String articleId = (String) this.getJsfHelper().getRequestParameter("articleId");
        String subCategoryId = (String) this.getJsfHelper().getRequestParameter("subCategoryId");
        // Récupération de l'article associé
        ArticleRead articleRead = StringUtils.isNotBlank(articleId)
                ? this.getArticleControllerApi().internalArticlesIdGet(Long.valueOf(articleId), null, null) : new ArticleRead();

        // Initialisation du model
        this.articleModel = new ArticleModel(articleRead);
        this.articleModel.setCategoriesAndTransform(this.getCategoryControllerApi().internalCategoriesGet(null, null));
        this.articleModel.setSubCategorySelection(articleRead.getSubCategoryId() == null ? NumberUtils.createLong(subCategoryId) : articleRead.getSubCategoryId());
    }

    /**
     * Sauvegarde de l'article.
     */
    public void save() {
        boolean isUrlOk = Boolean.FALSE;
        //Validation de l'url de l'image
        HttpURLConnection connection = null;
        try {
            URL url = new URL(this.articleModel.getArticleRead().getImageUrl());
            connection = (HttpURLConnection) url.openConnection();
            isUrlOk = HttpStatus.OK == HttpStatus.resolve(connection.getResponseCode());
        } catch (IOException e) {
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        if (isUrlOk) {
            ArticleSave articleSave = new ArticleSave();
            articleSave.setActive(this.articleModel.getArticleRead().getActive());
            articleSave.setImageUrl(this.articleModel.getArticleRead().getImageUrl());
            articleSave.setSubCategoryId(this.articleModel.getSubCategorySelection());
            articleSave.setSubTitle(this.articleModel.getArticleRead().getSubTitle());
            articleSave.setTitle(this.articleModel.getArticleRead().getTitle());
            articleSave.setDescription(this.articleModel.getArticleRead().getDescription());
            articleSave.setCreatedBy(this.articleModel.getArticleRead().getCreatedBy());
            if (this.articleModel.getArticleRead().getId() == null) {
                articleSave.setCreatedBy("ADMIN");
                this.getArticleControllerApi().internalArticlesPost(articleSave, null, null);
                this.articleModel.setArticleRead(new ArticleRead());
                this.articleModel.setSubCategorySelection(null);
                this.getJsfHelper().addInfoMessage("Succès", "L'article a été créé avec succès");
            } else {
                this.articleModel.setArticleRead(this.getArticleControllerApi().internalArticlesIdPut(articleSave, this.articleModel.getArticleRead().getId(), null, null));
                this.getJsfHelper().addInfoMessage("Succès", "L'article a été modifié avec succès");
            }
        } else {
            this.getJsfHelper().addErrorMessage("Error", "L'url de l'image est invalide. On doit pouvoir voir un aperçu de l'image si l'url répond 200.");
            this.getJsfHelper().addErrorMessage("article_form:article_image_href", "Error", "L'url de l'image est invalide. On doit pouvoir voir un aperçu de l'image si l'url répond 200.");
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
        this.getArticleControllerApi().internalArticlesIdDelete(id, null, null);
        final Flash flash = FacesContext.getCurrentInstance().getExternalContext().getFlash();
        flash.setKeepMessages(true);
        this.getJsfHelper().addInfoMessage("Succès", "L'article à été supprimé avec succés");
        this.getJsfHelper().redirect("index.xhtml?faces-redirect=true");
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
