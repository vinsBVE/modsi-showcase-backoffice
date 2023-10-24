package com.ve.modsi.showcase.backoffice.enumeration;

/**
 *
 * @author alexis.guiberteau
 */
public enum CatType {

    CATEGORY("Category"),
    SUB_CATEGORY("SubCategory");

    private final String code;

    private CatType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

}
