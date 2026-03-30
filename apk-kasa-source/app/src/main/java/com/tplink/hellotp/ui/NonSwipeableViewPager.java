package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class NonSwipeableViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f22079a;

    public class a extends Scroller {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f22080a;

        public a(Context context, Interpolator interpolator) {
            super(context, interpolator);
            this.f22080a = 1.0d;
        }

        public void a(double d11) {
            this.f22080a = d11;
        }

        @Override // android.widget.Scroller
        public void startScroll(int i11, int i12, int i13, int i14, int i15) {
            super.startScroll(i11, i12, i13, i14, (int) (((double) i15) * this.f22080a));
        }
    }

    public NonSwipeableViewPager(Context context) {
        super(context);
        this.f22079a = null;
        a();
    }

    private void a() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            Field declaredField2 = ViewPager.class.getDeclaredField("sInterpolator");
            declaredField2.setAccessible(true);
            a aVar = new a(getContext(), (Interpolator) declaredField2.get(null));
            this.f22079a = aVar;
            declaredField.set(this, aVar);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i11) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setScrollDurationFactor(double d11) {
        this.f22079a.a(d11);
    }

    public NonSwipeableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22079a = null;
        a();
    }
}
