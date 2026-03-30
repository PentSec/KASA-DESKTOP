package com.bumptech.glide.request;

import android.graphics.Bitmap;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends a<g> {
    @NonNull
    @CheckResult
    public static g w0(@NonNull y.h<Bitmap> hVar) {
        return new g().s0(hVar);
    }

    @NonNull
    @CheckResult
    public static g x0(@NonNull Class<?> cls) {
        return new g().h(cls);
    }

    @NonNull
    @CheckResult
    public static g y0(@NonNull com.bumptech.glide.load.engine.h hVar) {
        return new g().j(hVar);
    }

    @NonNull
    @CheckResult
    public static g z0(@NonNull y.b bVar) {
        return new g().n0(bVar);
    }
}
