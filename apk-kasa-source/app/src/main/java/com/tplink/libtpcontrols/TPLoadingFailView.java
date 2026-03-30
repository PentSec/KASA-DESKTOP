package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes6.dex */
public class TPLoadingFailView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f68436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f68437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68438f;

    public TPLoadingFailView(Context context) {
        this(context, null);
    }

    private void b() {
        this.f68434b = getPaddingLeft() + (getWidth() / 2.0f);
        this.f68435c = getPaddingTop() + (getHeight() / 2.0f);
        this.f68436d = this.f68434b * 0.5f;
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPLoadingFailView);
        this.f68438f = typedArrayObtainStyledAttributes.getColor(n.TPLoadingFailView_fail_color, ContextCompat.getColor(context, f.white));
        typedArrayObtainStyledAttributes.recycle();
    }

    private int e(int i11, boolean z11) {
        int paddingTop;
        int paddingBottom;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (z11) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i12 = paddingTop + paddingBottom;
        if (mode == 1073741824) {
            return size;
        }
        int suggestedMinimumWidth = (z11 ? getSuggestedMinimumWidth() : getSuggestedMinimumHeight()) + i12;
        return mode == Integer.MIN_VALUE ? z11 ? Math.max(suggestedMinimumWidth, size) : Math.min(suggestedMinimumWidth, size) : suggestedMinimumWidth;
    }

    protected void a(Canvas canvas) {
        float f11 = this.f68434b;
        float f12 = this.f68436d;
        float f13 = this.f68435c;
        canvas.drawLine(f11 - f12, f13 - f12, f11 + f12, f13 + f12, this.f68437e);
        float f14 = this.f68434b;
        float f15 = this.f68436d;
        float f16 = this.f68435c;
        canvas.drawLine(f14 - f15, f16 + f15, f14 + f15, f16 - f15, this.f68437e);
    }

    protected void d() {
        Paint paint = new Paint();
        this.f68437e = paint;
        paint.setAntiAlias(true);
        this.f68437e.setStyle(Paint.Style.FILL);
        this.f68437e.setColor(this.f68438f);
        this.f68437e.setStrokeWidth(this.f68433a);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b();
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(e(i11, true), e(i12, false));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f68434b = bundle.getFloat("x");
        this.f68435c = bundle.getFloat("y");
        this.f68436d = bundle.getFloat("rect_radius_width");
        super.onRestoreInstanceState(bundle.getParcelable("instance_state"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instance_state", super.onSaveInstanceState());
        bundle.putFloat("x", this.f68434b);
        bundle.putFloat("y", this.f68435c);
        bundle.putFloat("rect_radius_width", this.f68436d);
        return bundle;
    }

    public TPLoadingFailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPLoadingFailView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68433a = 6;
        this.f68434b = 550.0f;
        this.f68435c = 550.0f;
        this.f68436d = 50.0f;
        this.f68438f = -1;
        c(context, attributeSet);
        d();
    }
}
