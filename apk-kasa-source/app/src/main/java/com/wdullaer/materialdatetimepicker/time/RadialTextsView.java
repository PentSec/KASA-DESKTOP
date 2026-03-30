package com.wdullaer.materialdatetimepicker.time;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: loaded from: classes7.dex */
public class RadialTextsView extends View {
    private int A;
    private float B;
    private boolean H;
    private float I;
    private float L;
    private float[] M;
    private float[] P;
    private float[] Q;
    private float[] W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f73960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f73961b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private float f73962b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f73963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f73965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f73966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Typeface f73967g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Typeface f73968i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private float f73969i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String[] f73970k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String[] f73971o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f73972p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f73973p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    ObjectAnimator f73974p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f73975q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f73976r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f73977s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f73978v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    ObjectAnimator f73979v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f73980w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f73981x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f73982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f73983z;

    public RadialTextsView(Context context) {
        super(context);
        this.f73960a = new Paint();
        this.f73961b = new Paint();
        this.f73963c = new Paint();
        this.f73966f = -1;
        this.f73965e = false;
    }

    private Paint[] a(String[] strArr) {
        Paint[] paintArr = new Paint[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (Integer.parseInt(strArr[i11]) != this.f73966f) {
                throw null;
            }
            paintArr[i11] = this.f73961b;
        }
        return paintArr;
    }

    private void b(float f11, float f12, float f13, float f14, float[] fArr, float[] fArr2) {
        float fSqrt = (((float) Math.sqrt(3.0d)) * f11) / 2.0f;
        float f15 = f11 / 2.0f;
        this.f73960a.setTextSize(f14);
        this.f73961b.setTextSize(f14);
        this.f73963c.setTextSize(f14);
        float fDescent = f13 - ((this.f73960a.descent() + this.f73960a.ascent()) / 2.0f);
        fArr[0] = fDescent - f11;
        fArr2[0] = f12 - f11;
        fArr[1] = fDescent - fSqrt;
        fArr2[1] = f12 - fSqrt;
        fArr[2] = fDescent - f15;
        fArr2[2] = f12 - f15;
        fArr[3] = fDescent;
        fArr2[3] = f12;
        fArr[4] = fDescent + f15;
        fArr2[4] = f15 + f12;
        fArr[5] = fDescent + fSqrt;
        fArr2[5] = fSqrt + f12;
        fArr[6] = fDescent + f11;
        fArr2[6] = f12 + f11;
    }

    private void c(Canvas canvas, float f11, Typeface typeface, String[] strArr, float[] fArr, float[] fArr2) {
        this.f73960a.setTextSize(f11);
        this.f73960a.setTypeface(typeface);
        Paint[] paintArrA = a(strArr);
        canvas.drawText(strArr[0], fArr[3], fArr2[0], paintArrA[0]);
        canvas.drawText(strArr[1], fArr[4], fArr2[1], paintArrA[1]);
        canvas.drawText(strArr[2], fArr[5], fArr2[2], paintArrA[2]);
        canvas.drawText(strArr[3], fArr[6], fArr2[3], paintArrA[3]);
        canvas.drawText(strArr[4], fArr[5], fArr2[4], paintArrA[4]);
        canvas.drawText(strArr[5], fArr[4], fArr2[5], paintArrA[5]);
        canvas.drawText(strArr[6], fArr[3], fArr2[6], paintArrA[6]);
        canvas.drawText(strArr[7], fArr[2], fArr2[5], paintArrA[7]);
        canvas.drawText(strArr[8], fArr[1], fArr2[4], paintArrA[8]);
        canvas.drawText(strArr[9], fArr[0], fArr2[3], paintArrA[9]);
        canvas.drawText(strArr[10], fArr[1], fArr2[2], paintArrA[10]);
        canvas.drawText(strArr[11], fArr[2], fArr2[1], paintArrA[11]);
    }

    private void d() {
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.2f, this.f73962b1), Keyframe.ofFloat(1.0f, this.f73969i1)), PropertyValuesHolder.ofKeyframe(AppEnvironment.ALPHA, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500);
        this.f73974p1 = duration;
        duration.addUpdateListener(null);
        float f11 = 500;
        int i11 = (int) (1.25f * f11);
        float f12 = (f11 * 0.25f) / i11;
        ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, this.f73969i1), Keyframe.ofFloat(f12, this.f73969i1), Keyframe.ofFloat(1.0f - ((1.0f - f12) * 0.2f), this.f73962b1), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe(AppEnvironment.ALPHA, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(f12, 0.0f), Keyframe.ofFloat(1.0f, 1.0f))).setDuration(i11);
        this.f73979v1 = duration2;
        duration2.addUpdateListener(null);
    }

    public ObjectAnimator getDisappearAnimator() {
        ObjectAnimator objectAnimator;
        if (this.f73965e && this.f73964d && (objectAnimator = this.f73974p1) != null) {
            return objectAnimator;
        }
        Log.e("RadialTextsView", "RadialTextView was not ready for animation.");
        return null;
    }

    public ObjectAnimator getReappearAnimator() {
        ObjectAnimator objectAnimator;
        if (this.f73965e && this.f73964d && (objectAnimator = this.f73979v1) != null) {
            return objectAnimator;
        }
        Log.e("RadialTextsView", "RadialTextView was not ready for animation.");
        return null;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.f73965e) {
            return;
        }
        if (!this.f73964d) {
            this.f73983z = getWidth() / 2;
            this.A = getHeight() / 2;
            float fMin = Math.min(this.f73983z, r0) * this.f73976r;
            this.B = fMin;
            if (!this.f73972p) {
                this.A = (int) (((double) this.A) - (((double) (this.f73977s * fMin)) * 0.75d));
            }
            this.I = this.f73981x * fMin;
            if (this.f73975q) {
                this.L = fMin * this.f73982y;
            }
            d();
            this.H = true;
            this.f73964d = true;
        }
        if (this.H) {
            b(this.B * this.f73978v * this.f73973p0, this.f73983z, this.A, this.I, this.M, this.P);
            if (this.f73975q) {
                b(this.B * this.f73980w * this.f73973p0, this.f73983z, this.A, this.L, this.Q, this.W);
            }
            this.H = false;
        }
        c(canvas, this.I, this.f73967g, this.f73970k, this.P, this.M);
        if (this.f73975q) {
            c(canvas, this.L, this.f73968i, this.f73971o, this.W, this.Q);
        }
    }

    public void setAnimationRadiusMultiplier(float f11) {
        this.f73973p0 = f11;
        this.H = true;
    }

    protected void setSelection(int i11) {
        this.f73966f = i11;
    }
}
