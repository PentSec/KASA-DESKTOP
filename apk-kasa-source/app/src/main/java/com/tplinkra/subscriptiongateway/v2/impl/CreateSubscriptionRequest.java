package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.Subscription;

/* JADX INFO: loaded from: classes7.dex */
public class CreateSubscriptionRequest extends SubscriptionGatewayRequest {
    private Long accountId;
    private Boolean bulk;
    private String couponCode;
    private Long firstRenewalDate;
    private Boolean populateDeviceInfo;
    private String redemptionCode;
    private Integer remainingBillingCycles;
    private Long startsOn;
    private Subscription subscription;
    private Integer totalBillingCycles;

    public Long getAccountId() {
        return this.accountId;
    }

    public Boolean getBulk() {
        return this.bulk;
    }

    public String getCouponCode() {
        return this.couponCode;
    }

    public Long getFirstRenewalDate() {
        return this.firstRenewalDate;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createSubscription";
    }

    public String getRedemptionCode() {
        return this.redemptionCode;
    }

    public Integer getRemainingBillingCycles() {
        return this.remainingBillingCycles;
    }

    public Long getStartsOn() {
        return this.startsOn;
    }

    public Subscription getSubscription() {
        return this.subscription;
    }

    public Integer getTotalBillingCycles() {
        return this.totalBillingCycles;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setBulk(Boolean bool) {
        this.bulk = bool;
    }

    public void setCouponCode(String str) {
        this.couponCode = str;
    }

    public void setFirstRenewalDate(Long l11) {
        this.firstRenewalDate = l11;
    }

    public void setRedemptionCode(String str) {
        this.redemptionCode = str;
    }

    public void setRemainingBillingCycles(Integer num) {
        this.remainingBillingCycles = num;
    }

    public void setStartsOn(Long l11) {
        this.startsOn = l11;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }

    public void setTotalBillingCycles(Integer num) {
        this.totalBillingCycles = num;
    }
}
