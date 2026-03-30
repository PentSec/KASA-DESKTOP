package com.gc.materialdesign.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import l1.b;
import m1.a;

/* JADX INFO: loaded from: classes.dex */
public class ButtonRectangle extends Button {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f3687y;

    public ButtonRectangle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    @Override // com.gc.materialdesign.views.Button
    protected void c() {
        this.f3669e = 80;
        this.f3670f = 36;
        this.f3671g = b.background_button_rectangle;
        super.c();
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3679v != -1.0f) {
            canvas.drawBitmap(a(), new Rect(0, 0, getWidth() - a.a(6.0f, getResources()), getHeight() - a.a(7.0f, getResources())), new Rect(a.a(6.0f, getResources()), a.a(6.0f, getResources()), getWidth() - a.a(6.0f, getResources()), getHeight() - a.a(7.0f, getResources())), (Paint) null);
            invalidate();
        }
    }

    @Override // com.gc.materialdesign.views.Button
    protected void setAttributes(AttributeSet attributeSet) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            this.f3671g = attributeIntValue;
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
            }
        }
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "padding");
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "text", -1);
        String string = attributeResourceValue2 != -1 ? getResources().getString(attributeResourceValue2) : attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "text");
        if (string != null) {
            TextView textView = new TextView(getContext());
            this.f3687y = textView;
            textView.setText(string);
            this.f3687y.setTextColor(-1);
            this.f3687y.setTypeface(null, 1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            layoutParams.setMargins(a.a(5.0f, getResources()), a.a(5.0f, getResources()), a.a(5.0f, getResources()), a.a(5.0f, getResources()));
            this.f3687y.setLayoutParams(layoutParams);
            addView(this.f3687y);
            int attributeResourceValue3 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColor", -1);
            if (attributeResourceValue3 != -1) {
                this.f3687y.setTextColor(attributeResourceValue3);
            } else {
                int attributeIntValue2 = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "textColor", -1);
                if (attributeIntValue2 != -1) {
                    this.f3687y.setTextColor(attributeIntValue2);
                }
            }
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize});
            float dimension = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
            typedArrayObtainStyledAttributes.recycle();
            if (dimension != -1.0f) {
                this.f3687y.setTextSize(dimension);
            }
        }
        this.f3672i = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/res-auto", "rippleSpeed", a.a(6.0f, getResources()));
    }
}
