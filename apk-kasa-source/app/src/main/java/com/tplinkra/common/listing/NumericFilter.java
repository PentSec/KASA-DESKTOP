package com.tplinkra.common.listing;

/* JADX INFO: loaded from: classes7.dex */
public class NumericFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "numeric";

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private Long f72413eq;

    /* JADX INFO: renamed from: gt, reason: collision with root package name */
    private Long f72414gt;
    private Long gte;

    /* JADX INFO: renamed from: lt, reason: collision with root package name */
    private Long f72415lt;
    private Long lte;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private Long f72416ne;

    public static NumericFilterBuilder builder() {
        return new NumericFilterBuilder();
    }

    public Long getEq() {
        return this.f72413eq;
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return FILTER_TYPE;
    }

    public Long getGt() {
        return this.f72414gt;
    }

    public Long getGte() {
        return this.gte;
    }

    public Long getLt() {
        return this.f72415lt;
    }

    public Long getLte() {
        return this.lte;
    }

    public Long getNe() {
        return this.f72416ne;
    }

    public boolean isBoundedRange() {
        return ((this.f72415lt == null && this.lte == null) || (this.f72414gt == null && this.gte == null)) ? false : true;
    }

    public boolean isRange() {
        return (this.f72415lt == null && this.lte == null && this.f72414gt == null && this.gte == null) ? false : true;
    }

    public void setEq(Long l11) {
        this.f72413eq = l11;
    }

    public void setGt(Long l11) {
        this.f72414gt = l11;
    }

    public void setGte(Long l11) {
        this.gte = l11;
    }

    public void setLt(Long l11) {
        this.f72415lt = l11;
    }

    public void setLte(Long l11) {
        this.lte = l11;
    }

    public void setNe(Long l11) {
        this.f72416ne = l11;
    }
}
