package com.tplinkra.kasacare.kasasmart.imp;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCSubscription;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveKasaCareHomeResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KCSubscription f73102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f73103b;

    public boolean a() {
        return this.f73103b;
    }

    public KCSubscription getSubscription() {
        return this.f73102a;
    }

    public void setHasActiveV2Subscription(boolean z11) {
        this.f73103b = z11;
    }

    public void setSubscription(KCSubscription kCSubscription) {
        this.f73102a = kCSubscription;
    }
}
