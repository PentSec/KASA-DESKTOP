package com.tplinkra.common.listing;

/* JADX INFO: loaded from: classes7.dex */
public class StringFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "string";
    private String contains;

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private String f72424eq;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private String f72425ne;
    private String startsWith;

    public static StringFilterBuilder builder() {
        return new StringFilterBuilder();
    }

    public String getContains() {
        return this.contains;
    }

    public String getEq() {
        return this.f72424eq;
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return "string";
    }

    public String getNe() {
        return this.f72425ne;
    }

    public String getStartsWith() {
        return this.startsWith;
    }

    public void setContains(String str) {
        this.contains = str;
    }

    public void setEq(String str) {
        this.f72424eq = str;
    }

    public void setNe(String str) {
        this.f72425ne = str;
    }

    public void setStartsWith(String str) {
        this.startsWith = str;
    }
}
