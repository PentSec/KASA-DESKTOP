package com.tplink.hellotp.ui.seekbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.hellotp.util.a0;
import java.math.BigDecimal;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class TPBubbleSeekBar extends View {
    private int A;
    private boolean A4;
    private int B;
    private float B4;
    float C4;
    private boolean H;
    private int I;
    private int L;
    private boolean M;
    private int M1;
    private boolean P;
    private boolean Q;
    private float V1;
    private boolean V2;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f22691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22692b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f22693b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private float f22694b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f22695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22699g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22700i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f22701i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private float f22702i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22703k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f22704m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private k f22705n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22706o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private float f22707o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22708p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private long f22709p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f22710p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private float f22711p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private SparseArray<String> f22712p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private float f22713p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22714q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private Paint f22715q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22716r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private Rect f22717r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22718s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private WindowManager f22719s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private i f22720t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private int f22721u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22722v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f22723v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private float f22724v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private float f22725v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private float f22726v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22727w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private float f22728w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22729x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f22730x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f22731x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private float f22732x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22733y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f22734y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f22735y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private WindowManager.LayoutParams f22736y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22737z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private int[] f22738z4;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPBubbleSeekBar.this.requestLayout();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPBubbleSeekBar.this.A4 = false;
            TPBubbleSeekBar.this.z();
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            TPBubbleSeekBar.this.f22731x2 = false;
            TPBubbleSeekBar.this.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPBubbleSeekBar.this.f22731x2 = false;
            TPBubbleSeekBar.this.invalidate();
        }
    }

    class d implements Runnable {

        class a extends AnimatorListenerAdapter {
            a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (!TPBubbleSeekBar.this.f22693b1) {
                    TPBubbleSeekBar.this.G();
                }
                TPBubbleSeekBar.this.f22731x2 = false;
                TPBubbleSeekBar.this.invalidate();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!TPBubbleSeekBar.this.f22693b1) {
                    TPBubbleSeekBar.this.G();
                }
                TPBubbleSeekBar.this.f22731x2 = false;
                TPBubbleSeekBar.this.invalidate();
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPBubbleSeekBar.this.f22720t4.animate().alpha(TPBubbleSeekBar.this.f22693b1 ? 1.0f : 0.0f).setDuration(TPBubbleSeekBar.this.f22709p0).setListener(new a()).start();
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TPBubbleSeekBar.this.f22702i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TPBubbleSeekBar tPBubbleSeekBar = TPBubbleSeekBar.this;
            tPBubbleSeekBar.f22695c = tPBubbleSeekBar.C();
            if (TPBubbleSeekBar.this.f22710p1 || TPBubbleSeekBar.this.f22720t4.getParent() == null) {
                TPBubbleSeekBar.this.M();
            } else {
                TPBubbleSeekBar tPBubbleSeekBar2 = TPBubbleSeekBar.this;
                tPBubbleSeekBar2.f22732x4 = tPBubbleSeekBar2.B();
                TPBubbleSeekBar.this.f22736y4.x = (int) (TPBubbleSeekBar.this.f22732x4 + 0.5f);
                TPBubbleSeekBar.this.f22719s4.updateViewLayout(TPBubbleSeekBar.this.f22720t4, TPBubbleSeekBar.this.f22736y4);
                TPBubbleSeekBar.this.f22720t4.a(TPBubbleSeekBar.this.M ? String.valueOf(TPBubbleSeekBar.this.getProgressFloat()) : String.valueOf(TPBubbleSeekBar.this.getProgress()));
            }
            TPBubbleSeekBar.this.invalidate();
            if (TPBubbleSeekBar.this.f22705n4 != null) {
                k kVar = TPBubbleSeekBar.this.f22705n4;
                TPBubbleSeekBar tPBubbleSeekBar3 = TPBubbleSeekBar.this;
                kVar.f(tPBubbleSeekBar3, tPBubbleSeekBar3.getProgress(), TPBubbleSeekBar.this.getProgressFloat(), true);
            }
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (!TPBubbleSeekBar.this.f22710p1 && !TPBubbleSeekBar.this.f22693b1) {
                TPBubbleSeekBar.this.G();
            }
            TPBubbleSeekBar tPBubbleSeekBar = TPBubbleSeekBar.this;
            tPBubbleSeekBar.f22695c = tPBubbleSeekBar.C();
            TPBubbleSeekBar.this.f22731x2 = false;
            TPBubbleSeekBar.this.A4 = true;
            TPBubbleSeekBar.this.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!TPBubbleSeekBar.this.f22710p1 && !TPBubbleSeekBar.this.f22693b1) {
                TPBubbleSeekBar.this.G();
            }
            TPBubbleSeekBar tPBubbleSeekBar = TPBubbleSeekBar.this;
            tPBubbleSeekBar.f22695c = tPBubbleSeekBar.C();
            TPBubbleSeekBar.this.f22731x2 = false;
            TPBubbleSeekBar.this.A4 = true;
            TPBubbleSeekBar.this.invalidate();
            if (TPBubbleSeekBar.this.f22705n4 != null) {
                k kVar = TPBubbleSeekBar.this.f22705n4;
                TPBubbleSeekBar tPBubbleSeekBar2 = TPBubbleSeekBar.this;
                kVar.B(tPBubbleSeekBar2, tPBubbleSeekBar2.getProgress(), TPBubbleSeekBar.this.getProgressFloat(), true);
            }
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TPBubbleSeekBar.this.f22719s4.addView(TPBubbleSeekBar.this.f22720t4, TPBubbleSeekBar.this.f22736y4);
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPBubbleSeekBar.this.N();
            TPBubbleSeekBar.this.V2 = true;
        }
    }

    private class i extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Paint f22748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Path f22749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RectF f22750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Rect f22751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f22752e;

        i(TPBubbleSeekBar tPBubbleSeekBar, Context context) {
            this(tPBubbleSeekBar, context, null);
        }

        void a(String str) {
            if (str == null || this.f22752e.equals(str)) {
                return;
            }
            this.f22752e = str;
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.f22749b.reset();
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() - (TPBubbleSeekBar.this.f22721u4 / 3.0f);
            this.f22749b.moveTo(measuredWidth, measuredHeight);
            float measuredWidth2 = (float) (((double) (getMeasuredWidth() / 2.0f)) - ((Math.sqrt(3.0d) / 2.0d) * ((double) TPBubbleSeekBar.this.f22721u4)));
            float f11 = TPBubbleSeekBar.this.f22721u4 * 1.5f;
            this.f22749b.quadTo(measuredWidth2 - a0.e(2), f11 - a0.e(2), measuredWidth2, f11);
            this.f22749b.arcTo(this.f22750c, 150.0f, 240.0f);
            this.f22749b.quadTo(((float) (((double) (getMeasuredWidth() / 2.0f)) + ((Math.sqrt(3.0d) / 2.0d) * ((double) TPBubbleSeekBar.this.f22721u4)))) + a0.e(2), f11 - a0.e(2), measuredWidth, measuredHeight);
            this.f22749b.close();
            this.f22748a.setColor(TPBubbleSeekBar.this.f22730x1);
            canvas.drawPath(this.f22749b, this.f22748a);
            this.f22748a.setTextSize(TPBubbleSeekBar.this.f22734y1);
            this.f22748a.setColor(TPBubbleSeekBar.this.M1);
            Paint paint = this.f22748a;
            String str = this.f22752e;
            paint.getTextBounds(str, 0, str.length(), this.f22751d);
            Paint.FontMetrics fontMetrics = this.f22748a.getFontMetrics();
            float f12 = TPBubbleSeekBar.this.f22721u4;
            float f13 = fontMetrics.descent;
            canvas.drawText(this.f22752e, getMeasuredWidth() / 2.0f, (f12 + ((f13 - fontMetrics.ascent) / 2.0f)) - f13, this.f22748a);
        }

        @Override // android.view.View
        protected void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            setMeasuredDimension(TPBubbleSeekBar.this.f22721u4 * 3, TPBubbleSeekBar.this.f22721u4 * 3);
            this.f22750c.set((getMeasuredWidth() / 2.0f) - TPBubbleSeekBar.this.f22721u4, 0.0f, (getMeasuredWidth() / 2.0f) + TPBubbleSeekBar.this.f22721u4, TPBubbleSeekBar.this.f22721u4 * 2);
        }

        i(TPBubbleSeekBar tPBubbleSeekBar, Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        i(Context context, AttributeSet attributeSet, int i11) {
            super(context, attributeSet, i11);
            this.f22752e = "";
            Paint paint = new Paint();
            this.f22748a = paint;
            paint.setAntiAlias(true);
            this.f22748a.setTextAlign(Paint.Align.CENTER);
            this.f22749b = new Path();
            this.f22750c = new RectF();
            this.f22751d = new Rect();
        }
    }

    public interface j {
        @NonNull
        SparseArray<String> a(int i11, @NonNull SparseArray<String> sparseArray);
    }

    public interface k {
        void B(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11, boolean z11);

        void f(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11, boolean z11);

        void x(TPBubbleSeekBar tPBubbleSeekBar, int i11, float f11);
    }

    public TPBubbleSeekBar(Context context) {
        this(context, null);
    }

    private float A(float f11) {
        float f12 = this.f22707o4;
        if (f11 <= f12) {
            return f12;
        }
        float f13 = this.f22713p4;
        if (f11 >= f13) {
            return f13;
        }
        float f14 = 0.0f;
        int i11 = 0;
        while (i11 <= this.f22718s) {
            float f15 = this.f22724v2;
            f14 = (i11 * f15) + this.f22707o4;
            if (f14 <= f11 && f11 - f14 <= f15) {
                break;
            }
            i11++;
        }
        float f16 = f11 - f14;
        float f17 = this.f22724v2;
        return f16 <= f17 / 2.0f ? f14 : ((i11 + 1) * f17) + this.f22707o4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float B() {
        return this.f22723v1 ? this.f22726v4 - ((this.f22711p2 * (this.f22695c - this.f22691a)) / this.V1) : this.f22726v4 + ((this.f22711p2 * (this.f22695c - this.f22691a)) / this.V1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float C() {
        float f11;
        float f12;
        if (this.f22723v1) {
            f11 = ((this.f22713p4 - this.f22702i2) * this.V1) / this.f22711p2;
            f12 = this.f22691a;
        } else {
            f11 = ((this.f22702i2 - this.f22707o4) * this.V1) / this.f22711p2;
            f12 = this.f22691a;
        }
        return f11 + f12;
    }

    private void D() {
        String strE;
        String strE2;
        this.f22715q4.setTextSize(this.f22734y1);
        if (this.M) {
            strE = E(this.f22723v1 ? this.f22692b : this.f22691a);
        } else {
            strE = this.f22723v1 ? this.f22696d ? E(this.f22692b) : String.valueOf((int) this.f22692b) : this.f22696d ? E(this.f22691a) : String.valueOf((int) this.f22691a);
        }
        this.f22715q4.getTextBounds(strE, 0, strE.length(), this.f22717r4);
        int iWidth = (this.f22717r4.width() + (this.f22735y2 * 2)) >> 1;
        if (this.M) {
            strE2 = E(this.f22723v1 ? this.f22691a : this.f22692b);
        } else {
            strE2 = this.f22723v1 ? this.f22696d ? E(this.f22691a) : String.valueOf((int) this.f22691a) : this.f22696d ? E(this.f22692b) : String.valueOf((int) this.f22692b);
        }
        this.f22715q4.getTextBounds(strE2, 0, strE2.length(), this.f22717r4);
        int iWidth2 = (this.f22717r4.width() + (this.f22735y2 * 2)) >> 1;
        int iE = a0.e(14);
        this.f22721u4 = iE;
        this.f22721u4 = Math.max(iE, Math.max(iWidth, iWidth2)) + this.f22735y2;
    }

    private String E(float f11) {
        return String.valueOf(F(f11));
    }

    private float F(float f11) {
        return BigDecimal.valueOf(f11).setScale(1, 4).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        i iVar = this.f22720t4;
        if (iVar == null) {
            return;
        }
        iVar.setVisibility(8);
        if (this.f22720t4.getParent() != null) {
            this.f22719s4.removeViewImmediate(this.f22720t4);
        }
    }

    private void H() {
        if (this.f22691a == this.f22692b) {
            this.f22691a = 0.0f;
            this.f22692b = 100.0f;
        }
        float f11 = this.f22691a;
        float f12 = this.f22692b;
        if (f11 > f12) {
            this.f22692b = f11;
            this.f22691a = f12;
        }
        float f13 = this.f22695c;
        float f14 = this.f22691a;
        if (f13 < f14) {
            this.f22695c = f14;
        }
        float f15 = this.f22695c;
        float f16 = this.f22692b;
        if (f15 > f16) {
            this.f22695c = f16;
        }
        int i11 = this.f22698f;
        int i12 = this.f22697e;
        if (i11 < i12) {
            this.f22698f = i12 + a0.e(2);
        }
        int i13 = this.f22699g;
        int i14 = this.f22698f;
        if (i13 <= i14) {
            this.f22699g = i14 + a0.e(2);
        }
        int i15 = this.f22700i;
        int i16 = this.f22698f;
        if (i15 <= i16) {
            this.f22700i = i16 * 2;
        }
        if (this.f22718s <= 0) {
            this.f22718s = 10;
        }
        float f17 = this.f22692b - this.f22691a;
        this.V1 = f17;
        float f18 = f17 / this.f22718s;
        this.f22694b2 = f18;
        if (f18 < 1.0f) {
            this.f22696d = true;
        }
        if (this.f22696d) {
            this.M = true;
        }
        int i17 = this.A;
        if (i17 != -1) {
            this.f22729x = true;
        }
        if (this.f22729x) {
            if (i17 == -1) {
                this.A = 0;
            }
            if (this.A == 2) {
                this.f22722v = true;
            }
        }
        if (this.B < 1) {
            this.B = 1;
        }
        I();
        if (this.Q) {
            this.W = false;
            this.f22727w = false;
        }
        if (this.f22727w && !this.f22722v) {
            this.f22727w = false;
        }
        if (this.W) {
            float f19 = this.f22691a;
            this.B4 = f19;
            if (this.f22695c != f19) {
                this.B4 = this.f22694b2;
            }
            this.f22722v = true;
            this.f22727w = true;
        }
        if (this.f22710p1) {
            this.f22693b1 = false;
        }
        if (this.f22693b1) {
            setProgress(this.f22695c);
        }
        this.I = (this.f22696d || this.W || (this.f22729x && this.A == 2)) ? this.f22733y : this.I;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004e A[PHI: r5
  0x004e: PHI (r5v3 float) = (r5v2 float), (r5v2 float), (r5v2 float), (r5v7 float) binds: [B:26:0x0049, B:27:0x004b, B:19:0x002e, B:25:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void I() {
        /*
            r8 = this;
            int r0 = r8.A
            r1 = 0
            r2 = 1
            r3 = 2
            if (r0 != r3) goto L9
            r0 = r2
            goto La
        L9:
            r0 = r1
        La:
            int r4 = r8.B
            if (r4 <= r2) goto L14
            int r4 = r8.f22718s
            int r4 = r4 % r3
            if (r4 != 0) goto L14
            goto L15
        L14:
            r2 = r1
        L15:
            int r3 = r8.f22718s
            if (r1 > r3) goto L71
            boolean r4 = r8.f22723v1
            if (r4 == 0) goto L25
            float r5 = r8.f22692b
            float r6 = r8.f22694b2
            float r7 = (float) r1
            float r6 = r6 * r7
            float r5 = r5 - r6
            goto L2c
        L25:
            float r5 = r8.f22691a
            float r6 = r8.f22694b2
            float r7 = (float) r1
            float r6 = r6 * r7
            float r5 = r5 + r6
        L2c:
            if (r0 == 0) goto L49
            if (r2 == 0) goto L4e
            int r3 = r8.B
            int r3 = r1 % r3
            if (r3 != 0) goto L6e
            if (r4 == 0) goto L40
            float r3 = r8.f22692b
            float r4 = r8.f22694b2
            float r5 = (float) r1
            float r4 = r4 * r5
            float r3 = r3 - r4
            goto L47
        L40:
            float r3 = r8.f22691a
            float r4 = r8.f22694b2
            float r5 = (float) r1
            float r4 = r4 * r5
            float r3 = r3 + r4
        L47:
            r5 = r3
            goto L4e
        L49:
            if (r1 == 0) goto L4e
            if (r1 == r3) goto L4e
            goto L6e
        L4e:
            android.util.SparseArray<java.lang.String> r3 = r8.f22712p3
            boolean r4 = r8.f22696d
            if (r4 == 0) goto L59
            java.lang.String r4 = r8.E(r5)
            goto L6b
        L59:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = (int) r5
            r4.append(r5)
            java.lang.String r5 = ""
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L6b:
            r3.put(r1, r4)
        L6e:
            int r1 = r1 + 1
            goto L15
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.I():void");
    }

    private boolean J(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float f11 = (this.f22711p2 / this.V1) * (this.f22695c - this.f22691a);
        float f12 = this.f22723v1 ? this.f22713p4 - f11 : this.f22707o4 + f11;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        return ((motionEvent.getX() - f12) * (motionEvent.getX() - f12)) + ((motionEvent.getY() - measuredHeight) * (motionEvent.getY() - measuredHeight)) <= (this.f22707o4 + ((float) a0.e(8))) * (this.f22707o4 + ((float) a0.e(8)));
    }

    private boolean K(MotionEvent motionEvent) {
        return isEnabled() && motionEvent.getX() >= ((float) getPaddingLeft()) && motionEvent.getX() <= ((float) (getMeasuredWidth() - getPaddingRight())) && motionEvent.getY() >= ((float) getPaddingTop()) && motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    private void L() {
        Window window;
        getLocationOnScreen(this.f22738z4);
        Object parent = getParent();
        if (parent != null && (parent instanceof View)) {
            View view = (View) parent;
            if (view.getMeasuredWidth() > 0) {
                int[] iArr = this.f22738z4;
                iArr[0] = iArr[0] % view.getMeasuredWidth();
            }
        }
        if (this.f22723v1) {
            this.f22726v4 = (this.f22738z4[0] + this.f22713p4) - (this.f22720t4.getMeasuredWidth() / 2.0f);
        } else {
            this.f22726v4 = (this.f22738z4[0] + this.f22707o4) - (this.f22720t4.getMeasuredWidth() / 2.0f);
        }
        this.f22732x4 = B();
        float measuredHeight = this.f22738z4[1] - this.f22720t4.getMeasuredHeight();
        this.f22728w4 = measuredHeight;
        this.f22728w4 = measuredHeight - (a0.e(24) - this.f22700i);
        Context context = getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (window.getAttributes().flags & 1024) == 0) {
            return;
        }
        Resources system = Resources.getSystem();
        this.f22728w4 += system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float M() {
        float f11 = this.f22695c;
        if (!this.W || !this.f22704m4) {
            return f11;
        }
        float f12 = this.f22694b2 / 2.0f;
        if (this.P) {
            if (f11 == this.f22691a || f11 == this.f22692b) {
                return f11;
            }
            for (int i11 = 0; i11 <= this.f22718s; i11++) {
                float f13 = this.f22694b2;
                float f14 = i11 * f13;
                if (f14 < f11 && f14 + f13 >= f11) {
                    return f12 + f14 > f11 ? f14 : f14 + f13;
                }
            }
        }
        float f15 = this.B4;
        if (f11 >= f15) {
            if (f11 < f12 + f15) {
                return f15;
            }
            float f16 = f15 + this.f22694b2;
            this.B4 = f16;
            return f16;
        }
        if (f11 >= f15 - f12) {
            return f15;
        }
        float f17 = f15 - this.f22694b2;
        this.B4 = f17;
        return f17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        i iVar = this.f22720t4;
        if (iVar == null || iVar.getParent() != null) {
            return;
        }
        L();
        WindowManager.LayoutParams layoutParams = this.f22736y4;
        layoutParams.x = (int) (this.f22732x4 + 0.5f);
        layoutParams.y = (int) (this.f22728w4 + 0.5f);
        this.f22720t4.setAlpha(0.0f);
        this.f22720t4.setVisibility(0);
        this.f22720t4.animate().alpha(1.0f).setDuration(this.P ? 0L : this.f22709p0).setListener(new g()).start();
        this.f22720t4.a(this.M ? String.valueOf(getProgressFloat()) : String.valueOf(getProgress()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        ValueAnimator valueAnimatorOfFloat;
        float f11 = 0.0f;
        int i11 = 0;
        while (i11 <= this.f22718s) {
            float f12 = this.f22724v2;
            f11 = (i11 * f12) + this.f22707o4;
            float f13 = this.f22702i2;
            if (f11 <= f13 && f13 - f11 <= f12) {
                break;
            } else {
                i11++;
            }
        }
        boolean z11 = BigDecimal.valueOf((double) this.f22702i2).setScale(1, 4).floatValue() == f11;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z11) {
            valueAnimatorOfFloat = null;
        } else {
            float f14 = this.f22702i2;
            float f15 = f14 - f11;
            float f16 = this.f22724v2;
            valueAnimatorOfFloat = f15 <= f16 / 2.0f ? ValueAnimator.ofFloat(f14, f11) : ValueAnimator.ofFloat(f14, ((i11 + 1) * f16) + this.f22707o4);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new e());
        }
        if (!this.f22710p1) {
            i iVar = this.f22720t4;
            Property property = View.ALPHA;
            float[] fArr = new float[1];
            fArr[0] = this.f22693b1 ? 1.0f : 0.0f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(iVar, (Property<i, Float>) property, fArr);
            if (z11) {
                animatorSet.setDuration(this.f22709p0).play(objectAnimatorOfFloat);
            } else {
                animatorSet.setDuration(this.f22709p0).playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
            }
        } else if (!z11) {
            animatorSet.setDuration(this.f22709p0).playTogether(valueAnimatorOfFloat);
        }
        animatorSet.addListener(new f());
        animatorSet.start();
    }

    public float getMax() {
        return this.f22692b;
    }

    public float getMin() {
        return this.f22691a;
    }

    public k getOnProgressChangedListener() {
        return this.f22705n4;
    }

    public int getProgress() {
        return Math.round(M());
    }

    public float getProgressFloat() {
        return F(M());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        G();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0258  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f22710p1) {
            return;
        }
        L();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int iMax = this.f22700i * 2;
        if (this.H) {
            this.f22715q4.setTextSize(this.I);
            this.f22715q4.getTextBounds("j", 0, 1, this.f22717r4);
            iMax += this.f22717r4.height();
        }
        if (this.f22729x && this.A >= 1) {
            this.f22715q4.setTextSize(this.f22733y);
            this.f22715q4.getTextBounds("j", 0, 1, this.f22717r4);
            iMax = Math.max(iMax, (this.f22700i * 2) + this.f22717r4.height());
        }
        setMeasuredDimension(View.resolveSize(a0.e(180), i11), iMax + (this.f22735y2 * 2));
        this.f22707o4 = getPaddingLeft() + this.f22700i;
        this.f22713p4 = (getMeasuredWidth() - getPaddingRight()) - this.f22700i;
        if (this.f22729x) {
            this.f22715q4.setTextSize(this.f22733y);
            int i13 = this.A;
            if (i13 == 0) {
                String str = this.f22712p3.get(0);
                this.f22715q4.getTextBounds(str, 0, str.length(), this.f22717r4);
                this.f22707o4 += this.f22717r4.width() + this.f22735y2;
                String str2 = this.f22712p3.get(this.f22718s);
                this.f22715q4.getTextBounds(str2, 0, str2.length(), this.f22717r4);
                this.f22713p4 -= this.f22717r4.width() + this.f22735y2;
            } else if (i13 >= 1) {
                String str3 = this.f22712p3.get(0);
                this.f22715q4.getTextBounds(str3, 0, str3.length(), this.f22717r4);
                this.f22707o4 = getPaddingLeft() + Math.max(this.f22700i, this.f22717r4.width() / 2.0f) + this.f22735y2;
                String str4 = this.f22712p3.get(this.f22718s);
                this.f22715q4.getTextBounds(str4, 0, str4.length(), this.f22717r4);
                this.f22713p4 = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.f22700i, this.f22717r4.width() / 2.0f)) - this.f22735y2;
            }
        } else if (this.H && this.A == -1) {
            this.f22715q4.setTextSize(this.I);
            String str5 = this.f22712p3.get(0);
            this.f22715q4.getTextBounds(str5, 0, str5.length(), this.f22717r4);
            this.f22707o4 = getPaddingLeft() + Math.max(this.f22700i, this.f22717r4.width() / 2.0f) + this.f22735y2;
            String str6 = this.f22712p3.get(this.f22718s);
            this.f22715q4.getTextBounds(str6, 0, str6.length(), this.f22717r4);
            this.f22713p4 = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.f22700i, this.f22717r4.width() / 2.0f)) - this.f22735y2;
        }
        float f11 = this.f22713p4 - this.f22707o4;
        this.f22711p2 = f11;
        this.f22724v2 = (f11 * 1.0f) / this.f22718s;
        if (this.f22710p1) {
            return;
        }
        this.f22720t4.measure(i11, i12);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f22695c = bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS);
        super.onRestoreInstanceState(bundle.getParcelable("save_instance"));
        i iVar = this.f22720t4;
        if (iVar != null) {
            iVar.a(this.M ? String.valueOf(getProgressFloat()) : String.valueOf(getProgress()));
        }
        setProgress(this.f22695c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("save_instance", super.onSaveInstanceState());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, this.f22695c);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        post(new a());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.seekbar.TPBubbleSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        if (this.f22710p1 || !this.f22693b1) {
            return;
        }
        if (i11 != 0) {
            G();
        } else if (this.V2) {
            N();
        }
        super.onVisibilityChanged(view, i11);
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setBubbleColor(@ColorInt int i11) {
        if (this.f22730x1 != i11) {
            this.f22730x1 = i11;
            i iVar = this.f22720t4;
            if (iVar != null) {
                iVar.invalidate();
            }
        }
    }

    public void setCustomSectionTextArray(@NonNull j jVar) {
        this.f22712p3 = jVar.a(this.f22718s, this.f22712p3);
        for (int i11 = 0; i11 <= this.f22718s; i11++) {
            if (this.f22712p3.get(i11) == null) {
                this.f22712p3.put(i11, "");
            }
        }
        this.H = false;
        requestLayout();
        invalidate();
    }

    public void setMax(float f11) {
        this.f22692b = f11;
        H();
    }

    public void setMin(float f11) {
        this.f22691a = f11;
        H();
    }

    public void setOnProgressChangedListener(k kVar) {
        this.f22705n4 = kVar;
    }

    public void setProgress(float f11) {
        this.f22695c = f11;
        k kVar = this.f22705n4;
        if (kVar != null) {
            kVar.f(this, getProgress(), getProgressFloat(), false);
            this.f22705n4.B(this, getProgress(), getProgressFloat(), false);
        }
        if (!this.f22710p1) {
            this.f22732x4 = B();
        }
        if (this.f22693b1) {
            G();
            postDelayed(new h(), this.f22701i1);
        }
        if (this.W) {
            this.f22704m4 = false;
        }
        postInvalidate();
    }

    public void setSecondTrackColor(@ColorInt int i11) {
        if (this.f22706o != i11) {
            this.f22706o = i11;
            invalidate();
        }
    }

    public void setThumbColor(@ColorInt int i11) {
        if (this.f22708p != i11) {
            this.f22708p = i11;
            invalidate();
        }
    }

    public void setTrackColor(@ColorInt int i11) {
        if (this.f22703k != i11) {
            this.f22703k = i11;
            invalidate();
        }
    }

    public TPBubbleSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPBubbleSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.A = -1;
        this.f22712p3 = new SparseArray<>();
        this.f22738z4 = new int[2];
        this.A4 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.TPBubbleSeekBar, i11, 0);
        this.f22691a = typedArrayObtainStyledAttributes.getFloat(r.TPBubbleSeekBar_bsb_min, 0.0f);
        this.f22692b = typedArrayObtainStyledAttributes.getFloat(r.TPBubbleSeekBar_bsb_max, 100.0f);
        this.f22695c = typedArrayObtainStyledAttributes.getFloat(r.TPBubbleSeekBar_bsb_progress, this.f22691a);
        this.f22696d = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_is_float_type, false);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_track_size, a0.e(2));
        this.f22697e = dimensionPixelSize;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_second_track_size, dimensionPixelSize + a0.e(2));
        this.f22698f = dimensionPixelSize2;
        this.f22699g = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_thumb_radius, dimensionPixelSize2 + a0.e(2));
        this.f22700i = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_thumb_radius_on_dragging, this.f22698f * 5);
        this.f22718s = typedArrayObtainStyledAttributes.getInteger(r.TPBubbleSeekBar_bsb_section_count, 10);
        int i12 = r.TPBubbleSeekBar_bsb_track_color;
        int i13 = u7.f.blue_robins_egg;
        this.f22703k = typedArrayObtainStyledAttributes.getColor(i12, ContextCompat.getColor(context, i13));
        int color = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_second_track_color, ContextCompat.getColor(context, i13));
        this.f22706o = color;
        this.f22708p = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_thumb_color, color);
        this.f22716r = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_show_outer_thumb, false);
        this.f22714q = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_outer_thumb_color, this.f22706o);
        this.f22729x = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_show_section_text, false);
        this.f22733y = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_section_text_size, a0.n(14));
        this.f22737z = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_section_text_color, this.f22703k);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_seek_step_section, false);
        this.W = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_seek_by_section, false);
        int integer = typedArrayObtainStyledAttributes.getInteger(r.TPBubbleSeekBar_bsb_section_text_position, -1);
        if (integer == 0) {
            this.A = 0;
        } else if (integer == 1) {
            this.A = 1;
        } else if (integer == 2) {
            this.A = 2;
        } else {
            this.A = -1;
        }
        this.B = typedArrayObtainStyledAttributes.getInteger(r.TPBubbleSeekBar_bsb_section_text_interval, 1);
        this.H = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_show_thumb_text, false);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_thumb_text_size, a0.n(14));
        this.L = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_thumb_text_color, this.f22706o);
        this.f22730x1 = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_bubble_color, this.f22706o);
        this.f22734y1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.TPBubbleSeekBar_bsb_bubble_text_size, a0.n(14));
        this.M1 = typedArrayObtainStyledAttributes.getColor(r.TPBubbleSeekBar_bsb_bubble_text_color, -1);
        this.f22722v = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_show_section_mark, false);
        this.f22727w = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_auto_adjust_section_mark, false);
        this.M = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_show_progress_in_float, false);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(r.TPBubbleSeekBar_bsb_anim_duration, -1);
        this.f22709p0 = integer2 < 0 ? 200L : integer2;
        this.P = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_touch_to_seek, false);
        this.f22693b1 = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_always_show_bubble, false);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(r.TPBubbleSeekBar_bsb_always_show_bubble_delay, 0);
        this.f22701i1 = integer3 < 0 ? 0L : integer3;
        this.f22710p1 = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_hide_bubble, false);
        this.f22723v1 = typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_bsb_rtl, false);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(r.TPBubbleSeekBar_android_enabled, isEnabled()));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f22715q4 = paint;
        paint.setAntiAlias(true);
        this.f22715q4.setStrokeCap(Paint.Cap.ROUND);
        this.f22715q4.setTextAlign(Paint.Align.CENTER);
        this.f22717r4 = new Rect();
        this.f22735y2 = a0.e(2);
        H();
        if (this.f22710p1) {
            return;
        }
        this.f22719s4 = (WindowManager) context.getSystemService("window");
        i iVar = new i(this, context);
        this.f22720t4 = iVar;
        iVar.a(this.M ? String.valueOf(getProgressFloat()) : String.valueOf(getProgress()));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f22736y4 = layoutParams;
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.flags = 524328;
        if (Build.VERSION.SDK_INT >= 25) {
            layoutParams.type = 2;
        } else {
            layoutParams.type = PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND;
        }
        D();
    }
}
