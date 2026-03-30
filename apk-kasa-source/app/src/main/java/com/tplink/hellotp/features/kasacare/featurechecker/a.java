package com.tplink.hellotp.features.kasacare.featurechecker;

import com.tplink.hellotp.data.kasacare.d;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: KasaCareFeatureChecker.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f17844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KasaCareFeatureCheckerV3 f17845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17846c;

    public a(c cVar, KasaCareFeatureCheckerV3 kasaCareFeatureCheckerV3, com.tplink.hellotp.features.kasacare.c cVar2) {
        this.f17844a = cVar;
        this.f17845b = kasaCareFeatureCheckerV3;
        this.f17846c = d(cVar2);
    }

    private boolean d(com.tplink.hellotp.features.kasacare.c cVar) {
        d.Companion companion = d.INSTANCE;
        return !"v2".equalsIgnoreCase(cVar.i());
    }

    public void a(String str, b bVar) {
        if (this.f17846c) {
            this.f17845b.b(str, bVar);
        } else {
            this.f17844a.c(str, bVar);
        }
    }

    public boolean b(String str) {
        return this.f17846c ? this.f17845b.c(str) : this.f17844a.d(str);
    }

    public boolean c(DeviceContext deviceContext, String str) {
        return this.f17846c ? this.f17845b.f(deviceContext, str) : this.f17844a.e(deviceContext, str);
    }
}
