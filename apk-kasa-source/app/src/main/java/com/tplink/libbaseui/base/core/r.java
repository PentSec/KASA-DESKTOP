package com.tplink.libbaseui.base.core;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StaticHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class r extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<a> f64168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f64169b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f64170c = false;

    /* JADX INFO: compiled from: StaticHandler.java */
    public interface a {
        void handleMessage(Message message);
    }

    public r(a aVar) {
        this.f64168a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar;
        if (this.f64170c || (aVar = this.f64168a.get()) == null) {
            return;
        }
        aVar.handleMessage(message);
    }
}
