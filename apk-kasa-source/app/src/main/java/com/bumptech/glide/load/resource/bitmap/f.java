package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements y.h<Bitmap> {
    @Override // y.h
    @NonNull
    public final com.bumptech.glide.load.engine.s<Bitmap> a(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.s<Bitmap> sVar, int i11, int i12) {
        if (!r0.j.u(i11, i12)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i11 + " or height: " + i12 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        a0.d dVarF = com.bumptech.glide.c.c(context).f();
        Bitmap bitmap = sVar.get();
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getWidth();
        }
        if (i12 == Integer.MIN_VALUE) {
            i12 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarF, bitmap, i11, i12);
        return bitmap.equals(bitmapC) ? sVar : e.d(bitmapC, dVarF);
    }

    protected abstract Bitmap c(@NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12);
}
