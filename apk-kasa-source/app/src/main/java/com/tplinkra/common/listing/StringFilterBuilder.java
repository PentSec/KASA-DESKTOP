package com.tplinkra.common.listing;

/* JADX INFO: loaded from: classes7.dex */
public class StringFilterBuilder {
    private String contains;

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private String f72426eq;
    private String key;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private String f72427ne;
    private String startsWith;

    public StringFilter build() {
        StringFilter stringFilter = new StringFilter();
        stringFilter.setKey(this.key);
        stringFilter.setEq(this.f72426eq);
        stringFilter.setNe(this.f72427ne);
        stringFilter.setContains(this.contains);
        stringFilter.setStartsWith(this.startsWith);
        return stringFilter;
    }

    public StringFilterBuilder contains(String str) {
        this.contains = str;
        return this;
    }

    public StringFilterBuilder eq(String str) {
        this.f72426eq = str;
        return this;
    }

    public StringFilterBuilder key(String str) {
        this.key = str;
        return this;
    }

    public StringFilterBuilder ne(String str) {
        this.f72427ne = str;
        return this;
    }

    public StringFilterBuilder startsWith(String str) {
        this.startsWith = str;
        return this;
    }
}
