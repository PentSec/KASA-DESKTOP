package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: CircleCrop.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3038b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(y.b.f92954a);

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f3038b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(@NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        return e0.d(dVar, bitmap, i11, i12);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        return obj instanceof l;
    }

    @Override // y.b
    public int hashCode() {
        return 1101716364;
    }
}
