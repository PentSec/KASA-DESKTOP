package com.google.android.gms.internal.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzv {
    public static Bitmap zzb(Bitmap bitmap, zzu zzuVar) {
        int i11;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (zzuVar.rotation != 0) {
            Matrix matrix = new Matrix();
            int i12 = zzuVar.rotation;
            if (i12 == 0) {
                i11 = 0;
            } else if (i12 == 1) {
                i11 = 90;
            } else if (i12 == 2) {
                i11 = 180;
            } else {
                if (i12 != 3) {
                    throw new IllegalArgumentException("Unsupported rotation degree.");
                }
                i11 = SubsamplingScaleImageView.ORIENTATION_270;
            }
            matrix.postRotate(i11);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        }
        int i13 = zzuVar.rotation;
        if (i13 == 1 || i13 == 3) {
            zzuVar.width = height;
            zzuVar.height = width;
        }
        return bitmap;
    }
}
