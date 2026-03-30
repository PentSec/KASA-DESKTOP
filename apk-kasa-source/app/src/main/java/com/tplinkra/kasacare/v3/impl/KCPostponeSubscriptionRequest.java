package com.tplinkra.kasacare.v3.impl;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class KCPostponeSubscriptionRequest extends KCRequest {
    private Long accountId;
    private Date nextBillDate;
    private String subscriptionId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "postponeSubscription";
    }

    public Date getNextBillDate() {
        return this.nextBillDate;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setNextBillDate(Date date) {
        this.nextBillDate = date;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }
}
