package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f3018c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(y.b.f92954a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3019b;

    public c0(int i11) {
        r0.i.a(i11 > 0, "roundingRadius must be greater than 0.");
        this.f3019b = i11;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f3018c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f3019b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(@NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        return e0.o(dVar, bitmap, this.f3019b);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        return (obj instanceof c0) && this.f3019b == ((c0) obj).f3019b;
    }

    @Override // y.b
    public int hashCode() {
        return r0.j.o(-569625254, r0.j.n(this.f3019b));
    }
}
