package com.sothree.slidinguppanel;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.widget.ScrollerCompat;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Interpolator f10489w = new InterpolatorC0192a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10491b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f10493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f10494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f10495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f10496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f10497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f10498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f10499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f10501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f10503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ScrollerCompat f10506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f10507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f10508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f10509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ViewGroup f10510u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10492c = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f10511v = new b();

    /* JADX INFO: renamed from: com.sothree.slidinguppanel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    static class InterpolatorC0192a implements Interpolator {
        InterpolatorC0192a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.F(0);
        }
    }

    private a(Context context, ViewGroup viewGroup, Interpolator interpolator, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f10510u = viewGroup;
        this.f10507r = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f10504o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f10491b = viewConfiguration.getScaledTouchSlop();
        this.f10502m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f10503n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10506q = ScrollerCompat.create(context, interpolator == null ? f10489w : interpolator);
    }

    private void B() {
        this.f10501l.computeCurrentVelocity(1000, this.f10502m);
        o(f(VelocityTrackerCompat.getXVelocity(this.f10501l, this.f10492c), this.f10503n, this.f10502m), f(VelocityTrackerCompat.getYVelocity(this.f10501l, this.f10492c), this.f10503n, this.f10502m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.sothree.slidinguppanel.a$c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void C(float f11, float f12, int i11) {
        boolean zD = d(f11, f12, i11, 1);
        ?? r02 = zD;
        if (d(f12, f11, i11, 4)) {
            r02 = (zD ? 1 : 0) | 4;
        }
        ?? r03 = r02;
        if (d(f11, f12, i11, 2)) {
            r03 = (r02 == true ? 1 : 0) | 2;
        }
        ?? r04 = r03;
        if (d(f12, f11, i11, 8)) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f10498i;
            iArr[i11] = iArr[i11] | r04;
            this.f10507r.f(r04, i11);
        }
    }

    private void D(float f11, float f12, int i11) {
        r(i11);
        float[] fArr = this.f10493d;
        this.f10495f[i11] = f11;
        fArr[i11] = f11;
        float[] fArr2 = this.f10494e;
        this.f10496g[i11] = f12;
        fArr2[i11] = f12;
        this.f10497h[i11] = u((int) f11, (int) f12);
        this.f10500k |= 1 << i11;
    }

    private void E(MotionEvent motionEvent) {
        float[] fArr;
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i11);
            float x11 = MotionEventCompat.getX(motionEvent, i11);
            float y11 = MotionEventCompat.getY(motionEvent, i11);
            float[] fArr2 = this.f10495f;
            if (fArr2 != null && (fArr = this.f10496g) != null && fArr2.length > pointerId && fArr.length > pointerId) {
                fArr2[pointerId] = x11;
                fArr[pointerId] = y11;
            }
        }
    }

    private boolean d(float f11, float f12, int i11, int i12) {
        float fAbs = Math.abs(f11);
        float fAbs2 = Math.abs(f12);
        if ((this.f10497h[i11] & i12) != i12 || (this.f10505p & i12) == 0 || (this.f10499j[i11] & i12) == i12 || (this.f10498i[i11] & i12) == i12) {
            return false;
        }
        int i13 = this.f10491b;
        if (fAbs <= i13 && fAbs2 <= i13) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f10507r.g(i12)) {
            return (this.f10498i[i11] & i12) == 0 && fAbs > ((float) this.f10491b);
        }
        int[] iArr = this.f10499j;
        iArr[i11] = iArr[i11] | i12;
        return false;
    }

    private boolean e(View view, float f11, float f12) {
        if (view == null) {
            return false;
        }
        boolean z11 = this.f10507r.d(view) > 0;
        boolean z12 = this.f10507r.e(view) > 0;
        if (!z11 || !z12) {
            return z11 ? Math.abs(f11) > ((float) this.f10491b) : z12 && Math.abs(f12) > ((float) this.f10491b);
        }
        float f13 = (f11 * f11) + (f12 * f12);
        int i11 = this.f10491b;
        return f13 > ((float) (i11 * i11));
    }

    private float f(float f11, float f12, float f13) {
        float fAbs = Math.abs(f11);
        if (fAbs < f12) {
            return 0.0f;
        }
        return fAbs > f13 ? f11 > 0.0f ? f13 : -f13 : f11;
    }

    private int g(int i11, int i12, int i13) {
        int iAbs = Math.abs(i11);
        if (iAbs < i12) {
            return 0;
        }
        return iAbs > i13 ? i11 > 0 ? i13 : -i13 : i11;
    }

    private void h() {
        float[] fArr = this.f10493d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f10494e, 0.0f);
        Arrays.fill(this.f10495f, 0.0f);
        Arrays.fill(this.f10496g, 0.0f);
        Arrays.fill(this.f10497h, 0);
        Arrays.fill(this.f10498i, 0);
        Arrays.fill(this.f10499j, 0);
        this.f10500k = 0;
    }

    private void i(int i11) {
        float[] fArr = this.f10493d;
        if (fArr == null || fArr.length <= i11) {
            return;
        }
        fArr[i11] = 0.0f;
        this.f10494e[i11] = 0.0f;
        this.f10495f[i11] = 0.0f;
        this.f10496g[i11] = 0.0f;
        this.f10497h[i11] = 0;
        this.f10498i[i11] = 0;
        this.f10499j[i11] = 0;
        this.f10500k = (~(1 << i11)) & this.f10500k;
    }

    private int j(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        int width = this.f10510u.getWidth();
        float f11 = width / 2;
        float fP = f11 + (p(Math.min(1.0f, Math.abs(i11) / width)) * f11);
        int iAbs = Math.abs(i12);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fP / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i11) / i13) + 1.0f) * 256.0f), 600);
    }

    private int k(View view, int i11, int i12, int i13, int i14) {
        float f11;
        float f12;
        float f13;
        float f14;
        int iG = g(i13, (int) this.f10503n, (int) this.f10502m);
        int iG2 = g(i14, (int) this.f10503n, (int) this.f10502m);
        int iAbs = Math.abs(i11);
        int iAbs2 = Math.abs(i12);
        int iAbs3 = Math.abs(iG);
        int iAbs4 = Math.abs(iG2);
        int i15 = iAbs3 + iAbs4;
        int i16 = iAbs + iAbs2;
        if (iG != 0) {
            f11 = iAbs3;
            f12 = i15;
        } else {
            f11 = iAbs;
            f12 = i16;
        }
        float f15 = f11 / f12;
        if (iG2 != 0) {
            f13 = iAbs4;
            f14 = i15;
        } else {
            f13 = iAbs2;
            f14 = i16;
        }
        return (int) ((j(i11, iG, this.f10507r.d(view)) * f15) + (j(i12, iG2, this.f10507r.e(view)) * (f13 / f14)));
    }

    public static a m(ViewGroup viewGroup, float f11, Interpolator interpolator, c cVar) {
        a aVarN = n(viewGroup, interpolator, cVar);
        aVarN.f10491b = (int) (aVarN.f10491b * (1.0f / f11));
        return aVarN;
    }

    public static a n(ViewGroup viewGroup, Interpolator interpolator, c cVar) {
        return new a(viewGroup.getContext(), viewGroup, interpolator, cVar);
    }

    private void o(float f11, float f12) {
        this.f10509t = true;
        this.f10507r.l(this.f10508s, f11, f12);
        this.f10509t = false;
        if (this.f10490a == 1) {
            F(0);
        }
    }

    private float p(float f11) {
        return (float) Math.sin((float) (((double) (f11 - 0.5f)) * 0.4712389167638204d));
    }

    private void q(int i11, int i12, int i13, int i14) {
        int left = this.f10508s.getLeft();
        int top = this.f10508s.getTop();
        if (i13 != 0) {
            i11 = this.f10507r.a(this.f10508s, i11, i13);
            this.f10508s.offsetLeftAndRight(i11 - left);
        }
        int i15 = i11;
        if (i14 != 0) {
            i12 = this.f10507r.b(this.f10508s, i12, i14);
            this.f10508s.offsetTopAndBottom(i12 - top);
        }
        int i16 = i12;
        if (i13 == 0 && i14 == 0) {
            return;
        }
        this.f10507r.k(this.f10508s, i15, i16, i15 - left, i16 - top);
    }

    private void r(int i11) {
        float[] fArr = this.f10493d;
        if (fArr == null || fArr.length <= i11) {
            int i12 = i11 + 1;
            float[] fArr2 = new float[i12];
            float[] fArr3 = new float[i12];
            float[] fArr4 = new float[i12];
            float[] fArr5 = new float[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[i12];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f10494e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f10495f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f10496g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f10497h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f10498i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f10499j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f10493d = fArr2;
            this.f10494e = fArr3;
            this.f10495f = fArr4;
            this.f10496g = fArr5;
            this.f10497h = iArr;
            this.f10498i = iArr2;
            this.f10499j = iArr3;
        }
    }

    private boolean t(int i11, int i12, int i13, int i14) {
        int left = this.f10508s.getLeft();
        int top = this.f10508s.getTop();
        int i15 = i11 - left;
        int i16 = i12 - top;
        if (i15 == 0 && i16 == 0) {
            this.f10506q.abortAnimation();
            F(0);
            return false;
        }
        this.f10506q.startScroll(left, top, i15, i16, k(this.f10508s, i15, i16, i13, i14));
        F(2);
        return true;
    }

    private int u(int i11, int i12) {
        int i13 = i11 < this.f10510u.getLeft() + this.f10504o ? 1 : 0;
        if (i12 < this.f10510u.getTop() + this.f10504o) {
            i13 |= 4;
        }
        if (i11 > this.f10510u.getRight() - this.f10504o) {
            i13 |= 2;
        }
        return i12 > this.f10510u.getBottom() - this.f10504o ? i13 | 8 : i13;
    }

    public void A(MotionEvent motionEvent) {
        int i11;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            b();
        }
        if (this.f10501l == null) {
            this.f10501l = VelocityTracker.obtain();
        }
        this.f10501l.addMovement(motionEvent);
        int i12 = 0;
        if (actionMasked == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            View viewS = s((int) x11, (int) y11);
            D(x11, y11, pointerId);
            K(viewS, pointerId);
            int i13 = this.f10497h[pointerId];
            int i14 = this.f10505p;
            if ((i13 & i14) != 0) {
                this.f10507r.h(i13 & i14, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f10490a == 1) {
                B();
            }
            b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f10490a == 1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.f10492c);
                float x12 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float y12 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                float[] fArr = this.f10495f;
                int i15 = this.f10492c;
                int i16 = (int) (x12 - fArr[i15]);
                int i17 = (int) (y12 - this.f10496g[i15]);
                q(this.f10508s.getLeft() + i16, this.f10508s.getTop() + i17, i16, i17);
                E(motionEvent);
                return;
            }
            int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
            while (i12 < pointerCount) {
                int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i12);
                float x13 = MotionEventCompat.getX(motionEvent, i12);
                float y13 = MotionEventCompat.getY(motionEvent, i12);
                float f11 = x13 - this.f10493d[pointerId2];
                float f12 = y13 - this.f10494e[pointerId2];
                C(f11, f12, pointerId2);
                if (this.f10490a != 1) {
                    View viewS2 = s((int) this.f10493d[pointerId2], (int) this.f10494e[pointerId2]);
                    if (e(viewS2, f11, f12) && K(viewS2, pointerId2)) {
                        break;
                    } else {
                        i12++;
                    }
                } else {
                    break;
                }
            }
            E(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f10490a == 1) {
                o(0.0f, 0.0f);
            }
            b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            float x14 = MotionEventCompat.getX(motionEvent, actionIndex);
            float y14 = MotionEventCompat.getY(motionEvent, actionIndex);
            D(x14, y14, pointerId3);
            if (this.f10490a != 0) {
                if (x((int) x14, (int) y14)) {
                    K(this.f10508s, pointerId3);
                    return;
                }
                return;
            } else {
                K(s((int) x14, (int) y14), pointerId3);
                int i18 = this.f10497h[pointerId3];
                int i19 = this.f10505p;
                if ((i18 & i19) != 0) {
                    this.f10507r.h(i18 & i19, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        if (this.f10490a == 1 && pointerId4 == this.f10492c) {
            int pointerCount2 = MotionEventCompat.getPointerCount(motionEvent);
            while (true) {
                if (i12 >= pointerCount2) {
                    i11 = -1;
                    break;
                }
                int pointerId5 = MotionEventCompat.getPointerId(motionEvent, i12);
                if (pointerId5 != this.f10492c) {
                    View viewS3 = s((int) MotionEventCompat.getX(motionEvent, i12), (int) MotionEventCompat.getY(motionEvent, i12));
                    View view = this.f10508s;
                    if (viewS3 == view && K(view, pointerId5)) {
                        i11 = this.f10492c;
                        break;
                    }
                }
                i12++;
            }
            if (i11 == -1) {
                B();
            }
        }
        i(pointerId4);
    }

    void F(int i11) {
        if (this.f10490a != i11) {
            this.f10490a = i11;
            this.f10507r.j(i11);
            if (this.f10490a == 0) {
                this.f10508s = null;
            }
        }
    }

    public void G(float f11) {
        this.f10503n = f11;
    }

    public boolean H(int i11, int i12) {
        if (this.f10509t) {
            return t(i11, i12, (int) VelocityTrackerCompat.getXVelocity(this.f10501l, this.f10492c), (int) VelocityTrackerCompat.getYVelocity(this.f10501l, this.f10492c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean I(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sothree.slidinguppanel.a.I(android.view.MotionEvent):boolean");
    }

    public boolean J(View view, int i11, int i12) {
        this.f10508s = view;
        this.f10492c = -1;
        return t(i11, i12, 0, 0);
    }

    boolean K(View view, int i11) {
        if (view == this.f10508s && this.f10492c == i11) {
            return true;
        }
        if (view == null || !this.f10507r.m(view, i11)) {
            return false;
        }
        this.f10492c = i11;
        c(view, i11);
        return true;
    }

    public void a() {
        b();
        if (this.f10490a == 2) {
            int currX = this.f10506q.getCurrX();
            int currY = this.f10506q.getCurrY();
            this.f10506q.abortAnimation();
            int currX2 = this.f10506q.getCurrX();
            int currY2 = this.f10506q.getCurrY();
            this.f10507r.k(this.f10508s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        F(0);
    }

    public void b() {
        this.f10492c = -1;
        h();
        VelocityTracker velocityTracker = this.f10501l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10501l = null;
        }
    }

    public void c(View view, int i11) {
        if (view.getParent() == this.f10510u) {
            this.f10508s = view;
            this.f10492c = i11;
            this.f10507r.i(view, i11);
            F(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f10510u + ")");
    }

    public boolean l(boolean z11) {
        if (this.f10508s == null) {
            return false;
        }
        if (this.f10490a == 2) {
            boolean zComputeScrollOffset = this.f10506q.computeScrollOffset();
            int currX = this.f10506q.getCurrX();
            int currY = this.f10506q.getCurrY();
            int left = currX - this.f10508s.getLeft();
            int top = currY - this.f10508s.getTop();
            if (!zComputeScrollOffset && top != 0) {
                this.f10508s.setTop(0);
                return true;
            }
            if (left != 0) {
                this.f10508s.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.f10508s.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f10507r.k(this.f10508s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f10506q.getFinalX() && currY == this.f10506q.getFinalY()) {
                this.f10506q.abortAnimation();
                zComputeScrollOffset = this.f10506q.isFinished();
            }
            if (!zComputeScrollOffset) {
                if (z11) {
                    this.f10510u.post(this.f10511v);
                } else {
                    F(0);
                }
            }
        }
        return this.f10490a == 2;
    }

    public View s(int i11, int i12) {
        for (int childCount = this.f10510u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f10510u.getChildAt(this.f10507r.c(childCount));
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && i12 >= childAt.getTop() && i12 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int v() {
        return this.f10491b;
    }

    public int w() {
        return this.f10490a;
    }

    public boolean x(int i11, int i12) {
        return z(this.f10508s, i11, i12);
    }

    public boolean y() {
        return this.f10490a == 1;
    }

    public boolean z(View view, int i11, int i12) {
        return view != null && i11 >= view.getLeft() && i11 < view.getRight() && i12 >= view.getTop() && i12 < view.getBottom();
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class c {
        public int a(View view, int i11, int i12) {
            return 0;
        }

        public abstract int b(View view, int i11, int i12);

        public int d(View view) {
            return 0;
        }

        public abstract int e(View view);

        public boolean g(int i11) {
            return false;
        }

        public abstract void i(View view, int i11);

        public abstract void j(int i11);

        public abstract void k(View view, int i11, int i12, int i13, int i14);

        public abstract void l(View view, float f11, float f12);

        public abstract boolean m(View view, int i11);

        public int c(int i11) {
            return i11;
        }

        public void f(int i11, int i12) {
        }

        public void h(int i11, int i12) {
        }
    }
}
