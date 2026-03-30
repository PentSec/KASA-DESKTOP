package com.tplink.libbaseui.base.core;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppMemoryLogger.java */
/* JADX INFO: loaded from: classes6.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j f64148c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ComponentCallbacks f64149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f64150b;

    private j(Application application) {
        this.f64150b = application;
    }

    public static j b(Application application) {
        if (f64148c == null) {
            f64148c = new j(application);
        }
        return f64148c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Activity activityC = l.c();
        if (activityC != null) {
            qb0.a.d("memory_tag", "currentActivity:" + activityC.getClass().getCanonicalName());
        }
        qb0.a.d("memory_tag", "memory: " + ((ActivityManager) this.f64150b.getSystemService("activity")).getMemoryClass());
        qb0.a.d("memory_tag", "maxMemory: " + ((float) ((((double) Runtime.getRuntime().maxMemory()) * 1.0d) / 1048576.0d)) + ", totalMemory:" + ((float) ((((double) Runtime.getRuntime().totalMemory()) * 1.0d) / 1048576.0d)) + ", freeMemory:" + ((float) ((((double) Runtime.getRuntime().freeMemory()) * 1.0d) / 1048576.0d)));
    }

    public void d() {
        if (m.l()) {
            a aVar = new a();
            this.f64149a = aVar;
            this.f64150b.registerComponentCallbacks(aVar);
        }
    }

    public void e() {
        ComponentCallbacks componentCallbacks;
        if (!m.l() || (componentCallbacks = this.f64149a) == null) {
            return;
        }
        this.f64150b.unregisterComponentCallbacks(componentCallbacks);
    }

    /* JADX INFO: compiled from: AppMemoryLogger.java */
    class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            qb0.a.d("memory_tag", "onLowMemory");
            j.this.c();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i11) {
            qb0.a.d("memory_tag", "onTrimMemory:" + i11);
            j.this.c();
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
        }
    }
}
