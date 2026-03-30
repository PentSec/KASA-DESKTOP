package u6;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: AnimatorProxy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f90644x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final WeakHashMap<View, a> f90645y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f90646a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f90648c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f90650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f90651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f90652g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f90653i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f90654k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f90657q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f90658r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Camera f90647b = new Camera();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f90649d = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f90655o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f90656p = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final RectF f90659s = new RectF();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f90660v = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Matrix f90661w = new Matrix();

    static {
        f90644x = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f90645y = new WeakHashMap<>();
    }

    private a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f90646a = new WeakReference<>(view);
    }

    private void M(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z11 = this.f90648c;
        float f11 = z11 ? this.f90650e : width / 2.0f;
        float f12 = z11 ? this.f90651f : height / 2.0f;
        float f13 = this.f90652g;
        float f14 = this.f90653i;
        float f15 = this.f90654k;
        if (f13 != 0.0f || f14 != 0.0f || f15 != 0.0f) {
            Camera camera = this.f90647b;
            camera.save();
            camera.rotateX(f13);
            camera.rotateY(f14);
            camera.rotateZ(-f15);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f11, -f12);
            matrix.postTranslate(f11, f12);
        }
        float f16 = this.f90655o;
        float f17 = this.f90656p;
        if (f16 != 1.0f || f17 != 1.0f) {
            matrix.postScale(f16, f17);
            matrix.postTranslate((-(f11 / width)) * ((f16 * width) - width), (-(f12 / height)) * ((f17 * height) - height));
        }
        matrix.postTranslate(this.f90657q, this.f90658r);
    }

    public static a N(View view) {
        WeakHashMap<View, a> weakHashMap = f90645y;
        a aVar = weakHashMap.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        a aVar2 = new a(view);
        weakHashMap.put(view, aVar2);
        return aVar2;
    }

    private void d(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f90661w;
        matrix.reset();
        M(matrix, view);
        this.f90661w.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f11 = rectF.right;
        float f12 = rectF.left;
        if (f11 < f12) {
            rectF.right = f12;
            rectF.left = f11;
        }
        float f13 = rectF.bottom;
        float f14 = rectF.top;
        if (f13 < f14) {
            rectF.top = f13;
            rectF.bottom = f14;
        }
    }

    private void x() {
        View view = this.f90646a.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.f90660v;
        d(rectF, view);
        rectF.union(this.f90659s);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void y() {
        View view = this.f90646a.get();
        if (view != null) {
            d(this.f90659s, view);
        }
    }

    public void A(float f11) {
        if (this.f90648c && this.f90650e == f11) {
            return;
        }
        y();
        this.f90648c = true;
        this.f90650e = f11;
        x();
    }

    public void B(float f11) {
        if (this.f90648c && this.f90651f == f11) {
            return;
        }
        y();
        this.f90648c = true;
        this.f90651f = f11;
        x();
    }

    public void C(float f11) {
        if (this.f90654k != f11) {
            y();
            this.f90654k = f11;
            x();
        }
    }

    public void D(float f11) {
        if (this.f90652g != f11) {
            y();
            this.f90652g = f11;
            x();
        }
    }

    public void E(float f11) {
        if (this.f90653i != f11) {
            y();
            this.f90653i = f11;
            x();
        }
    }

    public void F(float f11) {
        if (this.f90655o != f11) {
            y();
            this.f90655o = f11;
            x();
        }
    }

    public void G(float f11) {
        if (this.f90656p != f11) {
            y();
            this.f90656p = f11;
            x();
        }
    }

    public void H(float f11) {
        if (this.f90657q != f11) {
            y();
            this.f90657q = f11;
            x();
        }
    }

    public void J(float f11) {
        if (this.f90658r != f11) {
            y();
            this.f90658r = f11;
            x();
        }
    }

    public void K(float f11) {
        if (this.f90646a.get() != null) {
            H(f11 - r0.getLeft());
        }
    }

    public void L(float f11) {
        if (this.f90646a.get() != null) {
            J(f11 - r0.getTop());
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f11, Transformation transformation) {
        View view = this.f90646a.get();
        if (view != null) {
            transformation.setAlpha(this.f90649d);
            M(transformation.getMatrix(), view);
        }
    }

    public float e() {
        return this.f90649d;
    }

    public float f() {
        return this.f90650e;
    }

    public float g() {
        return this.f90651f;
    }

    public float h() {
        return this.f90654k;
    }

    public float j() {
        return this.f90652g;
    }

    public float k() {
        return this.f90653i;
    }

    public float m() {
        return this.f90655o;
    }

    public float n() {
        return this.f90656p;
    }

    public int o() {
        View view = this.f90646a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    public int r() {
        View view = this.f90646a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    public float s() {
        return this.f90657q;
    }

    public float u() {
        return this.f90658r;
    }

    public float v() {
        if (this.f90646a.get() == null) {
            return 0.0f;
        }
        return r0.getLeft() + this.f90657q;
    }

    public float w() {
        if (this.f90646a.get() == null) {
            return 0.0f;
        }
        return r0.getTop() + this.f90658r;
    }

    public void z(float f11) {
        if (this.f90649d != f11) {
            this.f90649d = f11;
            View view = this.f90646a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }
}
