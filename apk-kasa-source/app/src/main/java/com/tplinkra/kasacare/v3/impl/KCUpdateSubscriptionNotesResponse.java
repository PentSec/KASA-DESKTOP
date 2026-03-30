package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCSubscription;

/* JADX INFO: loaded from: classes7.dex */
public class KCUpdateSubscriptionNotesResponse extends Response {
    private KCSubscription subscription;

    public KCSubscription getSubscription() {
        return this.subscription;
    }

    public void setSubscription(KCSubscription kCSubscription) {
        this.subscription = kCSubscription;
    }
}
