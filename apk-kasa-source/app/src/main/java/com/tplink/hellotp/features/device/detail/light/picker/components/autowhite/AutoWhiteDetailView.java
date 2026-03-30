package com.tplink.hellotp.features.device.detail.light.picker.components.autowhite;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import u7.h;

/* JADX INFO: loaded from: classes3.dex */
public class AutoWhiteDetailView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f14014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f14015b;

    public AutoWhiteDetailView(Context context) {
        super(context);
        b(context);
    }

    private void a(Canvas canvas) {
        Drawable drawable = this.f14015b;
        if (drawable != null) {
            drawable.setBounds(this.f14014a);
            this.f14015b.draw(canvas);
        }
    }

    private void b(Context context) {
        this.f14015b = ContextCompat.getDrawable(context, h.auto_white_device_detail);
        this.f14014a = new Rect();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f14014a.set(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        if (z11) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.2f);
        }
    }

    public AutoWhiteDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public AutoWhiteDetailView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context);
    }
}
