package com.tplink.hellotp.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class CustomView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f22059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f22060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f22062d;

    public CustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22059a = Color.parseColor("#E2E2E2");
        this.f22061c = false;
        this.f22062d = false;
    }

    @Override // android.view.View
    protected void onAnimationEnd() {
        super.onAnimationEnd();
        this.f22062d = false;
    }

    @Override // android.view.View
    protected void onAnimationStart() {
        super.onAnimationStart();
        this.f22062d = true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f22062d) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        if (z11) {
            setBackgroundColor(this.f22060b);
        } else {
            setBackgroundColor(this.f22059a);
        }
        invalidate();
    }
}
