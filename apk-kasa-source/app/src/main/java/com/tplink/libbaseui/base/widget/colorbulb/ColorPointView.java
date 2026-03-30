package com.tplink.libbaseui.base.widget.colorbulb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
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
import og0.b;
import rz.h;
import rz.k;

/* JADX INFO: loaded from: classes6.dex */
public class ColorPointView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64955g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64956i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f64957k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f64958o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap f64959p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f64960q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f64961r;

    public ColorPointView(Context context, int i11, int i12, int i13, int i14) {
        this(context);
        this.f64961r = i11;
        this.f64949a = i12;
        this.f64950b = i13;
        this.f64951c = i14;
    }

    private void a(Context context) {
        Paint paint = new Paint();
        this.f64958o = paint;
        paint.setAntiAlias(true);
        this.f64958o.setFilterBitmap(true);
        if (this.f64953e == -1) {
            this.f64959p = BitmapFactory.decodeResource(getResources(), h.ic_edit);
        } else {
            this.f64959p = BitmapFactory.decodeResource(getResources(), this.f64953e);
        }
        TextPaint textPaint = new TextPaint();
        this.f64960q = textPaint;
        textPaint.setAntiAlias(true);
        this.f64960q.setColor(Color.parseColor("#36444B"));
        this.f64960q.setTextSize(c(context, 12.0f));
        this.f64960q.setTextAlign(Paint.Align.CENTER);
    }

    private int c(Context context, float f11) {
        return (int) TypedValue.applyDimension(2, f11, context.getResources().getDisplayMetrics());
    }

    public boolean b() {
        return this.f64957k;
    }

    public int getInnerCircleColor() {
        return this.f64951c;
    }

    public int getOutRingColor() {
        return this.f64949a;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f64958o.setStyle(Paint.Style.STROKE);
        this.f64958o.setStrokeWidth(8.0f);
        this.f64958o.setColor(this.f64950b);
        canvas.drawCircle(this.f64955g, this.f64956i, this.f64954f - 20, this.f64958o);
        this.f64958o.setStyle(Paint.Style.FILL);
        this.f64958o.setColor(this.f64951c);
        canvas.drawCircle(this.f64955g, this.f64956i, this.f64954f - 20, this.f64958o);
        int i11 = this.f64952d;
        if (i11 == 1) {
            canvas.drawText("Auto", this.f64955g, (int) (((getHeight() - (this.f64960q.descent() - this.f64960q.ascent())) / 2.0f) - this.f64960q.ascent()), this.f64960q);
        } else if ((i11 == 2 && b()) || this.f64952d == 3) {
            canvas.drawBitmap(this.f64959p, (getWidth() - this.f64959p.getWidth()) / 2, (getHeight() - this.f64959p.getHeight()) / 2, this.f64958o);
        }
        if (this.f64957k) {
            this.f64958o.setStyle(Paint.Style.STROKE);
            this.f64958o.setStrokeWidth(6.0f);
            this.f64958o.setColor(this.f64949a);
            canvas.drawCircle(this.f64955g, this.f64956i, this.f64954f - 6, this.f64958o);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode == 0 || mode == Integer.MIN_VALUE || mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            size = this.f64961r;
            if (size == 0) {
                size = b.a(getContext(), 44.0d);
            }
            size2 = size;
        }
        Bitmap bitmap = this.f64959p;
        if (bitmap != null && size < bitmap.getWidth() && this.f64952d == 2) {
            size = this.f64959p.getWidth() + b.a(getContext(), 16.0d);
            size2 = size;
        }
        int iMax = Math.max(size, size2);
        setMeasuredDimension(iMax, iMax);
        int i13 = iMax / 2;
        this.f64956i = i13;
        this.f64955g = i13;
        this.f64954f = i13;
    }

    public void setColorPointColor(int i11, int i12, int i13) {
        this.f64951c = i11;
        this.f64950b = i12;
        this.f64949a = i13;
        invalidate();
    }

    public void setInnerCircleColor(int i11) {
        this.f64951c = i11;
        invalidate();
    }

    public void setOutRingColor(int i11) {
        this.f64949a = i11;
    }

    public void setOutlineColor(int i11) {
        this.f64950b = i11;
        invalidate();
    }

    public void setSelectedStatus(boolean z11) {
        this.f64957k = z11;
        invalidate();
    }

    public void setType(int i11) {
        this.f64952d = i11;
        invalidate();
    }

    public ColorPointView(Context context, int i11, int i12, int i13) {
        this(context);
        this.f64961r = i11;
        this.f64949a = i12;
        this.f64951c = i13;
    }

    public ColorPointView(Context context) {
        this(context, null);
    }

    public ColorPointView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPointView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64949a = 1821695;
        this.f64950b = -1315861;
        this.f64951c = -1;
        this.f64952d = 0;
        this.f64953e = -1;
        this.f64957k = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.ColorPointView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f64949a = typedArrayObtainStyledAttributes.getColor(k.ColorPointView_outRingColor, this.f64949a);
            this.f64950b = typedArrayObtainStyledAttributes.getColor(k.ColorPointView_outlineColor, this.f64950b);
            this.f64951c = typedArrayObtainStyledAttributes.getColor(k.ColorPointView_innerCircleColor, this.f64951c);
            this.f64952d = typedArrayObtainStyledAttributes.getInt(k.ColorPointView_enumStyle, this.f64952d);
            this.f64953e = typedArrayObtainStyledAttributes.getResourceId(k.ColorPointView_innerIcon, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
        a(context);
    }
}
