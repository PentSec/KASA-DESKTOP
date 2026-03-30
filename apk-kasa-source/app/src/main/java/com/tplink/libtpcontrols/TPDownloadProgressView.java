package com.tplink.libtpcontrols;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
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

/* JADX INFO: loaded from: classes6.dex */
public class TPDownloadProgressView extends View {
    private float A;
    private float B;
    private float H;
    private float I;
    private RectF L;
    private RectF M;
    private RectF P;
    private ValueAnimator Q;
    private ValueAnimator W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f68310b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ValueAnimator f68311b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f68312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f68313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68316g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68317i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private ValueAnimator f68318i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68319k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68321p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ValueAnimator f68322p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f68323p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f68325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f68326s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f68327v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f68328v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f68329w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f68330x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f68331x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f68332y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f68333y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f68334z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f68336b;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f68335a);
            parcel.writeInt(this.f68336b);
        }

        public SavedState(Parcelable parcelable, int i11, int i12) {
            super(parcelable);
            this.f68335a = i11;
            this.f68336b = i12;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f68335a = parcel.readInt();
            this.f68336b = parcel.readInt();
        }
    }

    public interface b {
    }

    public interface c {
    }

    public TPDownloadProgressView(Context context) {
        this(context, null);
    }

    private void f(Canvas canvas) {
        float f11;
        this.L = new RectF();
        if (this.f68325r == 0.0f) {
            this.f68325r = (getMeasuredHeight() * this.f68316g) / 2.0f;
        }
        RectF rectF = this.L;
        rectF.left = 2.0f;
        rectF.top = ((getMeasuredHeight() * (1.0f - this.f68316g)) / 2.0f) + 2.0f;
        this.L.right = getMeasuredWidth() - 2;
        this.L.bottom = ((getMeasuredHeight() * (this.f68316g + 1.0f)) / 2.0f) - 2.0f;
        int i11 = this.f68333y1;
        if (i11 == 0) {
            if (this.f68313d.getShader() != null) {
                this.f68313d.setShader(null);
            }
            this.f68313d.setColor(this.f68315f);
            RectF rectF2 = this.M;
            float f12 = this.f68325r;
            canvas.drawRoundRect(rectF2, f12, f12, this.f68313d);
            this.f68309a.setColor(this.f68314e);
            RectF rectF3 = this.M;
            float f13 = this.f68325r;
            canvas.drawRoundRect(rectF3, f13, f13, this.f68309a);
            canvas.drawCircle(this.f68325r + 2.0f + this.I, getMeasuredHeight() / 2.0f, this.f68326s, this.f68310b);
            return;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            if (this.f68328v1) {
                canvas.drawCircle(this.f68325r + this.I, getMeasuredHeight() / 2.0f, this.f68326s, this.f68310b);
                return;
            }
            this.f68309a.setColor(this.f68314e);
            RectF rectF4 = this.P;
            float f14 = this.f68325r;
            canvas.drawRoundRect(rectF4, f14, f14, this.f68309a);
            this.f68313d.setShader(null);
            this.f68313d.setColor(this.f68314e);
            RectF rectF5 = this.P;
            float f15 = this.f68325r;
            canvas.drawRoundRect(rectF5, f15, f15, this.f68313d);
            return;
        }
        float f16 = this.f68317i / (this.f68321p + 0.0f);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{this.f68314e, this.f68315f}, new float[]{f16, f16 + 0.001f}, Shader.TileMode.CLAMP);
        this.f68313d.setShader(linearGradient);
        this.f68313d.setColor(this.f68314e);
        this.f68313d.setShader(linearGradient);
        RectF rectF6 = this.L;
        float f17 = this.f68325r;
        canvas.drawRoundRect(rectF6, f17, f17, this.f68313d);
        if (this.f68323p1) {
            double d11 = this.L.right;
            float f18 = this.f68325r;
            float f19 = (float) (d11 - (((double) f18) * 1.5d));
            float measuredHeight = f18 + ((getMeasuredHeight() * (1.0f - this.f68316g)) / 2.0f);
            float f21 = this.f68327v;
            if (f21 > 0.0f && f19 - f21 > ((double) this.f68325r) * 0.35d) {
                canvas.drawCircle(f19 - f21, measuredHeight - this.f68329w, 10.0f, this.f68312c);
            }
            float f22 = this.f68330x;
            if (f22 > 0.0f) {
                f11 = measuredHeight;
                if (f19 - f22 > ((double) this.f68325r) * 0.35d) {
                    canvas.drawCircle(f19 - f22, f11 - this.f68332y, 4.0f, this.f68312c);
                }
            } else {
                f11 = measuredHeight;
            }
            float f23 = this.f68334z;
            if (f23 > 0.0f && f19 - f23 > ((double) this.f68325r) * 0.35d) {
                canvas.drawCircle(f19 - f23, f11 - this.A, 6.0f, this.f68312c);
            }
            float f24 = this.B;
            if (f24 > 0.0f && f19 - f24 > ((double) this.f68325r) * 0.35d) {
                canvas.drawCircle(f19 - f24, f11 - this.H, 8.0f, this.f68312c);
            }
            float f25 = this.B;
            if (f25 > 0.0f) {
                float f26 = f25 + this.f68325r;
                float f27 = this.L.right;
                int i12 = this.f68321p;
                float f28 = this.f68317i;
                if (f26 > (f27 * (i12 - f28)) / i12) {
                    this.f68323p1 = false;
                    if (this.f68320o >= f28 + 10.0f) {
                        setTargetProgress((((int) (f28 / 10.0f)) * 10) + 10);
                    }
                }
            }
        }
        this.f68309a.setColor(this.f68314e);
        RectF rectF7 = this.L;
        float f29 = this.f68325r;
        canvas.drawRoundRect(rectF7, f29, f29, this.f68309a);
        float f31 = this.L.right;
        float f32 = this.f68325r;
        canvas.drawCircle(f31 - f32, f32 + ((getMeasuredHeight() * (1.0f - this.f68316g)) / 2.0f), this.f68325r - 1.0f, this.f68310b);
    }

    private void g() {
        this.f68321p = 100;
        this.f68324q = 0;
        this.f68317i = 0.0f;
        Paint paint = new Paint();
        this.f68309a = paint;
        paint.setAntiAlias(true);
        this.f68309a.setStrokeWidth(3.0f);
        this.f68309a.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f68313d = paint2;
        paint2.setAntiAlias(true);
        this.f68313d.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f68310b = paint3;
        paint3.setAntiAlias(true);
        this.f68310b.setStyle(Paint.Style.FILL);
        this.f68310b.setColor(this.f68314e);
        Paint paint4 = new Paint();
        this.f68312c = paint4;
        paint4.setAntiAlias(true);
        this.f68312c.setStyle(Paint.Style.FILL);
        this.f68312c.setColor(this.f68314e);
        this.f68333y1 = 0;
        invalidate();
    }

    private void h(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPDownloadProgressView);
        this.f68314e = typedArrayObtainStyledAttributes.getColor(n.TPDownloadProgressView_dl_progressbtn_backgroud_color, Color.parseColor("#FFcb00"));
        this.f68315f = typedArrayObtainStyledAttributes.getColor(n.TPDownloadProgressView_dl_progressbtn_backgroud_second_color, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f68327v = (fFloatValue / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.f68329w = ((((float) Math.sin(Math.toRadians(fFloatValue))) * this.f68325r) * 4.0f) / 5.0f;
        float f11 = fFloatValue - 40.0f;
        this.f68330x = (f11 / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.f68332y = ((((float) Math.sin(Math.toRadians(f11))) * this.f68325r) * 4.0f) / 5.0f;
        float f12 = fFloatValue - 80.0f;
        this.f68334z = (f12 / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.A = ((((float) Math.sin(Math.toRadians(f12))) * this.f68325r) * 4.0f) / 5.0f;
        float f13 = fFloatValue - 120.0f;
        this.B = (f13 / 360.0f) * ((getMeasuredWidth() * 2.0f) / 5.0f);
        this.H = ((((float) Math.sin(Math.toRadians(f13))) * this.f68325r) * 4.0f) / 5.0f;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f11 = (this.f68319k - 10.0f) + ((fFloatValue * 10.0f) / 100.0f);
        this.f68317i = f11;
        if (fFloatValue != 100.0f) {
            invalidate();
        } else if (this.f68320o >= f11 + 10.0f) {
            this.W.cancel();
            o();
        }
        if (this.f68317i >= 100.0f) {
            setState(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f68328v1 = false;
        RectF rectF = this.P;
        rectF.left = 2.0f;
        rectF.top = ((getMeasuredHeight() * (1.0f - this.f68316g)) / 2.0f) + 2.0f;
        this.P.bottom = ((getMeasuredHeight() * (this.f68316g + 1.0f)) / 2.0f) - 2.0f;
        RectF rectF2 = this.P;
        float f11 = this.L.right;
        rectF2.right = f11 - (((f11 - (this.f68325r * 2.0f)) * fFloatValue) / 100.0f);
        invalidate();
        if (fFloatValue == 100.0f) {
            this.f68328v1 = true;
            this.f68311b1.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue <= 100.0f) {
            this.f68326s = this.f68325r - 1.0f;
            this.I = (((getMeasuredWidth() / 2.0f) - this.f68325r) * fFloatValue) / 100.0f;
        } else {
            float f11 = this.f68325r;
            this.I = (getMeasuredWidth() / 2.0f) - f11;
            this.f68326s = (f11 - 1.0f) + (((f11 * 2.5f) * (fFloatValue - 100.0f)) / 100.0f);
            int i11 = (fFloatValue > 130.0f ? 1 : (fFloatValue == 130.0f ? 0 : -1));
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue >= 30.0f) {
            RectF rectF = this.M;
            rectF.left = 2.0f;
            rectF.top = ((getMeasuredHeight() * (1.0f - this.f68316g)) / 2.0f) + 2.0f;
            this.M.bottom = ((getMeasuredHeight() * (this.f68316g + 1.0f)) / 2.0f) - 2.0f;
            float f11 = this.f68325r;
            float f12 = fFloatValue - 30.0f;
            this.M.right = (this.f68325r * 2.0f) + ((((getMeasuredWidth() - 2) - (f11 * 2.0f)) * f12) / 100.0f);
            this.f68326s = f11 - 1.0f;
            float f13 = this.f68325r;
            this.I = (((((getMeasuredWidth() - 2) - f13) - f13) - 2.0f) * f12) / 100.0f;
            invalidate();
        }
    }

    private void n() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1005.0f).setDuration(2000L);
        this.Q = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.Q.setRepeatMode(1);
        this.Q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.e0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68685a.i(valueAnimator);
            }
        });
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1500L);
        this.W = duration2;
        duration2.setRepeatMode(1);
        this.W.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.f0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68728a.j(valueAnimator);
            }
        });
        ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f68322p0 = duration3;
        duration3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.g0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68729a.k(valueAnimator);
            }
        });
        ValueAnimator duration4 = ValueAnimator.ofFloat(0.0f, 130.0f).setDuration(1300L);
        this.f68311b1 = duration4;
        duration4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.h0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68730a.l(valueAnimator);
            }
        });
        ValueAnimator duration5 = ValueAnimator.ofFloat(0.0f, 130.0f).setDuration(1300L);
        this.f68318i1 = duration5;
        duration5.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f68318i1.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.i0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68845a.m(valueAnimator);
            }
        });
    }

    @TargetApi(19)
    private void setTargetProgress(float f11) {
        int i11 = this.f68324q;
        if (f11 >= i11 && f11 <= this.f68321p) {
            this.f68319k = f11;
            this.W.start();
        } else if (f11 < i11) {
            this.f68317i = 0.0f;
        } else if (f11 > this.f68321p) {
            this.f68317i = 100.0f;
            invalidate();
        }
    }

    public int getMaxProgress() {
        return this.f68321p;
    }

    public int getMinProgress() {
        return this.f68324q;
    }

    public float getProgress() {
        return this.f68317i;
    }

    public int getState() {
        return this.f68333y1;
    }

    public void o() {
        int i11 = this.f68333y1;
        if (i11 == 2) {
            this.f68323p1 = false;
            this.Q.cancel();
            invalidate();
        } else if (i11 == 0) {
            this.f68323p1 = false;
            this.Q.cancel();
            invalidate();
        } else {
            if (i11 != 1 || this.Q.isRunning() || this.W.isRunning()) {
                return;
            }
            this.f68323p1 = true;
            this.Q.start();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f68331x1) {
            this.f68331x1 = false;
            this.f68318i1.start();
        } else {
            if (isInEditMode()) {
                return;
            }
            f(canvas);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f68333y1 = savedState.f68336b;
        this.f68317i = savedState.f68335a;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), (int) this.f68317i, this.f68333y1);
    }

    public void setCircleColor(int i11) {
        this.f68310b.setColor(i11);
        invalidate();
    }

    public void setMaxProgress(int i11) {
        this.f68321p = i11;
    }

    public void setMinProgress(int i11) {
        this.f68324q = i11;
    }

    public void setProgress(float f11) {
        this.f68317i = f11;
    }

    public void setState(int i11) {
        this.f68333y1 = i11;
        if (i11 == 2) {
            this.f68322p0.start();
        } else if (i11 == 0) {
            invalidate();
        }
    }

    public void setToProgress(float f11) {
        int i11 = this.f68324q;
        if (f11 >= i11 && f11 <= this.f68321p) {
            if (this.f68320o < f11) {
                this.f68320o = f11;
            }
            if (this.f68320o >= this.f68317i + 10.0f) {
                o();
                return;
            }
            return;
        }
        if (f11 < i11) {
            this.f68320o = 0.0f;
        } else if (f11 > this.f68321p) {
            this.f68320o = 100.0f;
        }
    }

    public TPDownloadProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68316g = 0.4f;
        this.M = new RectF();
        this.P = new RectF();
        this.f68323p1 = false;
        this.f68328v1 = false;
        this.f68331x1 = true;
        if (isInEditMode()) {
            return;
        }
        h(context, attributeSet);
        g();
        n();
    }

    public void setOnDownloadCompleteListener(b bVar) {
    }

    public void setOnProgressListener(c cVar) {
    }
}
