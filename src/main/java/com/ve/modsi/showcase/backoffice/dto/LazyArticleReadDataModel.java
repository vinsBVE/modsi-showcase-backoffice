package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.ArticleControllerApi;
import com.ve.modsi.showcase.rest.client.api.model.ArticleFilter;
import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.Filter;
import com.ve.modsi.showcase.rest.client.api.model.PageArticleRead;
import com.ve.sb.starter.common.util.VeDateUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author alexis.guiberteau
 */
public class LazyArticleReadDataModel extends LazyDataModel<ArticleRead> {

    private static final long serialVersionUID = 1L;

    private FilterDto filter;

    private List<ArticleRead> articleReads;

    private final ArticleControllerApi articleControllerApi;

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        int count = 0;
        if (this.filter != null) {
            count = this.articleControllerApi.internalArticlesListPut(this.getArticleFilters(), null, null, 0, 1, new ArrayList<>()).getTotalElements().intValue();
        }
        return count;
    }

    @Override
    public List<ArticleRead> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
        this.articleReads = new ArrayList<>();
        if (this.filter != null) {
            PageArticleRead pageArticleRead = this.articleControllerApi.internalArticlesListPut(this.getArticleFilters(), null, null, first / pageSize, pageSize, new ArrayList<>());
            this.articleReads = pageArticleRead.getContent();

        }
        return this.articleReads;
    }

    @Override
    public ArticleRead getRowData(String rowKey) {
        for (ArticleRead articleRead : this.articleReads) {
            if (articleRead.getId() == Integer.parseInt(rowKey)) {
                return articleRead;
            }
        }

        return null;
    }

    @Override
    public String getRowKey(ArticleRead articleRead) {
        return String.valueOf(articleRead.getId());
    }

    public LazyArticleReadDataModel(FilterDto filterDto, ArticleControllerApi articleControllerApi) {
        this.filter = filterDto;
        this.articleControllerApi = articleControllerApi;
    }

    public FilterDto getFilter() {
        return filter;
    }

    public void setFilter(FilterDto filterDto) {
        this.filter = filterDto;
    }

    private List<ArticleFilter> getArticleFilters() {
        List<ArticleFilter> articleFilters = new ArrayList<>();

        this.addFilter(articleFilters, Filter.SUBCATEGORYID, this.filter.getSubCategoryId());
        this.addFilter(articleFilters, Filter.CATEGORYID, this.filter.getCategoryId());
        this.addFilter(articleFilters, Filter.ACTIVE, this.filter.getActive());
        this.addFilter(articleFilters, Filter.SEARCHTERMS, this.filter.getSearchTerms());
        this.addFilter(articleFilters, Filter.ENDDATE, this.filter.getEndDate());
        this.addFilter(articleFilters, Filter.STARTDATE, this.filter.getStartDate());

        return articleFilters;
    }

    private void addFilter(List<ArticleFilter> articleFilters, Filter filter, Object value) {
        if (value != null) {
            ArticleFilter articleFilter = new ArticleFilter();
            articleFilter.setFilter(filter);
            articleFilter.setValue(value instanceof Date ? VeDateUtils.format((Date) value) : value);
            articleFilters.add(articleFilter);
        }
    }

}
