package com.google.android.gms.vision.text;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.vision.zzab;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzc {
    static Rect zza(Text text) {
        int iMin = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : text.getCornerPoints()) {
            iMin = Math.min(iMin, point.x);
            iMax2 = Math.max(iMax2, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax = Math.max(iMax, point.y);
        }
        return new Rect(iMin, iMin2, iMax2, iMax);
    }

    static Point[] zza(zzab zzabVar) {
        double dSin = Math.sin(Math.toRadians(zzabVar.zzeo));
        double dCos = Math.cos(Math.toRadians(zzabVar.zzeo));
        double d11 = zzabVar.left;
        int i11 = zzabVar.width;
        Point[] pointArr = {new Point(zzabVar.left, zzabVar.top), new Point((int) (d11 + (((double) i11) * dCos)), (int) (((double) zzabVar.top) + (((double) i11) * dSin))), new Point((int) (d - (((double) i) * dSin)), (int) (((double) point.y) + (((double) i) * dCos))), new Point(i + (i - point.x), point.y + (point.y - point.y))};
        Point point = pointArr[1];
        double d12 = point.x;
        int i12 = zzabVar.height;
        Point point2 = pointArr[0];
        int i13 = point2.x;
        Point point3 = pointArr[2];
        int i14 = point3.x;
        Point point4 = pointArr[1];
        return pointArr;
    }
}
