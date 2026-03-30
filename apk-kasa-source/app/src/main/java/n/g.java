package n;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends c implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private com.airbnb.lottie.e f83039o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f83032c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83033d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f83034e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f83035f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f83036g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f83037i = -2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f83038k = 2.1474836E9f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @VisibleForTesting
    protected boolean f83040p = false;

    private void K() {
        if (this.f83039o == null) {
            return;
        }
        float f11 = this.f83035f;
        if (f11 < this.f83037i || f11 > this.f83038k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f83037i), Float.valueOf(this.f83038k), Float.valueOf(this.f83035f)));
        }
    }

    private float o() {
        com.airbnb.lottie.e eVar = this.f83039o;
        if (eVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / eVar.h()) / Math.abs(this.f83032c);
    }

    private boolean v() {
        return u() < 0.0f;
    }

    @MainThread
    protected void A(boolean z11) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z11) {
            this.f83040p = false;
        }
    }

    @MainThread
    public void B() {
        this.f83040p = true;
        y();
        this.f83034e = 0L;
        if (v() && n() == s()) {
            this.f83035f = r();
        } else {
            if (v() || n() != r()) {
                return;
            }
            this.f83035f = s();
        }
    }

    public void C() {
        J(-u());
    }

    public void D(com.airbnb.lottie.e eVar) {
        boolean z11 = this.f83039o == null;
        this.f83039o = eVar;
        if (z11) {
            G((int) Math.max(this.f83037i, eVar.o()), (int) Math.min(this.f83038k, eVar.f()));
        } else {
            G((int) eVar.o(), (int) eVar.f());
        }
        float f11 = this.f83035f;
        this.f83035f = 0.0f;
        E((int) f11);
        h();
    }

    public void E(float f11) {
        if (this.f83035f == f11) {
            return;
        }
        this.f83035f = i.b(f11, s(), r());
        this.f83034e = 0L;
        h();
    }

    public void F(float f11) {
        G(this.f83037i, f11);
    }

    public void G(float f11, float f12) {
        if (f11 > f12) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f11), Float.valueOf(f12)));
        }
        com.airbnb.lottie.e eVar = this.f83039o;
        float fO = eVar == null ? -3.4028235E38f : eVar.o();
        com.airbnb.lottie.e eVar2 = this.f83039o;
        float f13 = eVar2 == null ? Float.MAX_VALUE : eVar2.f();
        this.f83037i = i.b(f11, fO, f13);
        this.f83038k = i.b(f12, fO, f13);
        E((int) i.b(this.f83035f, f11, f12));
    }

    public void H(int i11) {
        G(i11, (int) this.f83038k);
    }

    public void J(float f11) {
        this.f83032c = f11;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        d();
        z();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j11) {
        y();
        if (this.f83039o == null || !isRunning()) {
            return;
        }
        com.airbnb.lottie.d.a("LottieValueAnimator#doFrame");
        float fO = (this.f83034e != 0 ? j11 - r1 : 0L) / o();
        float f11 = this.f83035f;
        if (v()) {
            fO = -fO;
        }
        float f12 = f11 + fO;
        this.f83035f = f12;
        boolean z11 = !i.d(f12, s(), r());
        this.f83035f = i.b(this.f83035f, s(), r());
        this.f83034e = j11;
        h();
        if (z11) {
            if (getRepeatCount() == -1 || this.f83036g < getRepeatCount()) {
                f();
                this.f83036g++;
                if (getRepeatMode() == 2) {
                    this.f83033d = !this.f83033d;
                    C();
                } else {
                    this.f83035f = v() ? r() : s();
                }
                this.f83034e = j11;
            } else {
                this.f83035f = this.f83032c < 0.0f ? s() : r();
                z();
                e(v());
            }
        }
        K();
        com.airbnb.lottie.d.b("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float fS;
        float fR;
        float fS2;
        if (this.f83039o == null) {
            return 0.0f;
        }
        if (v()) {
            fS = r() - this.f83035f;
            fR = r();
            fS2 = s();
        } else {
            fS = this.f83035f - s();
            fR = r();
            fS2 = s();
        }
        return fS / (fR - fS2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.airbnb.lottie.e eVar = this.f83039o;
        if (eVar == null) {
            return 0L;
        }
        return (long) eVar.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f83040p;
    }

    public void j() {
        this.f83039o = null;
        this.f83037i = -2.1474836E9f;
        this.f83038k = 2.1474836E9f;
    }

    @MainThread
    public void k() {
        z();
        e(v());
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float m() {
        com.airbnb.lottie.e eVar = this.f83039o;
        if (eVar == null) {
            return 0.0f;
        }
        return (this.f83035f - eVar.o()) / (this.f83039o.f() - this.f83039o.o());
    }

    public float n() {
        return this.f83035f;
    }

    public float r() {
        com.airbnb.lottie.e eVar = this.f83039o;
        if (eVar == null) {
            return 0.0f;
        }
        float f11 = this.f83038k;
        return f11 == 2.1474836E9f ? eVar.f() : f11;
    }

    public float s() {
        com.airbnb.lottie.e eVar = this.f83039o;
        if (eVar == null) {
            return 0.0f;
        }
        float f11 = this.f83037i;
        return f11 == -2.1474836E9f ? eVar.o() : f11;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i11) {
        super.setRepeatMode(i11);
        if (i11 == 2 || !this.f83033d) {
            return;
        }
        this.f83033d = false;
        C();
    }

    public float u() {
        return this.f83032c;
    }

    @MainThread
    public void w() {
        z();
    }

    @MainThread
    public void x() {
        this.f83040p = true;
        g(v());
        E((int) (v() ? r() : s()));
        this.f83034e = 0L;
        this.f83036g = 0;
        y();
    }

    protected void y() {
        if (isRunning()) {
            A(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    protected void z() {
        A(true);
    }
}
