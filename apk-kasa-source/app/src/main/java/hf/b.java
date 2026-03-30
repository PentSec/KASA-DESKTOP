package hf;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PolygonUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static boolean a(PointF pointF, List<a> list) {
        double dC = list.get(0).c();
        double dC2 = list.get(0).c();
        double d11 = list.get(0).d();
        double d12 = list.get(0).d();
        for (int i11 = 1; i11 < list.size(); i11++) {
            a aVar = list.get(i11);
            dC = Math.min(aVar.c(), dC);
            dC2 = Math.max(aVar.c(), dC2);
            d11 = Math.min(aVar.d(), d11);
            d12 = Math.max(aVar.d(), d12);
        }
        float f11 = pointF.x;
        if (f11 >= dC && f11 <= dC2) {
            float f12 = pointF.y;
            if (f12 >= d11 && f12 <= d12) {
                boolean z11 = false;
                int size = list.size() - 1;
                for (int i12 = 0; i12 < list.size(); i12++) {
                    if ((list.get(i12).d() > pointF.y) != (list.get(size).d() > pointF.y) && pointF.x < (((list.get(size).c() - list.get(i12).c()) * (pointF.y - list.get(i12).d())) / (list.get(size).d() - list.get(i12).d())) + list.get(i12).c()) {
                        z11 = !z11;
                    }
                    size = i12;
                }
                return z11;
            }
        }
        return false;
    }
}
