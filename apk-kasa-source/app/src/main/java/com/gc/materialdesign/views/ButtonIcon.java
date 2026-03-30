package com.gc.materialdesign.views;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import m1.a;

/* JADX INFO: loaded from: classes.dex */
public class ButtonIcon extends ButtonFloat {
    public ButtonIcon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        try {
            setBackground(new ColorDrawable(getResources().getColor(R.color.transparent)));
        } catch (NoSuchMethodError unused) {
            setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        }
        this.f3672i = a.a(2.0f, getResources());
        this.f3673k = a.a(5.0f, getResources());
    }

    @Override // com.gc.materialdesign.views.Button
    protected int b() {
        return this.f3677r;
    }

    @Override // com.gc.materialdesign.views.ButtonFloat, com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f3679v != -1.0f) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(b());
            canvas.drawCircle(this.f3679v, this.f3680w, this.f3681x, paint);
            if (this.f3681x > getHeight() / this.f3673k) {
                this.f3681x += this.f3672i;
            }
            if (this.f3681x >= (getWidth() / 2) - this.f3672i) {
                this.f3679v = -1.0f;
                this.f3680w = -1.0f;
                this.f3681x = getHeight() / this.f3673k;
                View.OnClickListener onClickListener = this.f3675p;
                if (onClickListener != null && this.f3676q) {
                    onClickListener.onClick(this);
                }
            }
            invalidate();
        }
    }

    @Override // com.gc.materialdesign.views.Button, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.f3679v != -1.0f) {
            this.f3679v = getWidth() / 2;
            this.f3680w = getHeight() / 2;
        }
        return zOnTouchEvent;
    }
}
