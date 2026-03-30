package com.tplink.libtpmediamanager.base;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpmediamanager.base.c;
import com.tplink.libtpstreamclientmanager.TPStreamConnectionManager;

/* JADX INFO: compiled from: MediaRepositoryProviders.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static <T extends b> T a(@NonNull TPMediaDeviceContext tPMediaDeviceContext, @NonNull Class<T> cls) {
        return (T) d(tPMediaDeviceContext).a(tPMediaDeviceContext, cls);
    }

    public static <T extends b> T b(@NonNull String str, @NonNull Class<T> cls) {
        return (T) a(TPStreamConnectionManager.b(str), cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(TPMediaDeviceContext deviceContext) {
        if (deviceContext instanceof f) {
            ((f) deviceContext).a().a();
        }
        a.c(deviceContext);
    }

    public static c d(@NonNull TPMediaDeviceContext deviceContext) {
        return new c(new c.b(), g.a(deviceContext));
    }
}
