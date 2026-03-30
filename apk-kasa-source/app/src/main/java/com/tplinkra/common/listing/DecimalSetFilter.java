package com.tplinkra.common.listing;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class DecimalSetFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "decimalSet";

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private Set<Double> f72407in;
    private Set<Double> notIn;

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return FILTER_TYPE;
    }

    public Set<Double> getIn() {
        return this.f72407in;
    }

    public Set<Double> getNotIn() {
        return this.notIn;
    }

    public void setIn(Set<Double> set) {
        this.f72407in = set;
    }

    public void setNotIn(Set<Double> set) {
        this.notIn = set;
    }
}
