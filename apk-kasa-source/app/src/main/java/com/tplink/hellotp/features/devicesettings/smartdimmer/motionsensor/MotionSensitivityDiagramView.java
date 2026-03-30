package com.tplink.hellotp.features.devicesettings.smartdimmer.motionsensor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;
import u7.f;

/* JADX INFO: loaded from: classes3.dex */
public class MotionSensitivityDiagramView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f17391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f17392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f17394f;

    public MotionSensitivityDiagramView(Context context) {
        this(context, null);
    }

    private int a(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void b(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(getResources().getColor(f.detectable_range_color));
        float f11 = this.f17393e;
        if (f11 * 194.0f * f11 >= 19.3d) {
            canvas.drawCircle(this.f17390b / 2, (this.f17389a - g(24.0f)) - (g(this.f17393e * 194.0f) * 0.46875f), g(this.f17393e * 194.0f) * 0.53125f, paint);
            return;
        }
        float fG = g(19.0f);
        float fG2 = g(this.f17393e * 194.0f);
        float f12 = (((fG * fG) + (fG2 * fG2)) / 2.0f) / fG2;
        canvas.drawCircle(this.f17390b / 2, (this.f17389a - g(24.0f)) - (fG2 - f12), f12, paint);
    }

    private void c(Canvas canvas) {
        float fG = g(6.0f);
        float fG2 = g(24.0f);
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(f.off_white));
        paint.setAntiAlias(true);
        paint.setStrokeWidth(fG);
        paint.setStrokeCap(Paint.Cap.ROUND);
        int i11 = this.f17389a;
        canvas.drawLine(fG + 0.0f, i11 - fG2, this.f17390b - fG, i11 - fG2, paint);
    }

    private void d(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(new LinearGradient(this.f17390b / 2, (this.f17389a - g(19.3f)) - g(24.0f), this.f17390b / 2, this.f17389a - g(24.0f), getResources().getColor(f.motion_sensor_top_color), getResources().getColor(f.motion_sensor_bottom_color), Shader.TileMode.CLAMP));
        canvas.drawCircle(this.f17390b / 2, this.f17389a - g(24.0f), g(19.3f), paint);
    }

    private void e(Canvas canvas) {
        float fG = g(38.8f);
        Paint paint = new Paint();
        paint.setTextSize(h(12));
        paint.setColor(getResources().getColor(f.gray_dark));
        paint.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Regular.ttf"));
        paint.getTextBounds("0ft", 0, 3, new Rect());
        canvas.drawText("0ft", (this.f17390b / 2) - (r2.width() / 2), this.f17389a - (r2.height() / 2), paint);
        canvas.drawText("5ft", ((this.f17390b / 2) - (r2.width() / 2)) - fG, this.f17389a - (r2.height() / 2), paint);
        canvas.drawText("5ft", ((this.f17390b / 2) - (r2.width() / 2)) + fG, this.f17389a - (r2.height() / 2), paint);
    }

    private void f(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(g(2.0f));
        paint.setColor(getResources().getColor(f.gray_dark));
        float fG = g(24.0f);
        float fG2 = g(4.0f);
        float fG3 = g(1.0f);
        float fG4 = g(7.76f);
        int i11 = this.f17389a;
        float f11 = fG3 / 2.0f;
        float f12 = ((i11 - fG) - (5.0f * fG4)) + f11;
        float f13 = ((i11 - fG) - (15.0f * fG4)) + f11;
        float f14 = ((i11 - fG) - (fG4 * 25.0f)) + f11;
        int i12 = this.f17390b;
        canvas.drawLine(i12 / 2, i11 - fG, i12 / 2, i11 - g(218.0f), paint);
        paint.setStrokeWidth(g(1.0f));
        int i13 = this.f17390b;
        canvas.drawLine(i13 / 2, f12, (i13 / 2) + fG2, f12, paint);
        int i14 = this.f17390b;
        canvas.drawLine(i14 / 2, f13, (i14 / 2) + fG2, f13, paint);
        int i15 = this.f17390b;
        canvas.drawLine(i15 / 2, f14, (i15 / 2) + fG2, f14, paint);
        Rect rect = new Rect();
        paint.setTextSize(h(12));
        paint.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Regular.ttf"));
        paint.getTextBounds("5ft", 0, 3, rect);
        paint.setColor(getResources().getColor(f.grey));
        float fG5 = g(4.5f);
        canvas.drawText("5ft", (this.f17390b / 2) + fG5, f12 + (rect.height() / 2), paint);
        paint.getTextBounds("15ft", 0, 4, rect);
        canvas.drawText("15ft", (this.f17390b / 2) + fG5, f13 + (rect.height() / 2), paint);
        paint.getTextBounds("25ft", 0, 4, rect);
        canvas.drawText("25ft", (this.f17390b / 2) + fG5, f14 + (rect.height() / 2), paint);
    }

    private float g(float f11) {
        return f11 * this.f17391c;
    }

    private int h(int i11) {
        return this.f17392d ? (i(i11) * this.f17390b) / a(335.0f) : (i(i11) * this.f17389a) / a(223.0f);
    }

    public int i(int i11) {
        return (int) TypedValue.applyDimension(2, i11, getContext().getResources().getDisplayMetrics());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b(canvas);
        f(canvas);
        d(canvas);
        this.f17394f = new Rect(0, this.f17389a - ((int) (g(24.0f) + 0.5f)), this.f17390b, this.f17389a);
        canvas.save();
        canvas.clipRect(this.f17394f);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.drawColor(-1);
        canvas.restore();
        e(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824) {
            int iA = a(320.0f);
            size = mode == Integer.MIN_VALUE ? Math.min(size, iA) : iA;
        }
        if (mode2 != 1073741824) {
            int iA2 = a(223.0f);
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(size2, iA2) : iA2;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f17389a = i12;
        this.f17390b = i11;
        float f11 = i11 / 350.0f;
        float f12 = i12 / 223.0f;
        if (f11 > f12) {
            this.f17391c = f12;
            this.f17392d = false;
        } else {
            this.f17391c = f11;
            this.f17392d = true;
        }
        if (f11 > f12) {
            f11 = f12;
        }
        this.f17391c = f11;
    }

    public void setPercent(float f11) {
        this.f17393e = f11;
        invalidate();
    }

    public MotionSensitivityDiagramView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MotionSensitivityDiagramView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
