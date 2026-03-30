package com.tplink.iot.view.ipcamera.widget.touchlayout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes5.dex */
public class TouchListenerCardView extends CardView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnTouchListener f55271a;

    public TouchListenerCardView(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.f55271a;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f55271a != null || super.onTouchEvent(motionEvent);
    }

    public void setDispatchEventListener(View.OnTouchListener onTouchListener) {
        this.f55271a = onTouchListener;
    }

    public TouchListenerCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TouchListenerCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
