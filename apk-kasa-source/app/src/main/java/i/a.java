package i;

import android.graphics.PointF;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f77648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f77649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f77650c;

    public a() {
        this.f77648a = new PointF();
        this.f77649b = new PointF();
        this.f77650c = new PointF();
    }

    public PointF a() {
        return this.f77648a;
    }

    public PointF b() {
        return this.f77649b;
    }

    public PointF c() {
        return this.f77650c;
    }

    public void d(float f11, float f12) {
        this.f77648a.set(f11, f12);
    }

    public void e(float f11, float f12) {
        this.f77649b.set(f11, f12);
    }

    public void f(float f11, float f12) {
        this.f77650c.set(f11, f12);
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f77648a = pointF;
        this.f77649b = pointF2;
        this.f77650c = pointF3;
    }
}
