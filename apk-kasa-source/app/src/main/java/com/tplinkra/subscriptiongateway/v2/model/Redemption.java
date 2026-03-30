package com.tplinkra.subscriptiongateway.v2.model;

import com.tplinkra.common.money.Currency;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class Redemption {
    private String couponCode;
    private Date createdOn;
    private Currency currency;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73618id;
    private Boolean isSingleUse;
    private RedemptionState state;
    private Long totalDiscountInCents;
    private Date updatedOn;

    public String getCouponCode() {
        return this.couponCode;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public String getId() {
        return this.f73618id;
    }

    public Boolean getSingleUse() {
        return this.isSingleUse;
    }

    public RedemptionState getState() {
        return this.state;
    }

    public Long getTotalDiscountInCents() {
        return this.totalDiscountInCents;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setCouponCode(String str) {
        this.couponCode = str;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setId(String str) {
        this.f73618id = str;
    }

    public void setSingleUse(Boolean bool) {
        this.isSingleUse = bool;
    }

    public void setState(RedemptionState redemptionState) {
        this.state = redemptionState;
    }

    public void setTotalDiscountInCents(Long l11) {
        this.totalDiscountInCents = l11;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
