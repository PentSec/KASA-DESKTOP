package com.tplink.hellotp.model;

import android.app.Application;
import com.tplink.hellotp.service.HelloIOTCloudService;
import com.tplink.hellotp.util.r;
import rh.b;
import td0.c;

/* JADX INFO: loaded from: classes3.dex */
public class ScreenStartUpManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f21728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f21729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private rh.a f21730c;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ScreenStartUpManager f21731a = new ScreenStartUpManager();
    }

    private void a() {
        r.e("ScreenStartUpManager", "checkAppForceUpdateAndDoHelloIOTCloud...");
        HelloIOTCloudService.b(this.f21728a, false);
    }

    public static ScreenStartUpManager c() {
        return a.f21731a;
    }

    public void b(Application application) {
        this.f21728a = application;
        zd0.a aVarS = zd0.a.s(application);
        this.f21729b = aVarS;
        this.f21730c = new rh.a(c.o(aVarS), null, e9.c.d(application), b.f(application));
        a();
    }
}
