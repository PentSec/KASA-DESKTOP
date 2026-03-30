package com.gc.materialdesign.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import l1.b;
import m1.a;

/* JADX INFO: loaded from: classes.dex */
public class ButtonFloatSmall extends ButtonFloat {
    public ButtonFloatSmall(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3684z = 20;
        this.f3683y = 20;
        c();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a.a(this.f3683y, getResources()), a.a(this.f3683y, getResources()));
        layoutParams.addRule(13, -1);
        this.A.setLayoutParams(layoutParams);
    }

    @Override // com.gc.materialdesign.views.ButtonFloat, com.gc.materialdesign.views.Button
    protected void c() {
        this.f3672i = a.a(2.0f, getResources());
        this.f3673k = 10;
        setMinimumHeight(a.a(this.f3684z * 2, getResources()));
        setMinimumWidth(a.a(this.f3684z * 2, getResources()));
        setBackgroundResource(b.background_button_float);
    }
}
