package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.PlaybackException;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements x6.f, NestedScrollingParent {

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    protected static ViewGroup.MarginLayoutParams f10358d5 = new ViewGroup.MarginLayoutParams(-1, -1);
    protected int A;
    protected y6.a A4;
    protected int B;
    protected int B4;
    protected y6.a C4;
    protected int D4;
    protected int E4;
    protected float F4;
    protected float G4;
    protected int H;
    protected float H4;
    protected int I;
    protected float I4;
    protected float J4;
    protected x6.a K4;
    protected Scroller L;
    protected x6.a L4;
    protected VelocityTracker M;
    protected boolean M1;
    protected x6.b M4;
    protected Paint N4;
    protected Handler O4;
    protected Interpolator P;
    protected x6.e P4;
    protected int[] Q;
    protected RefreshState Q4;
    protected RefreshState R4;
    protected long S4;
    protected int T4;
    protected int U4;
    protected boolean V1;
    protected boolean V2;
    protected boolean V4;
    protected boolean W;
    protected boolean W4;
    protected boolean X4;
    protected boolean Y4;
    protected boolean Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f10359a;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    protected MotionEvent f10360a5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f10361b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected boolean f10362b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected boolean f10363b2;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    protected Runnable f10364b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f10365c;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    protected ValueAnimator f10366c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f10367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f10368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f10369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f10370g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f10371i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected boolean f10372i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    protected boolean f10373i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f10374k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    protected boolean f10375m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    protected boolean f10376n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected float f10377o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    protected boolean f10378o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected float f10379p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected boolean f10380p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    protected boolean f10381p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    protected boolean f10382p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    protected boolean f10383p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    protected boolean f10384p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected float f10385q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    protected a7.g f10386q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected char f10387r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    protected a7.e f10388r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f10389s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    protected a7.f f10390s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    protected a7.i f10391t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    protected int f10392u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f10393v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected boolean f10394v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    protected boolean f10395v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    protected boolean f10396v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    protected boolean f10397v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f10398w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    protected int[] f10399w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f10400x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    protected boolean f10401x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    protected boolean f10402x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    protected NestedScrollingChildHelper f10403x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f10404y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected boolean f10405y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    protected boolean f10406y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    protected NestedScrollingParentHelper f10407y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f10408z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    protected int f10409z4;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10412a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f10412a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10412a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10412a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10412a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10412a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10412a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10412a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10412a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10412a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10412a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10412a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10412a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10413a;

        b(boolean z11) {
            this.f10413a = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f10413a);
            }
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10415a;

        c(boolean z11) {
            this.f10415a = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.S4 = System.currentTimeMillis();
                SmartRefreshLayout.this.C(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                a7.g gVar = smartRefreshLayout.f10386q4;
                if (gVar != null) {
                    if (this.f10415a) {
                        gVar.c(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f10390s4 == null) {
                    smartRefreshLayout.s(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                x6.a aVar = smartRefreshLayout2.K4;
                if (aVar != null) {
                    int i11 = smartRefreshLayout2.f10409z4;
                    aVar.f(smartRefreshLayout2, i11, (int) (smartRefreshLayout2.F4 * i11));
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                a7.f fVar = smartRefreshLayout3.f10390s4;
                if (fVar == null || !(smartRefreshLayout3.K4 instanceof x6.d)) {
                    return;
                }
                if (this.f10415a) {
                    fVar.c(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                a7.f fVar2 = smartRefreshLayout4.f10390s4;
                x6.d dVar = (x6.d) smartRefreshLayout4.K4;
                int i12 = smartRefreshLayout4.f10409z4;
                fVar2.p(dVar, i12, (int) (smartRefreshLayout4.F4 * i12));
            }
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f10366c5 = null;
                if (smartRefreshLayout.f10361b == 0 && (refreshState = smartRefreshLayout.Q4) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                    smartRefreshLayout.C(refreshState2);
                    return;
                }
                RefreshState refreshState3 = smartRefreshLayout.Q4;
                if (refreshState3 != smartRefreshLayout.R4) {
                    smartRefreshLayout.setViceState(refreshState3);
                }
            }
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.P4.d(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            a7.e eVar = smartRefreshLayout.f10388r4;
            if (eVar != null) {
                eVar.n(smartRefreshLayout);
            } else if (smartRefreshLayout.f10390s4 == null) {
                smartRefreshLayout.n(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            a7.f fVar = smartRefreshLayout2.f10390s4;
            if (fVar != null) {
                fVar.n(smartRefreshLayout2);
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10420a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Boolean f10422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f10423d;

        g(int i11, Boolean bool, boolean z11) {
            this.f10421b = i11;
            this.f10422c = bool;
            this.f10423d = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11 = this.f10420a;
            if (i11 == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.Q4;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.R4 == RefreshState.Refreshing) {
                    smartRefreshLayout.R4 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f10366c5;
                    if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f10366c5.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f10366c5 = null;
                        if (smartRefreshLayout2.P4.a(0) == null) {
                            SmartRefreshLayout.this.C(refreshState2);
                        } else {
                            SmartRefreshLayout.this.C(RefreshState.PullDownCanceled);
                        }
                    } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.K4 != null && smartRefreshLayout.M4 != null) {
                        this.f10420a = i11 + 1;
                        smartRefreshLayout.O4.postDelayed(this, this.f10421b);
                        SmartRefreshLayout.this.C(RefreshState.RefreshFinish);
                        if (this.f10422c == Boolean.FALSE) {
                            SmartRefreshLayout.this.L(false);
                        }
                    }
                }
                if (this.f10422c == Boolean.TRUE) {
                    SmartRefreshLayout.this.L(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int iK = smartRefreshLayout3.K4.k(smartRefreshLayout3, this.f10423d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            a7.f fVar = smartRefreshLayout4.f10390s4;
            if (fVar != null) {
                x6.a aVar = smartRefreshLayout4.K4;
                if (aVar instanceof x6.d) {
                    fVar.o((x6.d) aVar, this.f10423d);
                }
            }
            if (iK < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.f10389s || smartRefreshLayout5.f10397v4) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.f10389s) {
                        float f11 = smartRefreshLayout6.f10379p;
                        smartRefreshLayout6.f10374k = f11;
                        smartRefreshLayout6.f10367d = 0;
                        smartRefreshLayout6.f10389s = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout6.f10377o, (f11 + smartRefreshLayout6.f10361b) - (smartRefreshLayout6.f10359a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout7.f10377o, smartRefreshLayout7.f10379p + smartRefreshLayout7.f10361b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.f10397v4) {
                        smartRefreshLayout8.f10392u4 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout8.f10377o, smartRefreshLayout8.f10379p, 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        smartRefreshLayout9.f10397v4 = false;
                        smartRefreshLayout9.f10367d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i12 = smartRefreshLayout10.f10361b;
                if (i12 <= 0) {
                    if (i12 < 0) {
                        smartRefreshLayout10.h(0, iK, smartRefreshLayout10.P, smartRefreshLayout10.f10369f);
                        return;
                    } else {
                        smartRefreshLayout10.P4.d(0, false);
                        SmartRefreshLayout.this.P4.f(RefreshState.None);
                        return;
                    }
                }
                ValueAnimator valueAnimatorH = smartRefreshLayout10.h(0, iK, smartRefreshLayout10.P, smartRefreshLayout10.f10369f);
                SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerB = smartRefreshLayout11.f10395v2 ? smartRefreshLayout11.M4.b(smartRefreshLayout11.f10361b) : null;
                if (valueAnimatorH == null || animatorUpdateListenerB == null) {
                    return;
                }
                valueAnimatorH.addUpdateListener(animatorUpdateListenerB);
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10425a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f10427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f10428d;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f10430a;

            /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            class C0191a extends AnimatorListenerAdapter {
                C0191a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.Y4 = false;
                        if (hVar.f10427c) {
                            smartRefreshLayout.L(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.Q4 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.C(RefreshState.None);
                        }
                    }
                }
            }

            a(int i11) {
                this.f10430a = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerB;
                ValueAnimator valueAnimatorA;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f10382p2 || this.f10430a >= 0) {
                    animatorUpdateListenerB = null;
                } else {
                    animatorUpdateListenerB = smartRefreshLayout.M4.b(smartRefreshLayout.f10361b);
                    if (animatorUpdateListenerB != null) {
                        animatorUpdateListenerB.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0191a c0191a = new C0191a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout2.f10361b;
                if (i11 > 0) {
                    valueAnimatorA = smartRefreshLayout2.P4.a(0);
                } else {
                    if (animatorUpdateListenerB != null || i11 == 0) {
                        ValueAnimator valueAnimator = smartRefreshLayout2.f10366c5;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            SmartRefreshLayout.this.f10366c5.cancel();
                            SmartRefreshLayout.this.f10366c5 = null;
                        }
                        SmartRefreshLayout.this.P4.d(0, false);
                        SmartRefreshLayout.this.P4.f(RefreshState.None);
                    } else if (hVar.f10427c && smartRefreshLayout2.f10401x1) {
                        int i12 = smartRefreshLayout2.B4;
                        if (i11 >= (-i12)) {
                            smartRefreshLayout2.C(RefreshState.None);
                        } else {
                            valueAnimatorA = smartRefreshLayout2.P4.a(-i12);
                        }
                    } else {
                        valueAnimatorA = smartRefreshLayout2.P4.a(0);
                    }
                    valueAnimatorA = null;
                }
                if (valueAnimatorA != null) {
                    valueAnimatorA.addListener(c0191a);
                } else {
                    c0191a.onAnimationEnd(null);
                }
            }
        }

        h(int i11, boolean z11, boolean z12) {
            this.f10426b = i11;
            this.f10427c = z11;
            this.f10428d = z12;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 329
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f10433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f10435c;

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f10366c5 == null || smartRefreshLayout.K4 == null) {
                    return;
                }
                smartRefreshLayout.P4.d(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f10366c5 = null;
                    if (smartRefreshLayout.K4 == null) {
                        smartRefreshLayout.P4.f(RefreshState.None);
                        return;
                    }
                    RefreshState refreshState = smartRefreshLayout.Q4;
                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                    if (refreshState != refreshState2) {
                        smartRefreshLayout.P4.f(refreshState2);
                    }
                    SmartRefreshLayout.this.setStateRefreshing(!r5.f10435c);
                }
            }
        }

        i(float f11, int i11, boolean z11) {
            this.f10433a = f11;
            this.f10434b = i11;
            this.f10435c = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.R4 != RefreshState.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.f10366c5;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.f10366c5.cancel();
                SmartRefreshLayout.this.f10366c5 = null;
            }
            SmartRefreshLayout.this.f10377o = r0.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.P4.f(RefreshState.PullDownToRefresh);
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.f10366c5 = ValueAnimator.ofInt(smartRefreshLayout2.f10361b, (int) (smartRefreshLayout2.f10409z4 * this.f10433a));
            SmartRefreshLayout.this.f10366c5.setDuration(this.f10434b);
            SmartRefreshLayout.this.f10366c5.setInterpolator(new c7.b(c7.b.f1705b));
            SmartRefreshLayout.this.f10366c5.addUpdateListener(new a());
            SmartRefreshLayout.this.f10366c5.addListener(new b());
            SmartRefreshLayout.this.f10366c5.start();
        }
    }

    protected class j implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10441c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f10444f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10439a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10440b = 10;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f10443e = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f10442d = AnimationUtils.currentAnimationTimeMillis();

        j(float f11, int i11) {
            this.f10444f = f11;
            this.f10441c = i11;
            SmartRefreshLayout.this.O4.postDelayed(this, this.f10440b);
            if (f11 > 0.0f) {
                SmartRefreshLayout.this.P4.f(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.P4.f(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f10364b5 != this || smartRefreshLayout.Q4.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout.f10361b) < Math.abs(this.f10441c)) {
                double d11 = this.f10444f;
                this.f10439a = this.f10439a + 1;
                this.f10444f = (float) (d11 * Math.pow(0.949999988079071d, r2 * 2));
            } else if (this.f10441c != 0) {
                double d12 = this.f10444f;
                this.f10439a = this.f10439a + 1;
                this.f10444f = (float) (d12 * Math.pow(0.44999998807907104d, r2 * 2));
            } else {
                double d13 = this.f10444f;
                this.f10439a = this.f10439a + 1;
                this.f10444f = (float) (d13 * Math.pow(0.8500000238418579d, r2 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f11 = this.f10444f * (((jCurrentAnimationTimeMillis - this.f10442d) * 1.0f) / 1000.0f);
            if (Math.abs(f11) >= 1.0f) {
                this.f10442d = jCurrentAnimationTimeMillis;
                float f12 = this.f10443e + f11;
                this.f10443e = f12;
                SmartRefreshLayout.this.B(f12);
                SmartRefreshLayout.this.O4.postDelayed(this, this.f10440b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            RefreshState refreshState = smartRefreshLayout2.R4;
            boolean z11 = refreshState.isDragging;
            if (z11 && refreshState.isHeader) {
                smartRefreshLayout2.P4.f(RefreshState.PullDownCanceled);
            } else if (z11 && refreshState.isFooter) {
                smartRefreshLayout2.P4.f(RefreshState.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.f10364b5 = null;
            if (Math.abs(smartRefreshLayout3.f10361b) >= Math.abs(this.f10441c)) {
                int iMin = Math.min(Math.max((int) c7.b.i(Math.abs(SmartRefreshLayout.this.f10361b - this.f10441c)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.h(this.f10441c, 0, smartRefreshLayout4.P, iMin);
            }
        }
    }

    protected class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10446a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f10449d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10447b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10448c = 10;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f10450e = 0.98f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f10451f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f10452g = AnimationUtils.currentAnimationTimeMillis();

        k(float f11) {
            this.f10449d = f11;
            this.f10446a = SmartRefreshLayout.this.f10361b;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable a() {
            /*
                r11 = this;
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.Q4
                boolean r2 = r1.isFinishing
                r3 = 0
                if (r2 == 0) goto La
                return r3
            La:
                int r2 = r0.f10361b
                if (r2 == 0) goto La7
                boolean r1 = r1.isOpening
                if (r1 != 0) goto L26
                boolean r1 = r0.f10396v3
                if (r1 == 0) goto L59
                boolean r1 = r0.f10401x1
                if (r1 == 0) goto L59
                boolean r1 = r0.f10375m4
                if (r1 == 0) goto L59
                boolean r1 = r0.f10380p0
                boolean r0 = r0.x(r1)
                if (r0 == 0) goto L59
            L26:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.Q4
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
                if (r1 == r2) goto L42
                boolean r1 = r0.f10396v3
                if (r1 == 0) goto L4b
                boolean r1 = r0.f10401x1
                if (r1 == 0) goto L4b
                boolean r1 = r0.f10375m4
                if (r1 == 0) goto L4b
                boolean r1 = r0.f10380p0
                boolean r0 = r0.x(r1)
                if (r0 == 0) goto L4b
            L42:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r1 = r0.f10361b
                int r0 = r0.B4
                int r0 = -r0
                if (r1 < r0) goto L59
            L4b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.Q4
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto La7
                int r1 = r0.f10361b
                int r0 = r0.f10409z4
                if (r1 <= r0) goto La7
            L59:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r0 = r0.f10361b
                float r1 = r11.f10449d
                r2 = 0
                r4 = r0
            L61:
                int r5 = r0 * r4
                if (r5 <= 0) goto La7
                double r5 = (double) r1
                float r1 = r11.f10450e
                double r7 = (double) r1
                int r2 = r2 + 1
                int r1 = r11.f10448c
                int r1 = r1 * r2
                float r1 = (float) r1
                r9 = 1092616192(0x41200000, float:10.0)
                float r1 = r1 / r9
                double r9 = (double) r1
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r1 = (float) r5
                int r5 = r11.f10448c
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r1
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto La3
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.Q4
                boolean r2 = r1.isOpening
                if (r2 == 0) goto La2
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto L9b
                int r5 = r0.f10409z4
                if (r4 > r5) goto La2
            L9b:
                if (r1 == r2) goto La7
                int r0 = r0.B4
                int r0 = -r0
                if (r4 >= r0) goto La7
            La2:
                return r3
            La3:
                float r4 = (float) r4
                float r4 = r4 + r5
                int r4 = (int) r4
                goto L61
            La7:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.f10451f = r0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.O4
                int r1 = r11.f10448c
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.k.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f10364b5 != this || smartRefreshLayout.Q4.isFinishing) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j11 = jCurrentAnimationTimeMillis - this.f10452g;
            float fPow = (float) (((double) this.f10449d) * Math.pow(this.f10450e, (jCurrentAnimationTimeMillis - this.f10451f) / (1000.0f / this.f10448c)));
            this.f10449d = fPow;
            float f11 = fPow * ((j11 * 1.0f) / 1000.0f);
            if (Math.abs(f11) <= 1.0f) {
                SmartRefreshLayout.this.f10364b5 = null;
                return;
            }
            this.f10452g = jCurrentAnimationTimeMillis;
            int i11 = (int) (this.f10446a + f11);
            this.f10446a = i11;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f10361b * i11 > 0) {
                smartRefreshLayout2.P4.d(i11, true);
                SmartRefreshLayout.this.O4.postDelayed(this, this.f10448c);
                return;
            }
            smartRefreshLayout2.f10364b5 = null;
            smartRefreshLayout2.P4.d(0, true);
            c7.b.d(SmartRefreshLayout.this.M4.f(), (int) (-this.f10449d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.Y4 || f11 <= 0.0f) {
                return;
            }
            smartRefreshLayout3.Y4 = false;
        }
    }

    public class l implements x6.e {
        public l() {
        }

        @Override // x6.e
        public ValueAnimator a(int i11) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.h(i11, 0, smartRefreshLayout.P, smartRefreshLayout.f10369f);
        }

        @Override // x6.e
        @NonNull
        public x6.f b() {
            return SmartRefreshLayout.this;
        }

        @Override // x6.e
        public x6.e c() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.Q4 == RefreshState.TwoLevel) {
                smartRefreshLayout.P4.f(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f10361b == 0) {
                    d(0, false);
                    SmartRefreshLayout.this.C(RefreshState.None);
                } else {
                    a(0).setDuration(SmartRefreshLayout.this.f10368e);
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00b0  */
        @Override // x6.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public x6.e d(int r19, boolean r20) {
            /*
                Method dump skipped, instruction units count: 888
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.l.d(int, boolean):x6.e");
        }

        @Override // x6.e
        public x6.e e(@NonNull x6.a aVar, int i11) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.N4 == null && i11 != 0) {
                smartRefreshLayout.N4 = new Paint();
            }
            if (aVar.equals(SmartRefreshLayout.this.K4)) {
                SmartRefreshLayout.this.T4 = i11;
            } else if (aVar.equals(SmartRefreshLayout.this.L4)) {
                SmartRefreshLayout.this.U4 = i11;
            }
            return this;
        }

        @Override // x6.e
        public x6.e f(@NonNull RefreshState refreshState) {
            switch (a.f10412a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.Q4;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.f10361b == 0) {
                        smartRefreshLayout.C(refreshState3);
                    } else if (smartRefreshLayout.f10361b != 0) {
                        a(0);
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.Q4.isOpening && smartRefreshLayout2.x(smartRefreshLayout2.W)) {
                        SmartRefreshLayout.this.C(RefreshState.PullDownToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    }
                    break;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.x(smartRefreshLayout3.f10380p0)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.Q4;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.f10396v3 || !smartRefreshLayout4.f10401x1 || !smartRefreshLayout4.f10375m4)) {
                            smartRefreshLayout4.C(RefreshState.PullUpToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.Q4.isOpening && smartRefreshLayout5.x(smartRefreshLayout5.W)) {
                        SmartRefreshLayout.this.C(RefreshState.PullDownCanceled);
                        f(RefreshState.None);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    }
                    break;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.x(smartRefreshLayout6.f10380p0)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.Q4.isOpening && (!smartRefreshLayout7.f10396v3 || !smartRefreshLayout7.f10401x1 || !smartRefreshLayout7.f10375m4)) {
                            smartRefreshLayout7.C(RefreshState.PullUpCanceled);
                            f(RefreshState.None);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.Q4.isOpening && smartRefreshLayout8.x(smartRefreshLayout8.W)) {
                        SmartRefreshLayout.this.C(RefreshState.ReleaseToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.x(smartRefreshLayout9.f10380p0)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.Q4;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.f10396v3 || !smartRefreshLayout10.f10401x1 || !smartRefreshLayout10.f10375m4)) {
                            smartRefreshLayout10.C(RefreshState.ReleaseToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.Q4.isOpening && smartRefreshLayout11.x(smartRefreshLayout11.W)) {
                        SmartRefreshLayout.this.C(RefreshState.ReleaseToTwoLevel);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.Q4.isOpening && smartRefreshLayout12.x(smartRefreshLayout12.W)) {
                        SmartRefreshLayout.this.C(RefreshState.RefreshReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    }
                    break;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.Q4.isOpening && smartRefreshLayout13.x(smartRefreshLayout13.f10380p0)) {
                        SmartRefreshLayout.this.C(RefreshState.LoadReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    }
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.C(refreshState);
                    break;
            }
            return null;
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public boolean A() {
        return this.Q4 == RefreshState.Refreshing;
    }

    protected void B(float f11) {
        RefreshState refreshState;
        float f12 = (!this.f10397v4 || this.f10402x2 || f11 >= 0.0f || this.M4.d()) ? f11 : 0.0f;
        if (f12 > this.f10370g * 5 && getTag() == null) {
            int i11 = z6.a.srl_tag;
            if (getTag(i11) == null) {
                float f13 = this.f10379p;
                int i12 = this.f10370g;
                if (f13 < i12 / 6.0f && this.f10377o < i12 / 16.0f) {
                    Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                    setTag(i11, "你这么死拉，臣妾做不到啊！");
                }
            }
        }
        RefreshState refreshState2 = this.Q4;
        if (refreshState2 == RefreshState.TwoLevel && f12 > 0.0f) {
            this.P4.d(Math.min((int) f12, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f12 >= 0.0f) {
            int i13 = this.f10409z4;
            if (f12 < i13) {
                this.P4.d((int) f12, true);
            } else {
                double d11 = (this.F4 - 1.0f) * i13;
                int iMax = Math.max((this.f10370g * 4) / 3, getHeight());
                int i14 = this.f10409z4;
                double d12 = iMax - i14;
                double dMax = Math.max(0.0f, (f12 - i14) * this.f10385q);
                double d13 = -dMax;
                if (d12 == 0.0d) {
                    d12 = 1.0d;
                }
                this.P4.d(((int) Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / d12)), dMax)) + this.f10409z4, true);
            }
        } else if (f12 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.f10401x1 && this.f10396v3 && this.f10375m4 && x(this.f10380p0)) || (this.f10363b2 && !this.f10396v3 && x(this.f10380p0))))) {
            int i15 = this.B4;
            if (f12 > (-i15)) {
                this.P4.d((int) f12, true);
            } else {
                double d14 = (this.G4 - 1.0f) * i15;
                int iMax2 = Math.max((this.f10370g * 4) / 3, getHeight());
                int i16 = this.B4;
                double d15 = iMax2 - i16;
                double d16 = -Math.min(0.0f, (i16 + f12) * this.f10385q);
                double d17 = -d16;
                if (d15 == 0.0d) {
                    d15 = 1.0d;
                }
                this.P4.d(((int) (-Math.min(d14 * (1.0d - Math.pow(100.0d, d17 / d15)), d16))) - this.B4, true);
            }
        } else if (f12 >= 0.0f) {
            double d18 = this.F4 * this.f10409z4;
            double dMax2 = Math.max(this.f10370g / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.f10385q * f12);
            double d19 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.P4.d((int) Math.min(d18 * (1.0d - Math.pow(100.0d, d19 / dMax2)), dMax3), true);
        } else {
            double d21 = this.G4 * this.B4;
            double dMax4 = Math.max(this.f10370g / 2, getHeight());
            double d22 = -Math.min(0.0f, this.f10385q * f12);
            double d23 = -d22;
            if (dMax4 == 0.0d) {
                dMax4 = 1.0d;
            }
            this.P4.d((int) (-Math.min(d21 * (1.0d - Math.pow(100.0d, d23 / dMax4)), d22)), true);
        }
        if (!this.f10363b2 || this.f10396v3 || !x(this.f10380p0) || f12 >= 0.0f || (refreshState = this.Q4) == RefreshState.Refreshing || refreshState == RefreshState.Loading || refreshState == RefreshState.LoadFinish) {
            return;
        }
        if (this.f10383p3) {
            this.f10364b5 = null;
            this.P4.a(-this.B4);
        }
        setStateDirectLoading(false);
        this.O4.postDelayed(new f(), this.f10369f);
    }

    protected void C(RefreshState refreshState) {
        RefreshState refreshState2 = this.Q4;
        if (refreshState2 == refreshState) {
            if (this.R4 != refreshState2) {
                this.R4 = refreshState2;
                return;
            }
            return;
        }
        this.Q4 = refreshState;
        this.R4 = refreshState;
        x6.a aVar = this.K4;
        x6.a aVar2 = this.L4;
        a7.f fVar = this.f10390s4;
        if (aVar != null) {
            aVar.q(this, refreshState2, refreshState);
        }
        if (aVar2 != null) {
            aVar2.q(this, refreshState2, refreshState);
        }
        if (fVar != null) {
            fVar.q(this, refreshState2, refreshState);
        }
        if (refreshState == RefreshState.LoadFinish) {
            this.Y4 = false;
        }
    }

    protected void D() {
        RefreshState refreshState = this.Q4;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.I <= -1000 || this.f10361b <= getHeight() / 2) {
                if (this.f10389s) {
                    this.P4.c();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorA = this.P4.a(getHeight());
                if (valueAnimatorA != null) {
                    valueAnimatorA.setDuration(this.f10368e);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState == refreshState2 || (this.f10401x1 && this.f10396v3 && this.f10375m4 && this.f10361b < 0 && x(this.f10380p0))) {
            int i11 = this.f10361b;
            int i12 = this.B4;
            if (i11 < (-i12)) {
                this.P4.a(-i12);
                return;
            } else {
                if (i11 > 0) {
                    this.P4.a(0);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState3 = this.Q4;
        RefreshState refreshState4 = RefreshState.Refreshing;
        if (refreshState3 == refreshState4) {
            int i13 = this.f10361b;
            int i14 = this.f10409z4;
            if (i13 > i14) {
                this.P4.a(i14);
                return;
            } else {
                if (i13 < 0) {
                    this.P4.a(0);
                    return;
                }
                return;
            }
        }
        if (refreshState3 == RefreshState.PullDownToRefresh) {
            this.P4.f(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState3 == RefreshState.PullUpToLoad) {
            this.P4.f(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToRefresh) {
            this.P4.f(refreshState4);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToLoad) {
            this.P4.f(refreshState2);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToTwoLevel) {
            this.P4.f(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState3 == RefreshState.RefreshReleased) {
            if (this.f10366c5 == null) {
                this.P4.a(this.f10409z4);
            }
        } else if (refreshState3 == RefreshState.LoadReleased) {
            if (this.f10366c5 == null) {
                this.P4.a(-this.B4);
            }
        } else {
            if (refreshState3 == RefreshState.LoadFinish || this.f10361b == 0) {
                return;
            }
            this.P4.a(0);
        }
    }

    public x6.f E(float f11) {
        this.f10385q = f11;
        return this;
    }

    public x6.f F(boolean z11) {
        this.f10376n4 = true;
        this.f10380p0 = z11;
        return this;
    }

    public x6.f G(boolean z11) {
        this.f10402x2 = z11;
        x6.b bVar = this.M4;
        if (bVar != null) {
            bVar.a(z11);
        }
        return this;
    }

    public x6.f H(boolean z11) {
        this.W = z11;
        return this;
    }

    public x6.f I(float f11) {
        this.G4 = f11;
        x6.a aVar = this.L4;
        if (aVar == null || !this.X4) {
            this.C4 = this.C4.c();
        } else {
            x6.e eVar = this.P4;
            int i11 = this.B4;
            aVar.r(eVar, i11, (int) (i11 * f11));
        }
        return this;
    }

    public x6.f J(float f11) {
        this.F4 = f11;
        x6.a aVar = this.K4;
        if (aVar == null || !this.X4) {
            this.A4 = this.A4.c();
        } else {
            x6.e eVar = this.P4;
            int i11 = this.f10409z4;
            aVar.r(eVar, i11, (int) (f11 * i11));
        }
        return this;
    }

    public x6.f K(float f11) {
        this.H4 = f11;
        return this;
    }

    public x6.f L(boolean z11) {
        RefreshState refreshState = this.Q4;
        if (refreshState == RefreshState.Refreshing && z11) {
            v();
        } else if (refreshState == RefreshState.Loading && z11) {
            q();
        } else if (this.f10396v3 != z11) {
            this.f10396v3 = z11;
            x6.a aVar = this.L4;
            if (aVar instanceof x6.c) {
                if (((x6.c) aVar).a(z11)) {
                    this.f10375m4 = true;
                    if (this.f10396v3 && this.f10401x1 && this.f10361b > 0 && this.L4.getSpinnerStyle() == y6.b.f93108d && x(this.f10380p0) && y(this.W, this.K4)) {
                        this.L4.getView().setTranslationY(this.f10361b);
                    }
                } else {
                    this.f10375m4 = false;
                    new RuntimeException("Footer:" + this.L4 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public x6.f M(a7.e eVar) {
        this.f10388r4 = eVar;
        this.f10380p0 = this.f10380p0 || !(this.f10376n4 || eVar == null);
        return this;
    }

    public x6.f N(a7.f fVar) {
        this.f10390s4 = fVar;
        return this;
    }

    public x6.f O(a7.g gVar) {
        this.f10386q4 = gVar;
        return this;
    }

    public x6.f P(@NonNull x6.c cVar) {
        return Q(cVar, 0, 0);
    }

    public x6.f Q(@NonNull x6.c cVar, int i11, int i12) {
        x6.a aVar;
        x6.a aVar2 = this.L4;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.L4 = cVar;
        this.Y4 = false;
        this.U4 = 0;
        this.f10375m4 = false;
        this.W4 = false;
        this.C4 = y6.a.f93093c;
        this.f10380p0 = !this.f10376n4 || this.f10380p0;
        if (i11 == 0) {
            i11 = -1;
        }
        if (i12 == 0) {
            i12 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i11, i12);
        ViewGroup.LayoutParams layoutParams2 = cVar.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.L4.getSpinnerStyle().f93115b) {
            super.addView(this.L4.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.L4.getView(), 0, layoutParams);
        }
        int[] iArr = this.Q;
        if (iArr != null && (aVar = this.L4) != null) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public x6.f R(@NonNull x6.d dVar) {
        return S(dVar, 0, 0);
    }

    public x6.f S(@NonNull x6.d dVar, int i11, int i12) {
        x6.a aVar;
        x6.a aVar2 = this.K4;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.K4 = dVar;
        this.T4 = 0;
        this.V4 = false;
        this.A4 = y6.a.f93093c;
        if (i11 == 0) {
            i11 = -1;
        }
        if (i12 == 0) {
            i12 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i11, i12);
        ViewGroup.LayoutParams layoutParams2 = dVar.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.K4.getSpinnerStyle().f93115b) {
            super.addView(this.K4.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.K4.getView(), 0, layoutParams);
        }
        int[] iArr = this.Q;
        if (iArr != null && (aVar = this.K4) != null) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    protected boolean T(float f11) {
        if (f11 == 0.0f) {
            f11 = this.I;
        }
        if (Build.VERSION.SDK_INT > 27 && this.M4 != null) {
            getScaleY();
            View view = this.M4.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f11 = -f11;
            }
        }
        if (Math.abs(f11) > this.B) {
            int i11 = this.f10361b;
            if (i11 * f11 < 0.0f) {
                RefreshState refreshState = this.Q4;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i11 < 0 && this.f10396v3)) {
                    this.f10364b5 = new k(f11).a();
                    return true;
                }
                if (refreshState.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f11 < 0.0f && ((this.M1 && (this.f10380p0 || this.V1)) || ((this.Q4 == RefreshState.Loading && i11 >= 0) || (this.f10363b2 && x(this.f10380p0))))) || (f11 > 0.0f && ((this.M1 && this.W) || this.V1 || (this.Q4 == RefreshState.Refreshing && this.f10361b <= 0)))) {
                this.Z4 = false;
                this.L.fling(0, 0, 0, (int) (-f11), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.L.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // x6.f
    public x6.f a(boolean z11) {
        setNestedScrollingEnabled(z11);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.L.getCurrY();
        if (this.L.computeScrollOffset()) {
            int finalY = this.L.getFinalY();
            if ((finalY >= 0 || !((this.W || this.V1) && this.M4.g())) && (finalY <= 0 || !((this.f10380p0 || this.V1) && this.M4.d()))) {
                this.Z4 = true;
                invalidate();
            } else {
                if (this.Z4) {
                    i(finalY > 0 ? -this.L.getCurrVelocity() : this.L.getCurrVelocity());
                }
                this.L.forceFinished(true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00dc, code lost:
    
        if (r2.isFooter == false) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j11) {
        Paint paint;
        Paint paint2;
        x6.b bVar = this.M4;
        View view2 = bVar != null ? bVar.getView() : null;
        x6.a aVar = this.K4;
        if (aVar != null && aVar.getView() == view) {
            if (!x(this.W) || (!this.f10405y1 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.f10361b, view.getTop());
                int i11 = this.T4;
                if (i11 != 0 && (paint2 = this.N4) != null) {
                    paint2.setColor(i11);
                    if (this.K4.getSpinnerStyle().f93116c) {
                        iMax = view.getBottom();
                    } else if (this.K4.getSpinnerStyle() == y6.b.f93108d) {
                        iMax = view.getBottom() + this.f10361b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.N4);
                }
                if ((this.f10362b1 && this.K4.getSpinnerStyle() == y6.b.f93110f) || this.K4.getSpinnerStyle().f93116c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j11);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        x6.a aVar2 = this.L4;
        if (aVar2 != null && aVar2.getView() == view) {
            if (!x(this.f10380p0) || (!this.f10405y1 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f10361b, view.getBottom());
                int i12 = this.U4;
                if (i12 != 0 && (paint = this.N4) != null) {
                    paint.setColor(i12);
                    if (this.L4.getSpinnerStyle().f93116c) {
                        iMin = view.getTop();
                    } else if (this.L4.getSpinnerStyle() == y6.b.f93108d) {
                        iMin = view.getTop() + this.f10361b;
                    }
                    canvas.drawRect(0.0f, iMin, getWidth(), view.getBottom(), this.N4);
                }
                if ((this.f10372i1 && this.L4.getSpinnerStyle() == y6.b.f93110f) || this.L4.getSpinnerStyle().f93116c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j11);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j11);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f10407y4.getNestedScrollAxes();
    }

    @Nullable
    public x6.c getRefreshFooter() {
        x6.a aVar = this.L4;
        if (aVar instanceof x6.c) {
            return (x6.c) aVar;
        }
        return null;
    }

    @Nullable
    public x6.d getRefreshHeader() {
        x6.a aVar = this.K4;
        if (aVar instanceof x6.d) {
            return (x6.d) aVar;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.Q4;
    }

    protected ValueAnimator h(int i11, int i12, Interpolator interpolator, int i13) {
        if (this.f10361b == i11) {
            return null;
        }
        ValueAnimator valueAnimator = this.f10366c5;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f10366c5.cancel();
            this.f10366c5 = null;
        }
        this.f10364b5 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f10361b, i11);
        this.f10366c5 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i13);
        this.f10366c5.setInterpolator(interpolator);
        this.f10366c5.addListener(new d());
        this.f10366c5.addUpdateListener(new e());
        this.f10366c5.setStartDelay(i12);
        this.f10366c5.start();
        return this.f10366c5;
    }

    protected void i(float f11) {
        RefreshState refreshState;
        if (this.f10366c5 == null) {
            if (f11 > 0.0f && ((refreshState = this.Q4) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                this.f10364b5 = new j(f11, this.f10409z4);
                return;
            }
            if (f11 < 0.0f && (this.Q4 == RefreshState.Loading || ((this.f10401x1 && this.f10396v3 && this.f10375m4 && x(this.f10380p0)) || (this.f10363b2 && !this.f10396v3 && x(this.f10380p0) && this.Q4 != RefreshState.Refreshing)))) {
                this.f10364b5 = new j(f11, -this.B4);
            } else if (this.f10361b == 0 && this.M1) {
                this.f10364b5 = new j(f11, 0);
            }
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f10406y2 && (this.V1 || this.W || this.f10380p0);
    }

    public boolean j() {
        int i11 = this.X4 ? 0 : 400;
        int i12 = this.f10369f;
        float f11 = (this.F4 / 2.0f) + 0.5f;
        int i13 = this.f10409z4;
        float f12 = f11 * i13 * 1.0f;
        if (i13 == 0) {
            i13 = 1;
        }
        return k(i11, i12, f12 / i13, false);
    }

    public boolean k(int i11, int i12, float f11, boolean z11) {
        if (this.Q4 != RefreshState.None || !x(this.W)) {
            return false;
        }
        i iVar = new i(f11, i12, z11);
        setViceState(RefreshState.Refreshing);
        if (i11 > 0) {
            this.O4.postDelayed(iVar, i11);
            return true;
        }
        iVar.run();
        return true;
    }

    public boolean l() {
        int i11 = this.X4 ? 0 : 400;
        int i12 = this.f10369f;
        float f11 = (this.F4 / 2.0f) + 0.5f;
        int i13 = this.f10409z4;
        float f12 = f11 * i13 * 1.0f;
        if (i13 == 0) {
            i13 = 1;
        }
        return k(i11, i12, f12 / i13, true);
    }

    public x6.f m() {
        return p(true);
    }

    public x6.f n(int i11) {
        return o(i11, true, false);
    }

    public x6.f o(int i11, boolean z11, boolean z12) {
        int i12 = i11 >> 16;
        int i13 = (i11 << 16) >> 16;
        h hVar = new h(i12, z12, z11);
        if (i13 > 0) {
            this.O4.postDelayed(hVar, i13);
        } else {
            hVar.run();
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        x6.a aVar;
        super.onAttachedToWindow();
        boolean z11 = true;
        this.X4 = true;
        if (!isInEditMode()) {
            x6.a aVar2 = this.K4;
            if (this.L4 != null) {
                if (!this.f10380p0 && this.f10376n4) {
                    z11 = false;
                }
                this.f10380p0 = z11;
            }
            if (this.M4 == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    x6.a aVar3 = this.K4;
                    if ((aVar3 == null || childAt != aVar3.getView()) && ((aVar = this.L4) == null || childAt != aVar.getView())) {
                        this.M4 = new d7.a(childAt);
                    }
                }
            }
            if (this.M4 == null) {
                int iC = c7.b.c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(z6.b.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                d7.a aVar4 = new d7.a(textView);
                this.M4 = aVar4;
                aVar4.getView().setPadding(iC, iC, iC, iC);
            }
            View viewFindViewById = findViewById(this.f10400x);
            View viewFindViewById2 = findViewById(this.f10404y);
            this.M4.e(this.f10391t4);
            this.M4.a(this.f10402x2);
            this.M4.i(this.P4, viewFindViewById, viewFindViewById2);
            if (this.f10361b != 0) {
                C(RefreshState.None);
                x6.b bVar = this.M4;
                this.f10361b = 0;
                bVar.c(0, this.f10408z, this.A);
            }
        }
        int[] iArr = this.Q;
        if (iArr != null) {
            x6.a aVar5 = this.K4;
            if (aVar5 != null) {
                aVar5.setPrimaryColors(iArr);
            }
            x6.a aVar6 = this.L4;
            if (aVar6 != null) {
                aVar6.setPrimaryColors(this.Q);
            }
        }
        x6.b bVar2 = this.M4;
        if (bVar2 != null) {
            super.bringChildToFront(bVar2.getView());
        }
        x6.a aVar7 = this.K4;
        if (aVar7 != null && aVar7.getSpinnerStyle().f93115b) {
            super.bringChildToFront(this.K4.getView());
        }
        x6.a aVar8 = this.L4;
        if (aVar8 == null || !aVar8.getSpinnerStyle().f93115b) {
            return;
        }
        super.bringChildToFront(this.L4.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.X4 = false;
        this.f10376n4 = true;
        this.f10364b5 = null;
        ValueAnimator valueAnimator = this.f10366c5;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f10366c5.removeAllUpdateListeners();
            this.f10366c5.setDuration(0L);
            this.f10366c5.cancel();
            this.f10366c5 = null;
        }
        x6.a aVar = this.K4;
        if (aVar != null && this.Q4 == RefreshState.Refreshing) {
            aVar.k(this, false);
        }
        x6.a aVar2 = this.L4;
        if (aVar2 != null && this.Q4 == RefreshState.Loading) {
            aVar2.k(this, false);
        }
        if (this.f10361b != 0) {
            this.P4.d(0, true);
        }
        RefreshState refreshState = this.Q4;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            C(refreshState2);
        }
        Handler handler = this.O4;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.Y4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = c7.b.e(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = r7
            goto L30
        L24:
            boolean r7 = r9 instanceof x6.a
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = r8
            goto L2f
        L2e:
            r6 = r3
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            d7.a r4 = new d7.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.M4 = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L45
            goto L46
        L45:
            r7 = r2
        L46:
            r1 = r3
            goto L4f
        L48:
            if (r0 != r7) goto L4d
            r1 = r2
            r7 = r8
            goto L4f
        L4d:
            r1 = r2
            r7 = r1
        L4f:
            r4 = r3
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            x6.a r6 = r11.K4
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof x6.d
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof x6.c
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.f10380p0
            if (r6 != 0) goto L78
            boolean r6 = r11.f10376n4
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = r3
            goto L79
        L78:
            r6 = r8
        L79:
            r11.f10380p0 = r6
            boolean r6 = r5 instanceof x6.c
            if (r6 == 0) goto L82
            x6.c r5 = (x6.c) r5
            goto L88
        L82:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.L4 = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof x6.d
            if (r6 == 0) goto L92
            x6.d r5 = (x6.d) r5
            goto L98
        L92:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.K4 = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = super.getChildAt(i15);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(z6.a.srl_tag))) {
                x6.b bVar = this.M4;
                if (bVar != null && bVar.getView() == childAt) {
                    boolean z12 = isInEditMode() && this.f10405y1 && x(this.W) && this.K4 != null;
                    View view = this.M4.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f10358d5;
                    int i16 = marginLayoutParams.leftMargin + paddingLeft;
                    int i17 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i16;
                    int measuredHeight = view.getMeasuredHeight() + i17;
                    if (z12 && y(this.f10381p1, this.K4)) {
                        int i18 = this.f10409z4;
                        i17 += i18;
                        measuredHeight += i18;
                    }
                    view.layout(i16, i17, measuredWidth, measuredHeight);
                }
                x6.a aVar = this.K4;
                if (aVar != null && aVar.getView() == childAt) {
                    boolean z13 = isInEditMode() && this.f10405y1 && x(this.W);
                    View view2 = this.K4.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f10358d5;
                    int i19 = marginLayoutParams2.leftMargin;
                    int i21 = marginLayoutParams2.topMargin + this.D4;
                    int measuredWidth2 = view2.getMeasuredWidth() + i19;
                    int measuredHeight2 = view2.getMeasuredHeight() + i21;
                    if (!z13 && this.K4.getSpinnerStyle() == y6.b.f93108d) {
                        int i22 = this.f10409z4;
                        i21 -= i22;
                        measuredHeight2 -= i22;
                    }
                    view2.layout(i19, i21, measuredWidth2, measuredHeight2);
                }
                x6.a aVar2 = this.L4;
                if (aVar2 != null && aVar2.getView() == childAt) {
                    boolean z14 = isInEditMode() && this.f10405y1 && x(this.f10380p0);
                    View view3 = this.L4.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f10358d5;
                    y6.b spinnerStyle = this.L4.getSpinnerStyle();
                    int i23 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.E4;
                    if (this.f10396v3 && this.f10375m4 && this.f10401x1 && this.M4 != null && this.L4.getSpinnerStyle() == y6.b.f93108d && x(this.f10380p0)) {
                        View view4 = this.M4.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == y6.b.f93112h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.E4;
                    } else {
                        if (z14 || spinnerStyle == y6.b.f93111g || spinnerStyle == y6.b.f93110f) {
                            iMax = this.B4;
                        } else if (spinnerStyle.f93116c && this.f10361b < 0) {
                            iMax = Math.max(x(this.f10380p0) ? -this.f10361b : 0, 0);
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i23, measuredHeight3, view3.getMeasuredWidth() + i23, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f11, float f12, boolean z11) {
        return this.f10403x4.dispatchNestedFling(f11, f12, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f11, float f12) {
        return (this.Y4 && f12 > 0.0f) || T(-f12) || this.f10403x4.dispatchNestedPreFling(f11, f12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i11, int i12, @NonNull int[] iArr) {
        int i13 = this.f10392u4;
        int i14 = 0;
        if (i12 * i13 > 0) {
            if (Math.abs(i12) > Math.abs(this.f10392u4)) {
                int i15 = this.f10392u4;
                this.f10392u4 = 0;
                i14 = i15;
            } else {
                this.f10392u4 -= i12;
                i14 = i12;
            }
            B(this.f10392u4);
        } else if (i12 > 0 && this.Y4) {
            int i16 = i13 - i12;
            this.f10392u4 = i16;
            B(i16);
            i14 = i12;
        }
        this.f10403x4.dispatchNestedPreScroll(i11, i12 - i14, iArr, null);
        iArr[1] = iArr[1] + i14;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i11, int i12, int i13, int i14) {
        a7.i iVar;
        ViewParent parent;
        a7.i iVar2;
        boolean zDispatchNestedScroll = this.f10403x4.dispatchNestedScroll(i11, i12, i13, i14, this.f10399w4);
        int i15 = i14 + this.f10399w4[1];
        if ((i15 < 0 && ((this.W || this.V1) && (this.f10392u4 != 0 || (iVar2 = this.f10391t4) == null || iVar2.b(this.M4.getView())))) || (i15 > 0 && ((this.f10380p0 || this.V1) && (this.f10392u4 != 0 || (iVar = this.f10391t4) == null || iVar.a(this.M4.getView()))))) {
            RefreshState refreshState = this.R4;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.P4.f(i15 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!zDispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i16 = this.f10392u4 - i15;
            this.f10392u4 = i16;
            B(i16);
        }
        if (!this.Y4 || i12 >= 0) {
            return;
        }
        this.Y4 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i11) {
        this.f10407y4.onNestedScrollAccepted(view, view2, i11);
        this.f10403x4.startNestedScroll(i11 & 2);
        this.f10392u4 = this.f10361b;
        this.f10397v4 = true;
        w(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i11) {
        return (isEnabled() && isNestedScrollingEnabled() && (i11 & 2) != 0) && (this.V1 || this.W || this.f10380p0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.f10407y4.onStopNestedScroll(view);
        this.f10397v4 = false;
        this.f10392u4 = 0;
        D();
        this.f10403x4.stopNestedScroll();
    }

    public x6.f p(boolean z11) {
        return o(z11 ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.S4))), 300) << 16 : 0, z11, false);
    }

    public x6.f q() {
        return o(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.S4))), 300) << 16, true, true);
    }

    public x6.f r() {
        return u(true);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        if (ViewCompat.isNestedScrollingEnabled(this.M4.f())) {
            this.f10398w = z11;
            super.requestDisallowInterceptTouchEvent(z11);
        }
    }

    public x6.f s(int i11) {
        return t(i11, true, Boolean.FALSE);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        this.f10406y2 = z11;
        this.f10403x4.setNestedScrollingEnabled(z11);
    }

    protected void setStateDirectLoading(boolean z11) {
        RefreshState refreshState = this.Q4;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.S4 = System.currentTimeMillis();
            this.Y4 = true;
            C(refreshState2);
            a7.e eVar = this.f10388r4;
            if (eVar != null) {
                if (z11) {
                    eVar.n(this);
                }
            } else if (this.f10390s4 == null) {
                n(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
            }
            x6.a aVar = this.L4;
            if (aVar != null) {
                int i11 = this.B4;
                aVar.f(this, i11, (int) (this.G4 * i11));
            }
            a7.f fVar = this.f10390s4;
            if (fVar == null || !(this.L4 instanceof x6.c)) {
                return;
            }
            if (z11) {
                fVar.n(this);
            }
            a7.f fVar2 = this.f10390s4;
            x6.c cVar = (x6.c) this.L4;
            int i12 = this.B4;
            fVar2.l(cVar, i12, (int) (this.G4 * i12));
        }
    }

    protected void setStateLoading(boolean z11) {
        b bVar = new b(z11);
        C(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorA = this.P4.a(-this.B4);
        if (valueAnimatorA != null) {
            valueAnimatorA.addListener(bVar);
        }
        x6.a aVar = this.L4;
        if (aVar != null) {
            int i11 = this.B4;
            aVar.g(this, i11, (int) (this.G4 * i11));
        }
        a7.f fVar = this.f10390s4;
        if (fVar != null) {
            x6.a aVar2 = this.L4;
            if (aVar2 instanceof x6.c) {
                int i12 = this.B4;
                fVar.b((x6.c) aVar2, i12, (int) (this.G4 * i12));
            }
        }
        if (valueAnimatorA == null) {
            bVar.onAnimationEnd(null);
        }
    }

    protected void setStateRefreshing(boolean z11) {
        c cVar = new c(z11);
        C(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorA = this.P4.a(this.f10409z4);
        if (valueAnimatorA != null) {
            valueAnimatorA.addListener(cVar);
        }
        x6.a aVar = this.K4;
        if (aVar != null) {
            int i11 = this.f10409z4;
            aVar.g(this, i11, (int) (this.F4 * i11));
        }
        a7.f fVar = this.f10390s4;
        if (fVar != null) {
            x6.a aVar2 = this.K4;
            if (aVar2 instanceof x6.d) {
                int i12 = this.f10409z4;
                fVar.m((x6.d) aVar2, i12, (int) (this.F4 * i12));
            }
        }
        if (valueAnimatorA == null) {
            cVar.onAnimationEnd(null);
        }
    }

    protected void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.Q4;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            C(RefreshState.None);
        }
        if (this.R4 != refreshState) {
            this.R4 = refreshState;
        }
    }

    public x6.f t(int i11, boolean z11, Boolean bool) {
        int i12 = i11 >> 16;
        int i13 = (i11 << 16) >> 16;
        g gVar = new g(i12, bool, z11);
        if (i13 > 0) {
            this.O4.postDelayed(gVar, i13);
        } else {
            gVar.run();
        }
        return this;
    }

    public x6.f u(boolean z11) {
        return z11 ? t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.S4))), 300) << 16, true, Boolean.FALSE) : t(0, false, null);
    }

    public x6.f v() {
        return t(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.S4))), 300) << 16, true, Boolean.TRUE);
    }

    protected boolean w(int i11) {
        if (i11 == 0) {
            if (this.f10366c5 != null) {
                RefreshState refreshState = this.Q4;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.P4.f(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.P4.f(RefreshState.PullUpToLoad);
                }
                this.f10366c5.setDuration(0L);
                this.f10366c5.cancel();
                this.f10366c5 = null;
            }
            this.f10364b5 = null;
        }
        return this.f10366c5 != null;
    }

    protected boolean x(boolean z11) {
        return z11 && !this.f10373i2;
    }

    protected boolean y(boolean z11, @Nullable x6.a aVar) {
        return z11 || this.f10373i2 || aVar == null || aVar.getSpinnerStyle() == y6.b.f93110f;
    }

    public boolean z() {
        return this.Q4 == RefreshState.Loading;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10368e = 300;
        this.f10369f = 300;
        this.f10385q = 0.5f;
        this.f10387r = 'n';
        this.f10400x = -1;
        this.f10404y = -1;
        this.f10408z = -1;
        this.A = -1;
        this.W = true;
        this.f10380p0 = false;
        this.f10362b1 = true;
        this.f10372i1 = true;
        this.f10381p1 = true;
        this.f10394v1 = true;
        this.f10401x1 = false;
        this.f10405y1 = true;
        this.M1 = true;
        this.V1 = false;
        this.f10363b2 = true;
        this.f10373i2 = false;
        this.f10382p2 = true;
        this.f10395v2 = true;
        this.f10402x2 = true;
        this.f10406y2 = true;
        this.V2 = false;
        this.f10383p3 = false;
        this.f10396v3 = false;
        this.f10375m4 = false;
        this.f10376n4 = false;
        this.f10378o4 = false;
        this.f10384p4 = false;
        this.f10399w4 = new int[2];
        this.f10403x4 = new NestedScrollingChildHelper(this);
        this.f10407y4 = new NestedScrollingParentHelper(this);
        y6.a aVar = y6.a.f93093c;
        this.A4 = aVar;
        this.C4 = aVar;
        this.F4 = 2.5f;
        this.G4 = 2.5f;
        this.H4 = 1.0f;
        this.I4 = 1.0f;
        this.J4 = 0.16666667f;
        this.P4 = new l();
        RefreshState refreshState = RefreshState.None;
        this.Q4 = refreshState;
        this.R4 = refreshState;
        this.S4 = 0L;
        this.T4 = 0;
        this.U4 = 0;
        this.Y4 = false;
        this.Z4 = false;
        this.f10360a5 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.O4 = new Handler(Looper.getMainLooper());
        this.L = new Scroller(context);
        this.M = VelocityTracker.obtain();
        this.f10370g = context.getResources().getDisplayMetrics().heightPixels;
        this.P = new c7.b(c7.b.f1705b);
        this.f10359a = viewConfiguration.getScaledTouchSlop();
        this.B = viewConfiguration.getScaledMinimumFlingVelocity();
        this.H = viewConfiguration.getScaledMaximumFlingVelocity();
        this.B4 = c7.b.c(60.0f);
        this.f10409z4 = c7.b.c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6.c.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(z6.c.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(z6.c.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        this.f10385q = typedArrayObtainStyledAttributes.getFloat(z6.c.SmartRefreshLayout_srlDragRate, this.f10385q);
        this.F4 = typedArrayObtainStyledAttributes.getFloat(z6.c.SmartRefreshLayout_srlHeaderMaxDragRate, this.F4);
        this.G4 = typedArrayObtainStyledAttributes.getFloat(z6.c.SmartRefreshLayout_srlFooterMaxDragRate, this.G4);
        this.H4 = typedArrayObtainStyledAttributes.getFloat(z6.c.SmartRefreshLayout_srlHeaderTriggerRate, this.H4);
        this.I4 = typedArrayObtainStyledAttributes.getFloat(z6.c.SmartRefreshLayout_srlFooterTriggerRate, this.I4);
        this.W = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableRefresh, this.W);
        this.f10369f = typedArrayObtainStyledAttributes.getInt(z6.c.SmartRefreshLayout_srlReboundDuration, this.f10369f);
        int i11 = z6.c.SmartRefreshLayout_srlEnableLoadMore;
        this.f10380p0 = typedArrayObtainStyledAttributes.getBoolean(i11, this.f10380p0);
        int i12 = z6.c.SmartRefreshLayout_srlHeaderHeight;
        this.f10409z4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i12, this.f10409z4);
        int i13 = z6.c.SmartRefreshLayout_srlFooterHeight;
        this.B4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i13, this.B4);
        this.D4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(z6.c.SmartRefreshLayout_srlHeaderInsetStart, this.D4);
        this.E4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(z6.c.SmartRefreshLayout_srlFooterInsetStart, this.E4);
        this.V2 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlDisableContentWhenRefresh, this.V2);
        this.f10383p3 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlDisableContentWhenLoading, this.f10383p3);
        int i14 = z6.c.SmartRefreshLayout_srlEnableHeaderTranslationContent;
        this.f10381p1 = typedArrayObtainStyledAttributes.getBoolean(i14, this.f10381p1);
        int i15 = z6.c.SmartRefreshLayout_srlEnableFooterTranslationContent;
        this.f10394v1 = typedArrayObtainStyledAttributes.getBoolean(i15, this.f10394v1);
        this.f10405y1 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f10405y1);
        this.f10363b2 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableAutoLoadMore, this.f10363b2);
        this.M1 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableOverScrollBounce, this.M1);
        this.f10373i2 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnablePureScrollMode, this.f10373i2);
        this.f10382p2 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f10382p2);
        this.f10395v2 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f10395v2);
        this.f10402x2 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f10402x2);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f10401x1);
        this.f10401x1 = z11;
        this.f10401x1 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z11);
        this.f10362b1 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f10362b1);
        this.f10372i1 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f10372i1);
        this.V1 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableOverScrollDrag, this.V1);
        this.f10400x = typedArrayObtainStyledAttributes.getResourceId(z6.c.SmartRefreshLayout_srlFixedHeaderViewId, this.f10400x);
        this.f10404y = typedArrayObtainStyledAttributes.getResourceId(z6.c.SmartRefreshLayout_srlFixedFooterViewId, this.f10404y);
        this.f10408z = typedArrayObtainStyledAttributes.getResourceId(z6.c.SmartRefreshLayout_srlHeaderTranslationViewId, this.f10408z);
        this.A = typedArrayObtainStyledAttributes.getResourceId(z6.c.SmartRefreshLayout_srlFooterTranslationViewId, this.A);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(z6.c.SmartRefreshLayout_srlEnableNestedScrolling, this.f10406y2);
        this.f10406y2 = z12;
        this.f10403x4.setNestedScrollingEnabled(z12);
        this.f10376n4 = this.f10376n4 || typedArrayObtainStyledAttributes.hasValue(i11);
        this.f10378o4 = this.f10378o4 || typedArrayObtainStyledAttributes.hasValue(i14);
        this.f10384p4 = this.f10384p4 || typedArrayObtainStyledAttributes.hasValue(i15);
        this.A4 = typedArrayObtainStyledAttributes.hasValue(i12) ? y6.a.f93099i : this.A4;
        this.C4 = typedArrayObtainStyledAttributes.hasValue(i13) ? y6.a.f93099i : this.C4;
        int color = typedArrayObtainStyledAttributes.getColor(z6.c.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(z6.c.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.Q = new int[]{color2, color};
            } else {
                this.Q = new int[]{color2};
            }
        } else if (color != 0) {
            this.Q = new int[]{0, color};
        }
        if (this.f10373i2 && !this.f10376n4 && !this.f10380p0) {
            this.f10380p0 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public y6.b f10411b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10410a = 0;
            this.f10411b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6.c.SmartRefreshLayout_Layout);
            this.f10410a = typedArrayObtainStyledAttributes.getColor(z6.c.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f10410a);
            int i11 = z6.c.SmartRefreshLayout_Layout_layout_srlSpinnerStyle;
            if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                this.f10411b = y6.b.f93113i[typedArrayObtainStyledAttributes.getInt(i11, y6.b.f93108d.f93114a)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i11, int i12) {
            super(i11, i12);
            this.f10410a = 0;
            this.f10411b = null;
        }
    }

    public static void setDefaultRefreshFooterCreator(@NonNull a7.b bVar) {
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull a7.c cVar) {
    }

    public static void setDefaultRefreshInitializer(@NonNull a7.d dVar) {
    }

    @Override // x6.f
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }
}
