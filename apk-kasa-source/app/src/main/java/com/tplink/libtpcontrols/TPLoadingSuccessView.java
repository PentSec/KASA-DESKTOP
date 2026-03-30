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
public class TPLoadingSuccessView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f68442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f68443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f68444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f68445g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f68446i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68447k;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f68448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f68449b;

        public a(float f11, float f12) {
            this.f68448a = f11;
            this.f68449b = f12;
        }
    }

    public TPLoadingSuccessView(Context context) {
        this(context, null);
    }

    private void b() {
        this.f68440b = getPaddingLeft() + (getWidth() / 2.0f);
        this.f68441c = getPaddingTop() + (getHeight() / 2.0f);
        this.f68443e = Math.min(getWidth() / 2, getHeight() / 2);
        e();
        d();
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPLoadingSuccessView);
        this.f68447k = typedArrayObtainStyledAttributes.getColor(n.TPLoadingSuccessView_success_color, ContextCompat.getColor(context, f.white));
        typedArrayObtainStyledAttributes.recycle();
    }

    private int f(int i11, boolean z11) {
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
        a aVar = this.f68444f;
        float f11 = aVar.f68448a;
        float f12 = aVar.f68449b;
        a aVar2 = this.f68445g;
        float f13 = aVar2.f68448a;
        int i11 = this.f68439a;
        canvas.drawLine(f11, f12, (i11 / 3.0f) + f13, aVar2.f68449b + (i11 / 3.0f), this.f68442d);
        a aVar3 = this.f68445g;
        float f14 = aVar3.f68448a;
        float f15 = aVar3.f68449b;
        a aVar4 = this.f68446i;
        canvas.drawLine(f14, f15, aVar4.f68448a, aVar4.f68449b, this.f68442d);
    }

    protected void d() {
        Paint paint = new Paint();
        this.f68442d = paint;
        paint.setAntiAlias(true);
        this.f68442d.setStyle(Paint.Style.FILL);
        this.f68442d.setColor(this.f68447k);
        this.f68442d.setStrokeWidth(this.f68439a);
    }

    protected void e() {
        float fCos = (float) (((double) this.f68443e) * 0.5d * Math.cos(Math.toRadians(10.0d)));
        float fSin = (float) (((double) this.f68443e) * 0.5d * Math.sin(Math.toRadians(10.0d)));
        float fSin2 = (float) (((double) this.f68443e) * 0.45d * Math.sin(Math.toRadians(16.0d)));
        float fCos2 = (float) (((double) this.f68443e) * 0.45d * Math.cos(Math.toRadians(16.0d)));
        float fCos3 = (float) (((double) this.f68443e) * 0.7d * Math.cos(Math.toRadians(24.0d)));
        float fSin3 = (float) (((double) this.f68443e) * 0.7d * Math.sin(Math.toRadians(24.0d)));
        this.f68444f = new a(this.f68440b - fCos, this.f68441c - fSin);
        this.f68445g = new a(this.f68440b - fSin2, this.f68441c + fCos2);
        this.f68446i = new a(this.f68440b + fCos3, this.f68441c - fSin3);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b();
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(f(i11, true), f(i12, false));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f68440b = bundle.getFloat("x");
        this.f68441c = bundle.getFloat("y");
        super.onRestoreInstanceState(bundle.getParcelable("instance_state"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instance_state", super.onSaveInstanceState());
        bundle.putFloat("x", this.f68440b);
        bundle.putFloat("y", this.f68441c);
        return bundle;
    }

    public TPLoadingSuccessView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPLoadingSuccessView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68439a = 6;
        this.f68440b = 550.0f;
        this.f68441c = 550.0f;
        this.f68447k = -1;
        c(context, attributeSet);
    }
}
