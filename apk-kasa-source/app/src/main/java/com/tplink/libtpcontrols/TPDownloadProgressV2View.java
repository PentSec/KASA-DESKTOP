package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.core.text.TextUtilsCompat;

/* JADX INFO: loaded from: classes6.dex */
public class TPDownloadProgressV2View extends View {
    private float A;
    private float B;
    private float H;
    private float I;
    private RectF L;
    private RectF M;
    private int M1;
    private RectF P;
    private float Q;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f68278b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ValueAnimator f68279b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f68280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f68281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68284g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68285i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private ValueAnimator f68286i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68287k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f68289p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ValueAnimator f68290p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private ValueAnimator f68291p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68294s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f68295v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ValueAnimator f68296v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f68297w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f68298x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f68299x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f68300y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f68301y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f68302z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f68304b;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f68303a);
            parcel.writeInt(this.f68304b);
        }

        public SavedState(Parcelable parcelable, int i11, int i12) {
            super(parcelable);
            this.f68303a = i11;
            this.f68304b = i12;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f68303a = parcel.readInt();
            this.f68304b = parcel.readInt();
        }
    }

    public interface e {
    }

    public interface f {
    }

    public TPDownloadProgressV2View(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(ValueAnimator valueAnimator) {
        H(((Float) valueAnimator.getAnimatedValue()).floatValue());
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f68295v = (fFloatValue / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.f68297w = ((((float) Math.sin(Math.toRadians(fFloatValue))) * this.Q) * 4.0f) / 5.0f;
        float f11 = fFloatValue - 40.0f;
        this.f68298x = (f11 / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.f68300y = ((((float) Math.sin(Math.toRadians(f11))) * this.Q) * 4.0f) / 5.0f;
        float f12 = fFloatValue - 80.0f;
        this.f68302z = (f12 / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.A = ((((float) Math.sin(Math.toRadians(f12))) * this.Q) * 4.0f) / 5.0f;
        float f13 = fFloatValue - 120.0f;
        this.B = (f13 / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.H = ((((float) Math.sin(Math.toRadians(f13))) * this.Q) * 4.0f) / 5.0f;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f11 = this.f68287k;
        float f12 = this.f68289p;
        this.f68285i = (f11 - f12) + (f12 * fFloatValue);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (A()) {
            RectF rectF = this.P;
            RectF rectF2 = this.L;
            float f11 = rectF2.left;
            float f12 = rectF2.right;
            rectF.left = f11 + (((f12 - (this.Q * 2.0f)) * fFloatValue) / 100.0f);
            rectF.right = f12;
        } else {
            RectF rectF3 = this.P;
            rectF3.left = 2.0f;
            float f13 = this.L.right;
            rectF3.right = f13 - (((f13 - (this.Q * 2.0f)) * fFloatValue) / 100.0f);
        }
        this.P.top = ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f) + 2.0f;
        this.P.bottom = ((getMeasuredHeight() * (this.f68284g + 1.0f)) / 2.0f) - 2.0f;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue <= 100.0f) {
            this.W = this.Q - 1.0f;
            if (A()) {
                this.I = (getMeasuredWidth() - (this.Q * 2.0f)) - ((((getMeasuredWidth() / 2.0f) - this.Q) * fFloatValue) / 100.0f);
            } else {
                this.I = (((getMeasuredWidth() / 2.0f) - this.Q) * fFloatValue) / 100.0f;
            }
        } else {
            float f11 = this.Q;
            this.I = (getMeasuredWidth() / 2.0f) - f11;
            this.W = (f11 - 1.0f) + (((f11 * 2.5f) * (fFloatValue - 100.0f)) / 100.0f);
        }
        invalidate();
    }

    private void G() {
        if (this.M1 != 2) {
            this.f68299x1 = false;
            this.f68290p0.cancel();
            invalidate();
        } else {
            if (this.f68290p0.isRunning() || this.f68279b1.isRunning()) {
                return;
            }
            this.f68299x1 = true;
            this.f68290p0.start();
        }
    }

    private void H(float f11) {
        this.M.top = ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f) + 2.0f;
        this.M.bottom = ((getMeasuredHeight() * (this.f68284g + 1.0f)) / 2.0f) - 2.0f;
        this.W = this.Q - 1.0f;
        if (!A()) {
            RectF rectF = this.M;
            rectF.left = 2.0f;
            rectF.right = (this.Q * 2.0f) + (((getMeasuredWidth() - 2) - (this.Q * 2.0f)) * f11);
            float f12 = this.Q;
            this.I = ((((getMeasuredWidth() - 2) - f12) - f12) - 2.0f) * f11;
            return;
        }
        this.M.left = ((getMeasuredWidth() - 2) - (this.Q * 2.0f)) - (((getMeasuredWidth() - 2) - (this.Q * 2.0f)) * f11);
        this.M.right = getMeasuredWidth() - 2;
        float f13 = this.Q;
        this.I = ((((getMeasuredWidth() - 2) - f13) - f13) - 2.0f) * (1.0f - f11);
    }

    static /* synthetic */ e m(TPDownloadProgressV2View tPDownloadProgressV2View) {
        tPDownloadProgressV2View.getClass();
        return null;
    }

    private void n(Canvas canvas) {
        if (this.f68281d.getShader() != null) {
            this.f68281d.setShader(null);
        }
        this.f68281d.setColor(this.f68283f);
        RectF rectF = this.M;
        float f11 = this.Q;
        canvas.drawRoundRect(rectF, f11, f11, this.f68281d);
        this.f68277a.setColor(this.f68282e);
        RectF rectF2 = this.M;
        float f12 = this.Q;
        canvas.drawRoundRect(rectF2, f12, f12, this.f68277a);
        canvas.drawCircle(this.Q + 2.0f + this.I, getMeasuredHeight() / 2.0f, this.W, this.f68278b);
    }

    private void o(Canvas canvas) {
        canvas.drawCircle(this.Q + this.I, getMeasuredHeight() / 2.0f, this.W, this.f68278b);
    }

    private void p(Canvas canvas) {
        if (this.f68299x1) {
            float measuredHeight = this.Q + ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f);
            if (A()) {
                RectF rectF = this.L;
                double d11 = rectF.left;
                float f11 = this.Q;
                float f12 = (float) (d11 + (((double) f11) * 1.5d));
                float f13 = this.f68295v;
                if (f13 > 0.0f && f13 + f12 < ((double) rectF.right) - (((double) f11) * 0.35d)) {
                    canvas.drawCircle(f13 + f12, measuredHeight - this.f68297w, 10.0f, this.f68280c);
                }
                float f14 = this.f68298x;
                if (f14 > 0.0f && f14 + f12 < ((double) this.L.right) - (((double) this.Q) * 0.35d)) {
                    canvas.drawCircle(f14 + f12, measuredHeight - this.f68300y, 4.0f, this.f68280c);
                }
                float f15 = this.f68302z;
                if (f15 > 0.0f && f15 + f12 < ((double) this.L.right) - (((double) this.Q) * 0.35d)) {
                    canvas.drawCircle(f15 + f12, measuredHeight - this.A, 6.0f, this.f68280c);
                }
                float f16 = this.B;
                if (f16 > 0.0f && f16 + f12 < ((double) this.L.right) - (((double) this.Q) * 0.35d)) {
                    canvas.drawCircle(f16 + f12, measuredHeight - this.H, 8.0f, this.f68280c);
                }
            } else {
                double d12 = this.L.right;
                float f17 = this.Q;
                float f18 = (float) (d12 - (((double) f17) * 1.5d));
                float f19 = this.f68295v;
                if (f19 > 0.0f && f18 - f19 > ((double) f17) * 0.35d) {
                    canvas.drawCircle(f18 - f19, measuredHeight - this.f68297w, 10.0f, this.f68280c);
                }
                float f21 = this.f68298x;
                if (f21 > 0.0f && f18 - f21 > ((double) this.Q) * 0.35d) {
                    canvas.drawCircle(f18 - f21, measuredHeight - this.f68300y, 4.0f, this.f68280c);
                }
                float f22 = this.f68302z;
                if (f22 > 0.0f && f18 - f22 > ((double) this.Q) * 0.35d) {
                    canvas.drawCircle(f18 - f22, measuredHeight - this.A, 6.0f, this.f68280c);
                }
                float f23 = this.B;
                if (f23 > 0.0f && f18 - f23 > ((double) this.Q) * 0.35d) {
                    canvas.drawCircle(f18 - f23, measuredHeight - this.H, 8.0f, this.f68280c);
                }
            }
            float f24 = this.B;
            if (f24 > 0.0f) {
                float f25 = f24 + this.Q;
                float f26 = this.L.right;
                int i11 = this.f68292q;
                if (f25 > (f26 * (i11 - this.f68285i)) / i11) {
                    v();
                }
            }
        }
    }

    private void q(Canvas canvas) {
        this.f68277a.setColor(this.f68282e);
        RectF rectF = this.L;
        float f11 = this.Q;
        canvas.drawRoundRect(rectF, f11, f11, this.f68277a);
        if (A()) {
            float f12 = this.L.left;
            float f13 = this.Q;
            canvas.drawCircle(f12 + f13, f13 + ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f), this.Q - 1.0f, this.f68278b);
        } else {
            float f14 = this.L.right;
            float f15 = this.Q;
            canvas.drawCircle(f14 - f15, f15 + ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f), this.Q - 1.0f, this.f68278b);
        }
    }

    private void r(Canvas canvas) {
        this.f68277a.setColor(this.f68282e);
        RectF rectF = this.P;
        float f11 = this.Q;
        canvas.drawRoundRect(rectF, f11, f11, this.f68277a);
        float f12 = this.f68285i;
        if (f12 == 0.0f) {
            this.f68281d.setShader(null);
            this.f68281d.setColor(this.f68283f);
        } else {
            float f13 = this.f68292q;
            RectF rectF2 = this.P;
            float f14 = f13 * (rectF2.right - rectF2.left);
            RectF rectF3 = this.L;
            float f15 = f14 / (rectF3.right - rectF3.left);
            if (f12 < f15) {
                float f16 = f12 / (f15 + 0.0f);
                this.f68281d.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{this.f68282e, this.f68283f}, new float[]{f16, f16 + 0.001f}, Shader.TileMode.CLAMP));
            } else {
                this.f68281d.setShader(null);
                this.f68281d.setColor(this.f68282e);
            }
        }
        RectF rectF4 = this.P;
        float f17 = this.Q;
        canvas.drawRoundRect(rectF4, f17, f17, this.f68281d);
        if (A()) {
            float f18 = this.P.left;
            float f19 = this.Q;
            canvas.drawCircle(f18 + f19, f19 + ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f), this.Q - 1.0f, this.f68278b);
        } else {
            float f21 = this.P.right;
            float f22 = this.Q;
            canvas.drawCircle(f21 - f22, f22 + ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f), this.Q - 1.0f, this.f68278b);
        }
    }

    private void s(Canvas canvas) {
        float f11 = this.f68285i / (this.f68292q + 0.0f);
        LinearGradient linearGradient = A() ? new LinearGradient(getMeasuredWidth(), 0.0f, 0.0f, 0.0f, new int[]{this.f68282e, this.f68283f}, new float[]{f11, f11 + 0.001f}, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{this.f68282e, this.f68283f}, new float[]{f11, f11 + 0.001f}, Shader.TileMode.CLAMP);
        this.f68281d.setColor(this.f68282e);
        this.f68281d.setShader(linearGradient);
        RectF rectF = this.L;
        float f12 = this.Q;
        canvas.drawRoundRect(rectF, f12, f12, this.f68281d);
    }

    private void setInterTargetProgress(float f11) {
        int i11 = this.f68293r;
        if (f11 >= i11 && f11 <= this.f68292q) {
            this.f68287k = f11;
            float f12 = f11 - this.f68285i;
            this.f68289p = f12;
            this.f68279b1.setDuration((long) (f12 * 150.0f));
            this.f68279b1.start();
            return;
        }
        if (f11 < i11) {
            this.f68285i = 0.0f;
        } else if (f11 > this.f68292q) {
            this.f68285i = 100.0f;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i11) {
        this.M1 = i11;
        if (i11 != 3) {
            if (i11 == 4) {
                this.f68291p1.start();
                return;
            } else {
                if (i11 != 5) {
                    return;
                }
                invalidate();
                return;
            }
        }
        if (this.f68290p0.isStarted() || this.f68290p0.isRunning()) {
            this.f68290p0.cancel();
        }
        if (this.f68279b1.isStarted() || this.f68279b1.isRunning()) {
            this.f68279b1.cancel();
        }
        this.f68286i1.start();
    }

    private void t(Canvas canvas) {
        float f11 = this.Q;
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (f11 - 1.0f) + (f11 * 2.5f * 0.3f), this.f68278b);
    }

    private void u(Canvas canvas) {
        int i11 = this.M1;
        if (i11 == 0) {
            n(canvas);
            return;
        }
        if (i11 == 2) {
            s(canvas);
            p(canvas);
            q(canvas);
        } else if (i11 == 3) {
            r(canvas);
        } else if (i11 == 4) {
            o(canvas);
        } else {
            if (i11 != 5) {
                return;
            }
            t(canvas);
        }
    }

    private void v() {
        this.f68299x1 = false;
        this.f68290p0.cancel();
        float f11 = this.f68288o;
        float f12 = this.f68285i;
        if (f11 >= this.f68294s + f12) {
            setInterTargetProgress((((int) ((f11 - f12) / r2)) * r2) + f12);
        }
    }

    private void w() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        this.f68296v1 = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f68296v1.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.z
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f69558a.B(valueAnimator);
            }
        });
        this.f68296v1.addListener(new a());
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1005.0f).setDuration(2000L);
        this.f68290p0 = duration2;
        duration2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f68290p0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68624a.C(valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f68279b1 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.b0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68625a.D(valueAnimator);
            }
        });
        this.f68279b1.addListener(new b());
        ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f68286i1 = duration3;
        duration3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.c0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68635a.E(valueAnimator);
            }
        });
        this.f68286i1.addListener(new c());
        ValueAnimator duration4 = ValueAnimator.ofFloat(0.0f, 130.0f).setDuration(1300L);
        this.f68291p1 = duration4;
        duration4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.d0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68684a.F(valueAnimator);
            }
        });
        this.f68291p1.addListener(new d());
    }

    private void x(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPDownloadProgressView);
        this.f68282e = typedArrayObtainStyledAttributes.getColor(n.TPDownloadProgressView_dl_progressbtn_backgroud_color, Color.parseColor("#FFcb00"));
        this.f68283f = typedArrayObtainStyledAttributes.getColor(n.TPDownloadProgressView_dl_progressbtn_backgroud_second_color, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void y() {
        if (this.Q == 0.0f) {
            this.Q = (getMeasuredHeight() * this.f68284g) / 2.0f;
        }
        RectF rectF = this.L;
        rectF.left = 2.0f;
        rectF.top = ((getMeasuredHeight() * (1.0f - this.f68284g)) / 2.0f) + 2.0f;
        this.L.right = getMeasuredWidth() - 2;
        this.L.bottom = ((getMeasuredHeight() * (this.f68284g + 1.0f)) / 2.0f) - 2.0f;
    }

    private void z() {
        Paint paint = new Paint();
        this.f68277a = paint;
        paint.setAntiAlias(true);
        this.f68277a.setStrokeWidth(3.0f);
        this.f68277a.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f68281d = paint2;
        paint2.setAntiAlias(true);
        this.f68281d.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f68278b = paint3;
        paint3.setAntiAlias(true);
        this.f68278b.setStyle(Paint.Style.FILL);
        this.f68278b.setColor(this.f68282e);
        Paint paint4 = new Paint();
        this.f68280c = paint4;
        paint4.setAntiAlias(true);
        this.f68280c.setStyle(Paint.Style.FILL);
        this.f68280c.setColor(this.f68282e);
        this.M1 = 0;
        invalidate();
    }

    protected boolean A() {
        return TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
    }

    public int getMaxProgress() {
        return this.f68292q;
    }

    public int getMinProgress() {
        return this.f68293r;
    }

    public float getProgress() {
        return this.f68285i;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f68301y1) {
            this.f68301y1 = false;
        } else {
            u(canvas);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.M1 = savedState.f68304b;
        this.f68285i = savedState.f68303a;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), (int) this.f68285i, this.M1);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        y();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        super.onVisibilityChanged(view, i11);
        invalidate();
    }

    public void setCircleColor(int i11) {
        this.f68278b.setColor(i11);
        invalidate();
    }

    public void setMaxProgress(int i11) {
        this.f68292q = i11;
    }

    public void setMinProgress(int i11) {
        this.f68293r = i11;
    }

    public void setProgress(float f11) {
        this.f68301y1 = false;
        int i11 = this.f68293r;
        if (f11 >= i11 && f11 <= this.f68292q) {
            if (this.f68288o <= f11) {
                this.f68288o = f11;
            }
            if (this.f68288o >= this.f68285i + this.f68294s) {
                G();
                return;
            }
            return;
        }
        if (f11 < i11) {
            this.f68288o = i11;
            return;
        }
        int i12 = this.f68292q;
        if (f11 > i12) {
            this.f68288o = i12;
        }
    }

    public TPDownloadProgressV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68284g = 0.4f;
        this.f68292q = 100;
        this.f68293r = 0;
        this.f68294s = 1;
        this.L = new RectF();
        this.M = new RectF();
        this.P = new RectF();
        this.f68299x1 = false;
        this.f68301y1 = true;
        x(context, attributeSet);
        z();
        w();
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPDownloadProgressV2View.this.setState(2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPDownloadProgressV2View.this.f68279b1.cancel();
            if (TPDownloadProgressV2View.this.f68288o < TPDownloadProgressV2View.this.f68285i + TPDownloadProgressV2View.this.f68294s || TPDownloadProgressV2View.this.f68290p0.isRunning()) {
                return;
            }
            TPDownloadProgressV2View.this.f68299x1 = true;
            TPDownloadProgressV2View.this.f68290p0.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class c implements Animator.AnimatorListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPDownloadProgressV2View.this.setState(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class d implements Animator.AnimatorListener {
        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPDownloadProgressV2View.this.setState(5);
            TPDownloadProgressV2View.m(TPDownloadProgressV2View.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public void setOnMoveToCenterCallback(e eVar) {
    }

    public void setOnProgressListener(f fVar) {
    }
}
