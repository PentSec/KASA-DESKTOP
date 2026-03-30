package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements y.h<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y.h<Bitmap> f3054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3055c;

    public t(y.h<Bitmap> hVar, boolean z11) {
        this.f3054b = hVar;
        this.f3055c = z11;
    }

    private com.bumptech.glide.load.engine.s<Drawable> d(Context context, com.bumptech.glide.load.engine.s<Bitmap> sVar) {
        return z.d(context.getResources(), sVar);
    }

    @Override // y.h
    @NonNull
    public com.bumptech.glide.load.engine.s<Drawable> a(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.s<Drawable> sVar, int i11, int i12) {
        a0.d dVarF = com.bumptech.glide.c.c(context).f();
        Drawable drawable = sVar.get();
        com.bumptech.glide.load.engine.s<Bitmap> sVarA = s.a(dVarF, drawable, i11, i12);
        if (sVarA != null) {
            com.bumptech.glide.load.engine.s<Bitmap> sVarA2 = this.f3054b.a(context, sVarA, i11, i12);
            if (!sVarA2.equals(sVarA)) {
                return d(context, sVarA2);
            }
            sVarA2.recycle();
            return sVar;
        }
        if (!this.f3055c) {
            return sVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        this.f3054b.b(messageDigest);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f3054b.equals(((t) obj).f3054b);
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return this.f3054b.hashCode();
    }

    public y.h<BitmapDrawable> c() {
        return this;
    }
}
