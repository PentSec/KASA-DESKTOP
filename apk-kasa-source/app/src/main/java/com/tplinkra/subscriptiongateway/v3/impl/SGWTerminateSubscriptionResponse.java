package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v3.model.SGWSubscription;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SGWTerminateSubscriptionResponse extends Response {
    private List<Long> failedInvoiceIds;
    private SGWSubscription subscription;

    public List<Long> getFailedInvoiceIds() {
        return this.failedInvoiceIds;
    }

    public SGWSubscription getSubscription() {
        return this.subscription;
    }

    public void setFailedInvoiceIds(List<Long> list) {
        this.failedInvoiceIds = list;
    }

    public void setSubscription(SGWSubscription sGWSubscription) {
        this.subscription = sGWSubscription;
    }
}
