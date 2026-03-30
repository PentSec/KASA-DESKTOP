package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class PreviewSubscriptionRequest extends CreateSubscriptionRequest {
    @Override // com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return "previewSubscription";
    }
}
