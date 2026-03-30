package com.tplinkra.common.listing;

/* JADX INFO: loaded from: classes7.dex */
public class DecimalFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "decimal";

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private Double f72403eq;

    /* JADX INFO: renamed from: gt, reason: collision with root package name */
    private Double f72404gt;
    private Double gte;

    /* JADX INFO: renamed from: lt, reason: collision with root package name */
    private Double f72405lt;
    private Double lte;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private Double f72406ne;

    public Double getEq() {
        return this.f72403eq;
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return FILTER_TYPE;
    }

    public Double getGt() {
        return this.f72404gt;
    }

    public Double getGte() {
        return this.gte;
    }

    public Double getLt() {
        return this.f72405lt;
    }

    public Double getLte() {
        return this.lte;
    }

    public Double getNe() {
        return this.f72406ne;
    }

    public boolean isBoundedRange() {
        return ((this.f72405lt == null && this.lte == null) || (this.f72404gt == null && this.gte == null)) ? false : true;
    }

    public boolean isRange() {
        return (this.f72405lt == null && this.lte == null && this.f72404gt == null && this.gte == null) ? false : true;
    }

    public void setEq(Double d11) {
        this.f72403eq = d11;
    }

    public void setGt(Double d11) {
        this.f72404gt = d11;
    }

    public void setGte(Double d11) {
        this.gte = d11;
    }

    public void setLt(Double d11) {
        this.f72405lt = d11;
    }

    public void setLte(Double d11) {
        this.lte = d11;
    }

    public void setNe(Double d11) {
        this.f72406ne = d11;
    }
}
