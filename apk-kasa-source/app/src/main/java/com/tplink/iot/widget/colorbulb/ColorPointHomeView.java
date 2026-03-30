package com.tplink.iot.widget.colorbulb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import og0.b;

/* JADX INFO: loaded from: classes6.dex */
public class ColorPointHomeView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63269g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63270i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f63271k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Bitmap f63272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f63273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f63274q;

    public ColorPointHomeView(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        Paint paint = new Paint();
        this.f63271k = paint;
        paint.setAntiAlias(true);
        this.f63271k.setFilterBitmap(true);
        this.f63272o = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_edit);
        TextPaint textPaint = new TextPaint();
        this.f63273p = textPaint;
        textPaint.setAntiAlias(true);
        this.f63273p.setColor(Color.parseColor("#36444B"));
        this.f63273p.setTextSize(b(context, 12.0f));
        this.f63273p.setTextAlign(Paint.Align.CENTER);
    }

    private int b(Context context, float f11) {
        return (int) TypedValue.applyDimension(2, f11, context.getResources().getDisplayMetrics());
    }

    public int getInnerCircleColor() {
        return this.f63265c;
    }

    public int getOutRingColor() {
        return this.f63263a;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f63271k.setStyle(Paint.Style.STROKE);
        this.f63271k.setStrokeWidth(8.0f);
        this.f63271k.setColor(this.f63264b);
        canvas.drawCircle(this.f63268f, this.f63269g, this.f63267e - 8, this.f63271k);
        this.f63271k.setStyle(Paint.Style.FILL);
        this.f63271k.setColor(this.f63265c);
        canvas.drawCircle(this.f63268f, this.f63269g, this.f63267e - 8, this.f63271k);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode == 0 || mode == Integer.MIN_VALUE || mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            size = this.f63274q;
            if (size == 0) {
                size = b.a(getContext(), 44.0d);
            }
            size2 = size;
        }
        Bitmap bitmap = this.f63272o;
        if (bitmap != null && size < bitmap.getWidth() && this.f63266d == 2) {
            size = this.f63272o.getWidth() + b.a(getContext(), 16.0d);
            size2 = size;
        }
        int iMax = Math.max(size, size2);
        setMeasuredDimension(iMax, iMax);
        int i13 = iMax / 2;
        this.f63269g = i13;
        this.f63268f = i13;
        this.f63267e = i13;
    }

    public void setColorPointColor(int i11, int i12, int i13) {
        this.f63265c = i11;
        this.f63264b = i12;
        this.f63263a = i13;
        invalidate();
    }

    public void setInnerCircleColor(int i11) {
        this.f63265c = i11;
        invalidate();
    }

    public void setOutRingColor(int i11) {
        this.f63263a = i11;
    }

    public void setOutlineColor(int i11) {
        this.f63264b = i11;
        invalidate();
    }

    public void setSelectedStatus(boolean z11) {
        this.f63270i = z11;
        invalidate();
    }

    public void setType(int i11) {
        this.f63266d = i11;
        invalidate();
    }

    public ColorPointHomeView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPointHomeView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63263a = 1821695;
        this.f63264b = -1;
        this.f63265c = -1;
        this.f63266d = 0;
        this.f63270i = false;
        a(context);
    }
}
