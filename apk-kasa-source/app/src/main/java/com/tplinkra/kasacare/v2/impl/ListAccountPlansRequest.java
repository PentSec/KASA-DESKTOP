package com.tplinkra.kasacare.v2.impl;

import com.tplinkra.iot.common.ListingRequest;

/* JADX INFO: loaded from: classes7.dex */
public class ListAccountPlansRequest extends ListingRequest {
    private Boolean applyDiscounts;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73105id;

    public Boolean getApplyDiscounts() {
        return this.applyDiscounts;
    }

    public Long getId() {
        return this.f73105id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listAccountPlans";
    }

    public void setApplyDiscounts(Boolean bool) {
        this.applyDiscounts = bool;
    }

    public void setId(Long l11) {
        this.f73105id = l11;
    }
}
