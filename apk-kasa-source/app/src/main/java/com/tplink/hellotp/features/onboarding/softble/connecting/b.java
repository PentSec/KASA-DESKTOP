package com.tplink.hellotp.features.onboarding.softble.connecting;

import android.text.TextUtils;

/* JADX INFO: compiled from: ConnectingToBLEDeviceStateModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19709e;

    public boolean a() {
        return this.f19705a;
    }

    boolean b() {
        return !this.f19706b;
    }

    void c() {
        this.f19708d = true;
    }

    public void d(com.tplink.hellotp.features.onboarding.b bVar) {
        boolean z11 = false;
        this.f19705a = bVar.getData() != null;
        this.f19706b = !TextUtils.isEmpty(bVar.g0());
        boolean z12 = bVar.j0() != null;
        this.f19709e = z12;
        if (this.f19706b && this.f19705a && z12) {
            z11 = true;
        }
        this.f19707c = z11;
    }
}
