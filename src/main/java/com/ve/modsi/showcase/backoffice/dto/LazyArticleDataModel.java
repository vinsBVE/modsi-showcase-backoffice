package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.backoffice.service.ServiceLocator;
import com.ve.modsi.showcase.rest.client.api.model.Article;
import com.ve.modsi.showcase.rest.client.api.model.PageArticle;
import com.ve.sb.starter.web.constant.WebConstants;
import com.ve.sb.starter.web.enumeration.Order;
import jakarta.faces.context.FacesContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.math.NumberUtils;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.springframework.web.jsf.FacesContextUtils;

/**
 *
 * @author alexis.guiberteau
 */
public class LazyArticleDataModel extends LazyDataModel<Article> {

    private static final long serialVersionUID = -985960016575844282L;

    private FilterDto filter;

    private List<Article> articles;

    private boolean allArticlesActive;

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        int count = 0;
        if (this.filter != null) {
            count = this.getServiceLocator().getArticleControllerApi().internalArticlesGet(this.filter.getActive(),
                    this.filter.getCategoryId(), this.filter.getEndDate(), null, 0, this.filter.getSearchTerms(), null, 1,
                    new ArrayList<>(), this.filter.getStartDate(), this.filter.getSubCategoryId()).getTotalElements().intValue();
        }
        return count;
    }

    /**
     * Récupération des données du tableau.
     *
     * @param first
     * @param pageSize
     * @param sortBy
     * @param filterBy
     *
     * @return {@link List}
     */
    @Override
    public List<Article> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
        this.articles = new ArrayList<>();
        if (this.filter != null) {
            final List<String> orders = sortBy.entrySet().stream().map(sort -> sort.getKey() + "," + Order.fromSortOrder(sort.getValue().getOrder())).toList();
            PageArticle pageArticle = this.getServiceLocator().getArticleControllerApi().internalArticlesGet(this.filter.getActive(),
                    this.filter.getCategoryId(), this.filter.getEndDate(), null, first / pageSize, this.filter.getSearchTerms(), null, pageSize,
                    orders, this.filter.getStartDate(), this.filter.getSubCategoryId());
            this.articles = pageArticle.getContent();

        }
        this.allArticlesActive = this.articles.stream().allMatch(article -> article.isActive());
        return this.articles;
    }

    @Override
    public Article getRowData(String rowKey) {
        for (Article article : this.articles) {
            if (article.getId().equals(NumberUtils.createLong(rowKey))) {
                return article;
            }
        }

        return null;
    }

    @Override
    public String getRowKey(Article article) {
        return String.valueOf(article.getId());
    }

    public LazyArticleDataModel(FilterDto filterDto) {
        this.filter = filterDto;
    }

    public FilterDto getFilter() {
        return filter;
    }

    public void setFilter(FilterDto filterDto) {
        this.filter = filterDto;
    }

    /**
     * Retourne la propriété articleReads.
     *
     * @return la propriété articleReads
     */
    public List<Article> getArticles() {
        return this.articles;
    }

    /**
     * Définit la propriété isAllArticlesActive.
     *
     * @param allArticlesActive la propriété isAllArticlesActive à définir.
     */
    public void setAllArticlesActive(boolean allArticlesActive) {
        this.allArticlesActive = allArticlesActive;
    }

    /**
     * Retourne la propriété isAllArticlesActive.
     *
     * @return la propriété isAllArticlesActive
     */
    public boolean isAllArticlesActive() {
        return this.allArticlesActive;
    }

    /**
     * Le ServiceLocator.
     *
     * @return ServiceLocator
     */
    protected ServiceLocator getServiceLocator() {
        return (ServiceLocator) FacesContextUtils.getWebApplicationContext(FacesContext.getCurrentInstance()).getBean(WebConstants.SERVICE_LOCATOR);
    }
}
