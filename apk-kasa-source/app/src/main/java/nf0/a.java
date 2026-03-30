package nf0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.e;
import r0.j;
import y.h;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements h<Bitmap> {
    @Override // y.h
    @NonNull
    public final s<Bitmap> a(@NonNull Context context, @NonNull s<Bitmap> sVar, int i11, int i12) {
        if (!j.u(i11, i12)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i11 + " or height: " + i12 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        a0.d dVarF = com.bumptech.glide.c.c(context).f();
        Bitmap bitmap = sVar.get();
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getWidth();
        }
        int i13 = i11;
        if (i12 == Integer.MIN_VALUE) {
            i12 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(context.getApplicationContext(), dVarF, bitmap, i13, i12);
        return bitmap.equals(bitmapC) ? sVar : e.d(bitmapC, dVarF);
    }

    protected abstract Bitmap c(@NonNull Context context, @NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12);
}
