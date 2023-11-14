package com.ve.modsi.showcase.backoffice.dto;

import com.ve.modsi.showcase.rest.client.api.ArticleControllerApi;
import com.ve.modsi.showcase.rest.client.api.model.ArticleRead;
import com.ve.modsi.showcase.rest.client.api.model.PageArticleRead;
import java.util.ArrayList;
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
            count = this.articleControllerApi.internalArticlesListGet(this.filter.getActive(),
                    this.filter.getCategoryId(), this.filter.getEndDate(), null, 0, this.filter.getSearchTerms(), null, 1,
                    new ArrayList<>(), this.filter.getStartDate(), this.filter.getSubCategoryId()).getTotalElements().intValue();
        }
        return count;
    }

    @Override
    public List<ArticleRead> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
        this.articleReads = new ArrayList<>();
        if (this.filter != null) {
            PageArticleRead pageArticleRead
                    = this.articleControllerApi.internalArticlesListGet(this.filter.getActive(),
                            this.filter.getCategoryId(), this.filter.getEndDate(), null, first / pageSize, this.filter.getSearchTerms(), null, pageSize,
                            new ArrayList<>(), this.filter.getStartDate(), this.filter.getSubCategoryId());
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

}
