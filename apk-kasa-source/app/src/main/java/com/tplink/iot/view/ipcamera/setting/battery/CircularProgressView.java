package com.tplink.iot.view.ipcamera.setting.battery;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import oo.b;

/* JADX INFO: loaded from: classes5.dex */
public class CircularProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f54111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f54112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f54113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f54114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f54115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54116f;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f54116f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            CircularProgressView.this.invalidate();
        }
    }

    public CircularProgressView(Context context) {
        this(context, null);
    }

    public int getProgress() {
        return this.f54116f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f54113c, 0.0f, 360.0f, false, this.f54111a);
        canvas.drawArc(this.f54113c, 270.0f, (this.f54116f * 360) / 100, false, this.f54112b);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int strokeWidth = (int) ((measuredWidth > measuredHeight ? measuredHeight : measuredWidth) - (this.f54111a.getStrokeWidth() > this.f54112b.getStrokeWidth() ? this.f54111a : this.f54112b).getStrokeWidth());
        int paddingLeft = getPaddingLeft() + ((measuredWidth - strokeWidth) / 2);
        int paddingTop = getPaddingTop() + ((measuredHeight - strokeWidth) / 2);
        this.f54114d = strokeWidth;
        this.f54113c = new RectF(paddingLeft, paddingTop, paddingLeft + strokeWidth, paddingTop + strokeWidth);
        int[] iArr = this.f54115e;
        if (iArr == null || iArr.length <= 1) {
            return;
        }
        this.f54112b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f54114d, this.f54115e, (float[]) null, Shader.TileMode.MIRROR));
    }

    public void setBackColor(@ColorRes int i11) {
        this.f54111a.setColor(ContextCompat.getColor(getContext(), i11));
        invalidate();
    }

    public void setBackWidth(int i11) {
        this.f54111a.setStrokeWidth(i11);
        invalidate();
    }

    public void setProgColor(@ColorRes int i11) {
        this.f54112b.setColor(ContextCompat.getColor(getContext(), i11));
        this.f54112b.setShader(null);
        invalidate();
    }

    public void setProgWidth(int i11) {
        this.f54112b.setStrokeWidth(i11);
        invalidate();
    }

    public void setProgress(int i11) {
        this.f54116f = i11;
        invalidate();
    }

    public CircularProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircularProgressView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.CircularProgressView);
        Paint paint = new Paint();
        this.f54111a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f54111a.setStrokeCap(Paint.Cap.ROUND);
        this.f54111a.setAntiAlias(true);
        this.f54111a.setDither(true);
        this.f54111a.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(1, 5.0f));
        this.f54111a.setColor(typedArrayObtainStyledAttributes.getColor(0, -3355444));
        Paint paint2 = new Paint();
        this.f54112b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f54112b.setStrokeCap(Paint.Cap.ROUND);
        this.f54112b.setAntiAlias(true);
        this.f54112b.setDither(true);
        this.f54112b.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(16, 10.0f));
        this.f54112b.setColor(typedArrayObtainStyledAttributes.getColor(13, -16776961));
        int color = typedArrayObtainStyledAttributes.getColor(15, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(14, -1);
        if (color != -1 && color2 != -1) {
            this.f54115e = new int[]{color, color2};
        } else {
            this.f54115e = null;
        }
        this.f54116f = typedArrayObtainStyledAttributes.getInteger(17, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setProgress(int i11, long j11) {
        if (j11 <= 0) {
            setProgress(i11);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f54116f, i11);
        valueAnimatorOfInt.addUpdateListener(new a());
        valueAnimatorOfInt.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfInt.setDuration(j11);
        valueAnimatorOfInt.start();
    }

    public void setProgColor(@ColorRes int i11, @ColorRes int i12) {
        this.f54115e = new int[]{ContextCompat.getColor(getContext(), i11), ContextCompat.getColor(getContext(), i12)};
        this.f54112b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f54114d, this.f54115e, (float[]) null, Shader.TileMode.MIRROR));
        invalidate();
    }

    public void setProgColor(@ColorRes int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        this.f54115e = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f54115e[i11] = ContextCompat.getColor(getContext(), iArr[i11]);
        }
        this.f54112b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f54114d, this.f54115e, (float[]) null, Shader.TileMode.MIRROR));
        invalidate();
    }
}
