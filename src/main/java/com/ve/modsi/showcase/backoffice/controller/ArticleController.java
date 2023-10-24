package com.ve.modsi.showcase.backoffice.controller;

import com.ve.modsi.showcase.backoffice.dto.ArticleModel;
import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.ArticleSave;
import com.ve.modsi.showcase.rest.client.api.model.SubCategoryTree;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import java.io.IOException;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;

/**
 *
 * @author alexis.guiberteau
 */
@Controller
@Scope ("view")
public class ArticleController extends CommonController implements Serializable {

    private ArticleModel articleModel;

    /**
     * Le numéro de version de la classe.
     */
    private static final long serialVersionUID = 1L;

    @PostConstruct
    public void postConstruct() {
        String articleId = (String) this.getRequestParameter("articleId");
        ArticleRead articleRead = StringUtils.isNotBlank(articleId)
                ? this.getArticleControllerApi().internalArticlesIdGet(Long.valueOf(articleId), null, null) : new ArticleRead();
        this.articleModel = new ArticleModel(articleRead, this.getCategoryService().getCategories(articleRead.getSubCategoryId()));
    }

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
            articleSave.setSubCategoryId(((SubCategoryTree) this.articleModel.getSelectedSubCategory().getData()).getId());
            articleSave.setSubTitle(this.articleModel.getArticleRead().getSubTitle());
            articleSave.setTitle(this.articleModel.getArticleRead().getTitle());
            articleSave.setDescription(this.articleModel.getArticleRead().getDescription());
            articleSave.setCreatedBy(this.articleModel.getArticleRead().getCreatedBy());
            if (this.articleModel.getArticleRead().getId() == null) {
                articleSave.setCreatedBy("BO");
                this.getArticleControllerApi().internalArticlesPost(articleSave, null, null);
                this.articleModel.setArticleRead(new ArticleRead());
                this.articleModel.setSelectedSubCategory(null);
                this.addMessage(null, FacesMessage.SEVERITY_INFO, "Succès", "L'article a été créé avec succès");
            } else {
                this.articleModel.setArticleRead(this.getArticleControllerApi().internalArticlesIdPut(articleSave, this.articleModel.getArticleRead().getId(), null, null));
                this.addMessage(FacesMessage.SEVERITY_INFO, "Succès", "L'article a été modifié avec succès");
            }
        } else {
            this.addMessage(FacesMessage.SEVERITY_ERROR, "Error", "L'url de l'image est invalide. On doit pouvoir voir un aperçu de l'image si l'url répond 200.");
            this.addMessage("article_form:article_image_href", FacesMessage.SEVERITY_ERROR, "Error", "L'url de l'image est invalide. On doit pouvoir voir un aperçu de l'image si l'url répond 200.");
        }
    }

    public ArticleModel getArticleModel() {
        return articleModel;
    }

    public void setArticleModel(ArticleModel articleModel) {
        this.articleModel = articleModel;
    }

}
