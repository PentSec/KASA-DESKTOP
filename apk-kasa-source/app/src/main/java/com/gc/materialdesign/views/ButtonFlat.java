package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import l1.b;
import m1.a;

/* JADX INFO: loaded from: classes.dex */
public class ButtonFlat extends Button {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f3682y;

    public ButtonFlat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.gc.materialdesign.views.Button
    protected int b() {
        return Color.parseColor("#88DDDDDD");
    }

    @Override // com.gc.materialdesign.views.Button
    protected void c() {
        this.f3670f = 36;
        this.f3669e = 88;
        this.f3673k = 3;
        setMinimumHeight(a.a(36, getResources()));
        setMinimumWidth(a.a(this.f3669e, getResources()));
        setBackgroundResource(b.background_transparent);
    }

    @Override // com.gc.materialdesign.views.Button
    public String getText() {
        return this.f3682y.getText().toString();
    }

    @Override // com.gc.materialdesign.views.Button
    public TextView getTextView() {
        return this.f3682y;
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3679v != -1.0f) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(b());
            canvas.drawCircle(this.f3679v, this.f3680w, this.f3681x, paint);
            if (this.f3681x > getHeight() / this.f3673k) {
                this.f3681x += this.f3672i;
            }
            if (this.f3681x >= getWidth()) {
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

    @Override // com.gc.materialdesign.views.Button
    protected void setAttributes(AttributeSet attributeSet) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "text", -1);
        String string = attributeResourceValue != -1 ? getResources().getString(attributeResourceValue) : attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "text");
        if (string != null) {
            TextView textView = new TextView(getContext());
            this.f3682y = textView;
            textView.setText(string.toUpperCase());
            this.f3682y.setTextColor(this.f3677r);
            this.f3682y.setTypeface(null, 1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            this.f3682y.setLayoutParams(layoutParams);
            addView(this.f3682y);
        }
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue2 != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue2));
            return;
        }
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
        this.f3671g = attributeIntValue;
        if (attributeIntValue != -1) {
            setBackgroundColor(attributeIntValue);
        }
    }

    @Override // com.gc.materialdesign.views.Button, android.view.View
    public void setBackgroundColor(int i11) {
        this.f3677r = i11;
        if (isEnabled()) {
            this.f3699b = this.f3677r;
        }
        this.f3682y.setTextColor(i11);
    }

    @Override // com.gc.materialdesign.views.Button
    public void setText(String str) {
        this.f3682y.setText(str.toUpperCase());
    }
}
