package n;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import f.k;
import java.util.List;

/* JADX INFO: compiled from: MiscUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static PointF f83043a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f11, float f12, float f13) {
        return Math.max(f12, Math.min(f13, f11));
    }

    public static int c(int i11, int i12, int i13) {
        return Math.max(i12, Math.min(i13, i11));
    }

    public static boolean d(float f11, float f12, float f13) {
        return f11 >= f12 && f11 <= f13;
    }

    private static int e(int i11, int i12) {
        int i13 = i11 / i12;
        return (((i11 ^ i12) >= 0) || i11 % i12 == 0) ? i13 : i13 - 1;
    }

    static int f(float f11, float f12) {
        return g((int) f11, (int) f12);
    }

    private static int g(int i11, int i12) {
        return i11 - (i12 * e(i11, i12));
    }

    public static void h(k.g gVar, Path path) {
        path.reset();
        PointF pointFB = gVar.b();
        path.moveTo(pointFB.x, pointFB.y);
        f83043a.set(pointFB.x, pointFB.y);
        for (int i11 = 0; i11 < gVar.a().size(); i11++) {
            i.a aVar = gVar.a().get(i11);
            PointF pointFA = aVar.a();
            PointF pointFB2 = aVar.b();
            PointF pointFC = aVar.c();
            if (pointFA.equals(f83043a) && pointFB2.equals(pointFC)) {
                path.lineTo(pointFC.x, pointFC.y);
            } else {
                path.cubicTo(pointFA.x, pointFA.y, pointFB2.x, pointFB2.y, pointFC.x, pointFC.y);
            }
            f83043a.set(pointFC.x, pointFC.y);
        }
        if (gVar.d()) {
            path.close();
        }
    }

    public static double i(double d11, double d12, @FloatRange(from = 0.0d, to = 1.0d) double d13) {
        return d11 + (d13 * (d12 - d11));
    }

    public static float j(float f11, float f12, @FloatRange(from = 0.0d, to = 1.0d) float f13) {
        return f11 + (f13 * (f12 - f11));
    }

    public static int k(int i11, int i12, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        return (int) (i11 + (f11 * (i12 - i11)));
    }

    public static void l(i.d dVar, int i11, List<i.d> list, i.d dVar2, k kVar) {
        if (dVar.c(kVar.getName(), i11)) {
            list.add(dVar2.a(kVar.getName()).j(kVar));
        }
    }
}
