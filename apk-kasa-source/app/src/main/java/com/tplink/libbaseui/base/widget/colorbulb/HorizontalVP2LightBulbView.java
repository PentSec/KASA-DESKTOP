package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView;

/* JADX INFO: loaded from: classes6.dex */
public class HorizontalVP2LightBulbView extends LightBulbView {
    private int B;
    private int H;

    public HorizontalVP2LightBulbView(@NonNull Context context) {
        super(context);
        this.B = 0;
        this.H = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        this.H = y11;
        this.B = x11;
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setSwitchEnabled(boolean z11) {
        this.f65059d.setEnabled(z11);
    }

    public HorizontalVP2LightBulbView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = 0;
        this.H = 0;
    }

    public HorizontalVP2LightBulbView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.B = 0;
        this.H = 0;
    }
}
