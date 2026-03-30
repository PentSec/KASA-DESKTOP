package com.wdullaer.materialdatetimepicker.time;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: loaded from: classes7.dex */
public class RadialSelectorView extends View {
    private int A;
    private int B;
    private double H;
    private boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f73941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f73942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f73944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f73945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f73946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f73947g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f73948i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f73949k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f73950o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f73951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f73952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f73953r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f73954s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f73955v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f73956w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f73957x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f73958y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f73959z;

    public RadialSelectorView(Context context) {
        super(context);
        this.f73941a = new Paint();
        this.f73942b = false;
    }

    public int a(float f11, float f12, boolean z11, Boolean[] boolArr) {
        if (!this.f73943c) {
            return -1;
        }
        int i11 = this.f73955v;
        float f13 = (f12 - i11) * (f12 - i11);
        int i12 = this.f73954s;
        double dSqrt = Math.sqrt(f13 + ((f11 - i12) * (f11 - i12)));
        if (this.f73952q) {
            if (z11) {
                boolArr[0] = Boolean.valueOf(((int) Math.abs(dSqrt - ((double) ((int) (((float) this.f73956w) * this.f73946f))))) <= ((int) Math.abs(dSqrt - ((double) ((int) (((float) this.f73956w) * this.f73947g))))));
            } else {
                int i13 = this.f73956w;
                float f14 = this.f73946f;
                int i14 = this.A;
                int i15 = ((int) (i13 * f14)) - i14;
                float f15 = this.f73947g;
                int i16 = ((int) (i13 * f15)) + i14;
                int i17 = (int) (i13 * ((f15 + f14) / 2.0f));
                if (dSqrt >= i15 && dSqrt <= i17) {
                    boolArr[0] = Boolean.TRUE;
                } else {
                    if (dSqrt > i16 || dSqrt < i17) {
                        return -1;
                    }
                    boolArr[0] = Boolean.FALSE;
                }
            }
        } else if (!z11 && ((int) Math.abs(dSqrt - ((double) this.f73959z))) > ((int) (this.f73956w * (1.0f - this.f73948i)))) {
            return -1;
        }
        int iAsin = (int) ((Math.asin(((double) Math.abs(f12 - this.f73955v)) / dSqrt) * 180.0d) / 3.141592653589793d);
        boolean z12 = f11 > ((float) this.f73954s);
        boolean z13 = f12 < ((float) this.f73955v);
        return (z12 && z13) ? 90 - iAsin : (!z12 || z13) ? (z12 || z13) ? (z12 || !z13) ? iAsin : iAsin + SubsamplingScaleImageView.ORIENTATION_270 : 270 - iAsin : iAsin + 90;
    }

    public ObjectAnimator getDisappearAnimator() {
        if (!this.f73942b || !this.f73943c) {
            Log.e("RadialSelectorView", "RadialSelectorView was not ready for animation.");
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.2f, this.f73957x), Keyframe.ofFloat(1.0f, this.f73958y)), PropertyValuesHolder.ofKeyframe(AppEnvironment.ALPHA, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500);
        duration.addUpdateListener(null);
        return duration;
    }

    public ObjectAnimator getReappearAnimator() {
        if (!this.f73942b || !this.f73943c) {
            Log.e("RadialSelectorView", "RadialSelectorView was not ready for animation.");
            return null;
        }
        float f11 = 500;
        int i11 = (int) (1.25f * f11);
        float f12 = (f11 * 0.25f) / i11;
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, this.f73958y), Keyframe.ofFloat(f12, this.f73958y), Keyframe.ofFloat(1.0f - ((1.0f - f12) * 0.2f), this.f73957x), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe(AppEnvironment.ALPHA, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(f12, 0.0f), Keyframe.ofFloat(1.0f, 1.0f))).setDuration(i11);
        duration.addUpdateListener(null);
        return duration;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.f73942b) {
            return;
        }
        if (!this.f73943c) {
            this.f73954s = getWidth() / 2;
            this.f73955v = getHeight() / 2;
            int iMin = (int) (Math.min(this.f73954s, r0) * this.f73944d);
            this.f73956w = iMin;
            if (!this.f73951p) {
                this.f73955v = (int) (((double) this.f73955v) - (((double) ((int) (iMin * this.f73945e))) * 0.75d));
            }
            this.A = (int) (iMin * this.f73949k);
            this.f73943c = true;
        }
        int i11 = (int) (this.f73956w * this.f73948i * this.f73950o);
        this.f73959z = i11;
        int iSin = this.f73954s + ((int) (((double) i11) * Math.sin(this.H)));
        int iCos = this.f73955v - ((int) (((double) this.f73959z) * Math.cos(this.H)));
        this.f73941a.setAlpha(this.f73953r);
        float f11 = iSin;
        float f12 = iCos;
        canvas.drawCircle(f11, f12, this.A, this.f73941a);
        if ((this.B % 30 != 0) || this.I) {
            this.f73941a.setAlpha(255);
            canvas.drawCircle(f11, f12, (this.A * 2) / 7, this.f73941a);
        } else {
            double d11 = this.f73959z - this.A;
            int iSin2 = ((int) (Math.sin(this.H) * d11)) + this.f73954s;
            int iCos2 = this.f73955v - ((int) (d11 * Math.cos(this.H)));
            iSin = iSin2;
            iCos = iCos2;
        }
        this.f73941a.setAlpha(255);
        this.f73941a.setStrokeWidth(3.0f);
        canvas.drawLine(this.f73954s, this.f73955v, iSin, iCos, this.f73941a);
    }

    public void setAnimationRadiusMultiplier(float f11) {
        this.f73950o = f11;
    }

    public void setSelection(int i11, boolean z11, boolean z12) {
        this.B = i11;
        this.H = (((double) i11) * 3.141592653589793d) / 180.0d;
        this.I = z12;
        if (this.f73952q) {
            if (z11) {
                this.f73948i = this.f73946f;
            } else {
                this.f73948i = this.f73947g;
            }
        }
    }
}
