package com.gc.materialdesign.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class ScrollView extends android.widget.ScrollView {
    public ScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        for (int i11 = 0; i11 < ((ViewGroup) getChildAt(0)).getChildCount(); i11++) {
            try {
                CustomView customView = (CustomView) ((ViewGroup) getChildAt(0)).getChildAt(i11);
                if (customView.f3700c) {
                    customView.onTouchEvent(motionEvent);
                    return true;
                }
                continue;
            } catch (ClassCastException unused) {
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
