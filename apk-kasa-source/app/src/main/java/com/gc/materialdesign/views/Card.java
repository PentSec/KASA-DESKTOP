package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import l1.b;
import l1.c;

/* JADX INFO: loaded from: classes.dex */
public class Card extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3688e;

    public Card(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3688e = Color.parseColor("#FFFFFF");
        setAttributes(attributeSet);
    }

    protected void setAttributes(AttributeSet attributeSet) {
        setBackgroundResource(b.background_button_rectangle);
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
            return;
        }
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
        if (attributeValue != null) {
            setBackgroundColor(Color.parseColor(attributeValue));
        } else {
            setBackgroundColor(this.f3688e);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3688e = i11;
        if (isEnabled()) {
            this.f3699b = this.f3688e;
        }
        ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(c.shape_bacground)).setColor(this.f3688e);
    }
}
