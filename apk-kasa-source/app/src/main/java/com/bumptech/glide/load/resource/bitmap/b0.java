package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 implements y.f<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0.e f3013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0.d f3014b;

    public b0(h0.e eVar, a0.d dVar) {
        this.f3013a = eVar;
        this.f3014b = dVar;
    }

    @Override // y.f
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull Uri uri, int i11, int i12, @NonNull y.e eVar) {
        com.bumptech.glide.load.engine.s<Drawable> sVarB = this.f3013a.b(uri, i11, i12, eVar);
        if (sVarB == null) {
            return null;
        }
        return s.a(this.f3014b, sVarB.get(), i11, i12);
    }

    @Override // y.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri, @NonNull y.e eVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
