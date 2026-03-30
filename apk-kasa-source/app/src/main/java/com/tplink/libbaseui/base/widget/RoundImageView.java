package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes6.dex */
public class RoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f64730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f64731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Path f64732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f64733d;

    public RoundImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            float f11 = this.f64730a;
            float f12 = this.f64733d;
            if (f11 > f12 && this.f64731b > f12) {
                this.f64732c.moveTo(f12, 0.0f);
                this.f64732c.lineTo(this.f64730a - this.f64733d, 0.0f);
                Path path = this.f64732c;
                float f13 = this.f64730a;
                path.quadTo(f13, 0.0f, f13, this.f64733d);
                this.f64732c.lineTo(this.f64730a, this.f64731b - this.f64733d);
                Path path2 = this.f64732c;
                float f14 = this.f64730a;
                float f15 = this.f64731b;
                path2.quadTo(f14, f15, f14 - this.f64733d, f15);
                this.f64732c.lineTo(this.f64733d, this.f64731b);
                Path path3 = this.f64732c;
                float f16 = this.f64731b;
                path3.quadTo(0.0f, f16, 0.0f, f16 - this.f64733d);
                this.f64732c.lineTo(0.0f, this.f64733d);
                this.f64732c.quadTo(0.0f, 0.0f, this.f64733d, 0.0f);
                canvas.clipPath(this.f64732c);
            }
            super.onDraw(canvas);
        } catch (Exception unused) {
            qb0.a.b("onDraw Exception");
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f64730a = getWidth();
        this.f64731b = getHeight();
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64732c = new Path();
        this.f64733d = wb0.a.a(context, 10.0f);
    }
}
