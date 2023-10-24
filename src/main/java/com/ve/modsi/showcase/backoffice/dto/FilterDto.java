package com.ve.modsi.showcase.backoffice.dto;

import java.util.Date;
import java.util.Objects;

/**
 *
 * @author alexis.guiberteau
 */
public class FilterDto {

    private Long categoryId;

    private Long subCategoryId;

    private Date startDate;

    private Date endDate;

    private String searchTerms;

    private Boolean active;

    public Long getSubCategoryId() {
        return subCategoryId;
    }

    public void setSubCategoryId(Long subCategoryId) {
        this.subCategoryId = subCategoryId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getSearchTerms() {
        return searchTerms;
    }

    public void setSearchTerms(String searchTerms) {
        this.searchTerms = searchTerms;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public FilterDto() {
    }

    /**
     * Définit la propriété categoryId.
     *
     * @param categoryId la propriété categoryId à définir.
     */
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * Retourne la propriété categoryId.
     *
     * @return la propriété categoryId
     */
    public Long getCategoryId() {
        return this.categoryId;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.categoryId);
        hash = 67 * hash + Objects.hashCode(this.subCategoryId);
        hash = 67 * hash + Objects.hashCode(this.startDate);
        hash = 67 * hash + Objects.hashCode(this.endDate);
        hash = 67 * hash + Objects.hashCode(this.searchTerms);
        hash = 67 * hash + Objects.hashCode(this.active);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final FilterDto other = (FilterDto) obj;
        if (!Objects.equals(this.searchTerms, other.searchTerms)) {
            return false;
        }

        if (!Objects.equals(this.categoryId, other.categoryId)) {
            return false;
        }

        if (!Objects.equals(this.subCategoryId, other.subCategoryId)) {
            return false;
        }
        if (!Objects.equals(this.startDate, other.startDate)) {
            return false;
        }
        if (!Objects.equals(this.endDate, other.endDate)) {
            return false;
        }
        if (!Objects.equals(this.active, other.active)) {
            return false;
        }
        return true;
    }

}
