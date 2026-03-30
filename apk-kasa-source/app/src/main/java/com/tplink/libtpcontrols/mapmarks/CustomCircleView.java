package com.tplink.libtpcontrols.mapmarks;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcontrols.f;

/* JADX INFO: loaded from: classes6.dex */
public class CustomCircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f68852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f68854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f68855e;

    public CustomCircleView(Context context) {
        super(context);
    }

    private void a(Context context) {
        this.f68851a = ContextCompat.getColor(context, f.teal_transparency_30);
        Paint paint = new Paint();
        this.f68852b = paint;
        paint.setColor(this.f68851a);
        this.f68852b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f68853c, this.f68854d, this.f68855e, this.f68852b);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.f68853c = size / 2.0f;
        this.f68854d = size2 / 2.0f;
    }

    public void setCircleRadius(float f11) {
        this.f68855e = f11;
        postInvalidate();
    }

    public CustomCircleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public CustomCircleView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context);
    }
}
