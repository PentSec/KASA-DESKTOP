package com.tplink.libtpappcommonmedia.cloud;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MediaCloudRepositoryProviders.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static <T extends a> T a(@NonNull c cVar, @NonNull Class<T> cls) {
        return (T) b(cVar).a(cls);
    }

    public static d b(@NonNull c accountContext) {
        return new d(accountContext, h.a(accountContext));
    }
}
