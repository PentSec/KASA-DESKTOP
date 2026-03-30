package com.tplinkra.common.listing;

/* JADX INFO: loaded from: classes7.dex */
public class NumericFilterBuilder {

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private Long f72417eq;

    /* JADX INFO: renamed from: gt, reason: collision with root package name */
    private Long f72418gt;
    private Long gte;
    private String key;

    /* JADX INFO: renamed from: lt, reason: collision with root package name */
    private Long f72419lt;
    private Long lte;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private Long f72420ne;

    public NumericFilter build() {
        NumericFilter numericFilter = new NumericFilter();
        numericFilter.setKey(this.key);
        numericFilter.setLt(this.f72419lt);
        numericFilter.setLte(this.lte);
        numericFilter.setGt(this.f72418gt);
        numericFilter.setGte(this.gte);
        numericFilter.setEq(this.f72417eq);
        numericFilter.setNe(this.f72420ne);
        return numericFilter;
    }

    public NumericFilterBuilder eq(Long l11) {
        this.f72417eq = l11;
        return this;
    }

    public NumericFilterBuilder gt(Long l11) {
        this.f72418gt = l11;
        return this;
    }

    public NumericFilterBuilder gte(Long l11) {
        this.gte = l11;
        return this;
    }

    public NumericFilterBuilder key(String str) {
        this.key = str;
        return this;
    }

    public NumericFilterBuilder lt(Long l11) {
        this.f72419lt = l11;
        return this;
    }

    public NumericFilterBuilder lte(Long l11) {
        this.lte = l11;
        return this;
    }

    public NumericFilterBuilder ne(Long l11) {
        this.f72420ne = l11;
        return this;
    }
}
