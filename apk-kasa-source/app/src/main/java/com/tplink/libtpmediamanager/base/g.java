package com.tplink.libtpmediamanager.base;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;

/* JADX INFO: compiled from: MediaRepositoryStores.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static e a(@NonNull TPMediaDeviceContext context) {
        return context instanceof f ? ((f) context).a() : a.d(context).a();
    }
}
