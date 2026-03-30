package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements y.g<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f3011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y.g<Bitmap> f3012b;

    public b(a0.d dVar, y.g<Bitmap> gVar) {
        this.f3011a = dVar;
        this.f3012b = gVar;
    }

    @Override // y.g
    @NonNull
    public EncodeStrategy a(@NonNull y.e eVar) {
        return this.f3012b.a(eVar);
    }

    @Override // y.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull com.bumptech.glide.load.engine.s<BitmapDrawable> sVar, @NonNull File file, @NonNull y.e eVar) {
        return this.f3012b.b((Bitmap) new e(sVar.get().getBitmap(), this.f3011a), file, eVar);
    }
}
