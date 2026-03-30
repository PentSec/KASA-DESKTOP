package com.tplink.iot.view.ipcamera.play;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.booking.rtlviewpager.RtlViewPager;

/* JADX INFO: loaded from: classes5.dex */
public class EasyViewPager extends RtlViewPager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52207d;

    public EasyViewPager(@NonNull Context context) {
        super(context);
        this.f52207d = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f52207d) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f52207d) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.booking.rtlviewpager.RtlViewPager, androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11) {
        super.setCurrentItem(i11, this.f52207d);
    }

    public void setScroll(boolean z11) {
        this.f52207d = z11;
    }

    public EasyViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f52207d = true;
    }
}
