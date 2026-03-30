package com.tplinkra.common.listing;

/* JADX INFO: loaded from: classes7.dex */
public class BooleanFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "boolean";

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private Boolean f72396eq;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private Boolean f72397ne;

    public Boolean getEq() {
        return this.f72396eq;
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return "boolean";
    }

    public Boolean getNe() {
        return this.f72397ne;
    }

    public void setEq(Boolean bool) {
        this.f72396eq = bool;
    }

    public void setNe(Boolean bool) {
        this.f72397ne = bool;
    }
}
