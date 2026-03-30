package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.kasacare.v3.model.KCSubscription;

/* JADX INFO: loaded from: classes7.dex */
public class KCPreviewSubscriptionRequest extends KCRequest {
    private KCSubscription subscription;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "previewSubscription";
    }

    public KCSubscription getSubscription() {
        return this.subscription;
    }

    public void setSubscription(KCSubscription kCSubscription) {
        this.subscription = kCSubscription;
    }
}
