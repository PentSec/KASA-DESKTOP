package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class CircularProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f68075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f68077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f68079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68080g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f68081i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f68082k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68083o;

    public CircularProgressBar(Context context) {
        this(context, null);
    }

    public int getCircleColor() {
        return this.f68076c;
    }

    public int getCircleProgressColor() {
        return this.f68078e;
    }

    public float getCircleStrokeWidth() {
        return this.f68077d;
    }

    public float getProgressStrokeWidth() {
        return this.f68079f;
    }

    public float getProgressValue() {
        return this.f68080g;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int iMin = Math.min(width, height);
        float f11 = width / 2.0f;
        float f12 = height / 2.0f;
        float f13 = this.f68083o ? ((iMin / 2.0f) - (this.f68079f / 2.0f)) - 15.0f : (iMin / 2.0f) - (this.f68079f / 2.0f);
        this.f68074a.setStrokeWidth(this.f68077d);
        this.f68074a.setStyle(Paint.Style.STROKE);
        this.f68074a.setColor(this.f68076c);
        this.f68074a.setAntiAlias(true);
        canvas.drawCircle(f11, f12, f13, this.f68074a);
        if (this.f68081i) {
            if (this.f68083o) {
                this.f68074a.setStrokeWidth(0.0f);
                this.f68074a.setStyle(Paint.Style.FILL);
                this.f68074a.setColor(this.f68078e);
                this.f68074a.setAntiAlias(true);
                canvas.drawCircle(f11, f12 - f13, this.f68079f / 2.0f, this.f68074a);
            }
            this.f68074a.setStrokeWidth(this.f68079f);
            this.f68074a.setStyle(Paint.Style.STROKE);
            this.f68074a.setColor(this.f68078e);
            this.f68074a.setAntiAlias(true);
            this.f68075b.set(f11 - f13, f12 - f13, f11 + f13, f12 + f13);
            canvas.drawArc(this.f68075b, 270.0f, this.f68080g * 360.0f, false, this.f68074a);
            if (this.f68082k) {
                double radians = (float) Math.toRadians(this.f68080g * 360.0f);
                float fSin = f11 + (((float) Math.sin(radians)) * f13);
                float fCos = f12 - (f13 * ((float) Math.cos(radians)));
                this.f68074a.setStrokeWidth(0.0f);
                this.f68074a.setStyle(Paint.Style.FILL);
                this.f68074a.setColor(this.f68078e);
                this.f68074a.setAntiAlias(true);
                canvas.drawCircle(fSin, fCos, (this.f68079f / 2.0f) + 15.0f, this.f68074a);
            }
        }
    }

    public void setCircleColor(int i11) {
        this.f68076c = i11;
        invalidate();
    }

    public void setCircleProgressColor(int i11) {
        this.f68078e = i11;
        invalidate();
    }

    public void setCircleStrokeWidth(float f11) {
        this.f68077d = f11;
        invalidate();
    }

    public void setMarkerEnabled(boolean z11) {
        this.f68082k = z11;
        invalidate();
    }

    public void setProgressEnabled(boolean z11) {
        this.f68081i = z11;
        invalidate();
    }

    public void setProgressStrokeWidth(float f11) {
        this.f68079f = Math.max(f11, this.f68077d);
        invalidate();
    }

    public void setProgressValue(float f11) {
        if (f11 < 0.0f) {
            this.f68080g = 0.0f;
        } else if (f11 > 1.0f) {
            this.f68080g = 1.0f;
        } else {
            this.f68080g = f11;
        }
        invalidate();
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68074a = new Paint();
        this.f68075b = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.CircularProgressBar);
        this.f68076c = typedArrayObtainStyledAttributes.getColor(n.CircularProgressBar_circleColor, 0);
        this.f68078e = typedArrayObtainStyledAttributes.getColor(n.CircularProgressBar_progressColor, 0);
        this.f68077d = typedArrayObtainStyledAttributes.getDimension(n.CircularProgressBar_circleStrokeWidth, 5.0f);
        this.f68079f = typedArrayObtainStyledAttributes.getDimension(n.CircularProgressBar_progressStrokeWidth, 5.0f);
        this.f68080g = typedArrayObtainStyledAttributes.getFloat(n.CircularProgressBar_progressValue, 0.0f);
        this.f68081i = typedArrayObtainStyledAttributes.getBoolean(n.CircularProgressBar_progressEnabled, false);
        this.f68082k = typedArrayObtainStyledAttributes.getBoolean(n.CircularProgressBar_markerEnabled, true);
        this.f68083o = typedArrayObtainStyledAttributes.getBoolean(n.CircularProgressBar_startPointEnabled, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
