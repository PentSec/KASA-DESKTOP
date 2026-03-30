package o;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final com.airbnb.lottie.e f83714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f83715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public T f83716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Interpolator f83717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f83718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Float f83719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f83720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f83721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f83722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f83723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f83724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f83725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f83726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PointF f83727n;

    public a(com.airbnb.lottie.e eVar, @Nullable T t11, @Nullable T t12, @Nullable Interpolator interpolator, float f11, @Nullable Float f12) {
        this.f83720g = -3987645.8f;
        this.f83721h = -3987645.8f;
        this.f83722i = 784923401;
        this.f83723j = 784923401;
        this.f83724k = Float.MIN_VALUE;
        this.f83725l = Float.MIN_VALUE;
        this.f83726m = null;
        this.f83727n = null;
        this.f83714a = eVar;
        this.f83715b = t11;
        this.f83716c = t12;
        this.f83717d = interpolator;
        this.f83718e = f11;
        this.f83719f = f12;
    }

    public boolean a(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        return f11 >= e() && f11 < b();
    }

    public float b() {
        if (this.f83714a == null) {
            return 1.0f;
        }
        if (this.f83725l == Float.MIN_VALUE) {
            if (this.f83719f == null) {
                this.f83725l = 1.0f;
            } else {
                this.f83725l = e() + ((this.f83719f.floatValue() - this.f83718e) / this.f83714a.e());
            }
        }
        return this.f83725l;
    }

    public float c() {
        if (this.f83721h == -3987645.8f) {
            this.f83721h = ((Float) this.f83716c).floatValue();
        }
        return this.f83721h;
    }

    public int d() {
        if (this.f83723j == 784923401) {
            this.f83723j = ((Integer) this.f83716c).intValue();
        }
        return this.f83723j;
    }

    public float e() {
        com.airbnb.lottie.e eVar = this.f83714a;
        if (eVar == null) {
            return 0.0f;
        }
        if (this.f83724k == Float.MIN_VALUE) {
            this.f83724k = (this.f83718e - eVar.o()) / this.f83714a.e();
        }
        return this.f83724k;
    }

    public float f() {
        if (this.f83720g == -3987645.8f) {
            this.f83720g = ((Float) this.f83715b).floatValue();
        }
        return this.f83720g;
    }

    public int g() {
        if (this.f83722i == 784923401) {
            this.f83722i = ((Integer) this.f83715b).intValue();
        }
        return this.f83722i;
    }

    public boolean h() {
        return this.f83717d == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f83715b + ", endValue=" + this.f83716c + ", startFrame=" + this.f83718e + ", endFrame=" + this.f83719f + ", interpolator=" + this.f83717d + '}';
    }

    public a(T t11) {
        this.f83720g = -3987645.8f;
        this.f83721h = -3987645.8f;
        this.f83722i = 784923401;
        this.f83723j = 784923401;
        this.f83724k = Float.MIN_VALUE;
        this.f83725l = Float.MIN_VALUE;
        this.f83726m = null;
        this.f83727n = null;
        this.f83714a = null;
        this.f83715b = t11;
        this.f83716c = t11;
        this.f83717d = null;
        this.f83718e = Float.MIN_VALUE;
        this.f83719f = Float.valueOf(Float.MAX_VALUE);
    }
}
