package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public class CustomView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f3698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f3701d;

    public CustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3698a = Color.parseColor("#E2E2E2");
        this.f3700c = false;
        this.f3701d = false;
    }

    @Override // android.view.View
    protected void onAnimationEnd() {
        super.onAnimationEnd();
        this.f3701d = false;
    }

    @Override // android.view.View
    protected void onAnimationStart() {
        super.onAnimationStart();
        this.f3701d = true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3701d) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        if (z11) {
            setBackgroundColor(this.f3699b);
        } else {
            setBackgroundColor(this.f3698a);
        }
        invalidate();
    }
}
