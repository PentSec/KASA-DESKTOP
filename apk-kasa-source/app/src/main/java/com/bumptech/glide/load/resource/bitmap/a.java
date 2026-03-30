package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a<DataType> implements y.f<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y.f<DataType, Bitmap> f3008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f3009b;

    public a(@NonNull Resources resources, @NonNull y.f<DataType, Bitmap> fVar) {
        this.f3009b = (Resources) r0.i.d(resources);
        this.f3008a = (y.f) r0.i.d(fVar);
    }

    @Override // y.f
    public boolean a(@NonNull DataType datatype, @NonNull y.e eVar) throws IOException {
        return this.f3008a.a(datatype, eVar);
    }

    @Override // y.f
    public com.bumptech.glide.load.engine.s<BitmapDrawable> b(@NonNull DataType datatype, int i11, int i12, @NonNull y.e eVar) throws IOException {
        return z.d(this.f3009b, this.f3008a.b(datatype, i11, i12, eVar));
    }
}
