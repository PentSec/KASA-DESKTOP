package m;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SparseArrayCompat<WeakReference<Interpolator>> f82196b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Interpolator f82195a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static JsonReader.a f82197c = JsonReader.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    q() {
    }

    @Nullable
    private static WeakReference<Interpolator> a(int i11) {
        WeakReference<Interpolator> weakReference;
        synchronized (q.class) {
            weakReference = e().get(i11);
        }
        return weakReference;
    }

    static <T> o.a<T> b(JsonReader jsonReader, com.airbnb.lottie.e eVar, float f11, j0<T> j0Var, boolean z11) throws IOException {
        return z11 ? c(eVar, jsonReader, f11, j0Var) : d(jsonReader, f11, j0Var);
    }

    private static <T> o.a<T> c(com.airbnb.lottie.e eVar, JsonReader jsonReader, float f11, j0<T> j0Var) throws IOException {
        Interpolator interpolator;
        T t11;
        Interpolator interpolatorCreate;
        jsonReader.c();
        PointF pointFE = null;
        PointF pointFE2 = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        float fJ = 0.0f;
        while (true) {
            boolean z11 = false;
            while (jsonReader.g()) {
                switch (jsonReader.q(f82197c)) {
                    case 0:
                        fJ = (float) jsonReader.j();
                        break;
                    case 1:
                        tA2 = j0Var.a(jsonReader, f11);
                        break;
                    case 2:
                        tA = j0Var.a(jsonReader, f11);
                        break;
                    case 3:
                        pointFE = p.e(jsonReader, f11);
                        break;
                    case 4:
                        pointFE2 = p.e(jsonReader, f11);
                        break;
                    case 5:
                        if (jsonReader.k() == 1) {
                            z11 = true;
                        }
                        break;
                    case 6:
                        pointFE4 = p.e(jsonReader, f11);
                        break;
                    case 7:
                        pointFE3 = p.e(jsonReader, f11);
                        break;
                    default:
                        jsonReader.s();
                        break;
                }
            }
            jsonReader.e();
            if (z11) {
                interpolator = f82195a;
                t11 = tA2;
            } else {
                if (pointFE == null || pointFE2 == null) {
                    interpolator = f82195a;
                } else {
                    float f12 = -f11;
                    pointFE.x = n.i.b(pointFE.x, f12, f11);
                    pointFE.y = n.i.b(pointFE.y, -100.0f, 100.0f);
                    pointFE2.x = n.i.b(pointFE2.x, f12, f11);
                    float fB = n.i.b(pointFE2.y, -100.0f, 100.0f);
                    pointFE2.y = fB;
                    int i11 = n.j.i(pointFE.x, pointFE.y, pointFE2.x, fB);
                    WeakReference<Interpolator> weakReferenceA = a(i11);
                    Interpolator interpolator2 = weakReferenceA != null ? weakReferenceA.get() : null;
                    if (weakReferenceA == null || interpolator2 == null) {
                        pointFE.x /= f11;
                        pointFE.y /= f11;
                        float f13 = pointFE2.x / f11;
                        pointFE2.x = f13;
                        float f14 = pointFE2.y / f11;
                        pointFE2.y = f14;
                        try {
                            interpolatorCreate = PathInterpolatorCompat.create(pointFE.x, pointFE.y, f13, f14);
                        } catch (IllegalArgumentException e11) {
                            interpolatorCreate = e11.getMessage().equals("The Path cannot loop back on itself.") ? PathInterpolatorCompat.create(Math.min(pointFE.x, 1.0f), pointFE.y, Math.max(pointFE2.x, 0.0f), pointFE2.y) : new LinearInterpolator();
                        }
                        interpolator2 = interpolatorCreate;
                        try {
                            f(i11, new WeakReference(interpolator2));
                        } catch (ArrayIndexOutOfBoundsException unused) {
                        }
                    }
                    interpolator = interpolator2;
                }
                t11 = tA;
            }
            o.a<T> aVar = new o.a<>(eVar, tA2, t11, interpolator, fJ, null);
            aVar.f83726m = pointFE4;
            aVar.f83727n = pointFE3;
            return aVar;
        }
    }

    private static <T> o.a<T> d(JsonReader jsonReader, float f11, j0<T> j0Var) throws IOException {
        return new o.a<>(j0Var.a(jsonReader, f11));
    }

    private static SparseArrayCompat<WeakReference<Interpolator>> e() {
        if (f82196b == null) {
            f82196b = new SparseArrayCompat<>();
        }
        return f82196b;
    }

    private static void f(int i11, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f82196b.put(i11, weakReference);
        }
    }
}
