package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements y.f<Bitmap, Bitmap> {
    @Override // y.f
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull Bitmap bitmap, int i11, int i12, @NonNull y.e eVar) {
        return new a(bitmap);
    }

    @Override // y.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Bitmap bitmap, @NonNull y.e eVar) {
        return true;
    }

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements com.bumptech.glide.load.engine.s<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f3033a;

        a(@NonNull Bitmap bitmap) {
            this.f3033a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.s
        public int a() {
            return r0.j.h(this.f3033a);
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f3033a;
        }

        @Override // com.bumptech.glide.load.engine.s
        public void recycle() {
        }
    }
}
