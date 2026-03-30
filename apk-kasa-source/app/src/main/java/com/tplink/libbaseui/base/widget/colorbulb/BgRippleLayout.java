package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class BgRippleLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Path f64906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f64907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f64908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f64909d;

    public BgRippleLayout(@NonNull Context context) {
        this(context, null);
    }

    private void a() {
        this.f64906a = new Path();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j11) {
        if (!this.f64909d) {
            return super.drawChild(canvas, view, j11);
        }
        int width = getWidth();
        int height = getHeight();
        int iSave = canvas.save();
        this.f64906a.reset();
        if (this.f64908c) {
            float f11 = height;
            this.f64906a.lineTo(0.0f, f11);
            this.f64906a.lineTo(0.0f, this.f64907b);
            Path path = this.f64906a;
            float f12 = this.f64907b;
            float f13 = width;
            path.cubicTo(0.0f, f12, width / 2, f12 - 150.0f, f13, f12);
            this.f64906a.lineTo(f13, f11);
            this.f64906a.lineTo(0.0f, f11);
        } else {
            this.f64906a.lineTo(0.0f, 0.0f);
            float f14 = width;
            this.f64906a.lineTo(f14, 0.0f);
            this.f64906a.lineTo(f14, this.f64907b);
            Path path2 = this.f64906a;
            float f15 = this.f64907b;
            path2.cubicTo(f14, f15, width / 2, f15 - 150.0f, 0.0f, f15);
            this.f64906a.lineTo(0.0f, 0.0f);
        }
        canvas.clipPath(this.f64906a);
        boolean zDrawChild = super.drawChild(canvas, view, j11);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Keep
    public void setAnimValue(float f11) {
        setAlpha(f11);
        if (this.f64908c) {
            f11 = 1.0f - f11;
        }
        this.f64907b = f11 * getHeight();
        invalidate();
    }

    public void setOn(boolean z11) {
        this.f64908c = z11;
    }

    public void setRunning(boolean z11) {
        this.f64909d = z11;
    }

    public BgRippleLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BgRippleLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a();
    }
}
