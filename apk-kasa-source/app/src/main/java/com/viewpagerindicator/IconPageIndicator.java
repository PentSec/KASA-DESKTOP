package com.viewpagerindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes7.dex */
public class IconPageIndicator extends HorizontalScrollView implements PageIndicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f73753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPager f73754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f73755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f73756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73757e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f73758a;

        a(View view) {
            this.f73758a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            IconPageIndicator.this.smoothScrollTo(this.f73758a.getLeft() - ((IconPageIndicator.this.getWidth() - this.f73758a.getWidth()) / 2), 0);
            IconPageIndicator.this.f73756d = null;
        }
    }

    public IconPageIndicator(Context context) {
        this(context, null);
    }

    private void b(int i11) {
        View childAt = this.f73753a.getChildAt(i11);
        Runnable runnable = this.f73756d;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f73756d = aVar;
        post(aVar);
    }

    public void c() {
        this.f73753a.removeAllViews();
        com.viewpagerindicator.a aVar = (com.viewpagerindicator.a) this.f73754b.getAdapter();
        int count = aVar.getCount();
        for (int i11 = 0; i11 < count; i11++) {
            ImageView imageView = new ImageView(getContext(), null, c.vpiIconPageIndicatorStyle);
            imageView.setImageResource(aVar.a(i11));
            this.f73753a.addView(imageView);
        }
        if (this.f73757e > count) {
            this.f73757e = count - 1;
        }
        setCurrentItem(this.f73757e);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f73756d;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f73756d;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73755c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73755c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        setCurrentItem(i11);
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73755c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i11);
        }
    }

    public void setCurrentItem(int i11) {
        ViewPager viewPager = this.f73754b;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        this.f73757e = i11;
        viewPager.setCurrentItem(i11);
        int childCount = this.f73753a.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = this.f73753a.getChildAt(i12);
            boolean z11 = i12 == i11;
            childAt.setSelected(z11);
            if (z11) {
                b(i11);
            }
            i12++;
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f73755c = onPageChangeListener;
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f73754b;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f73754b = viewPager;
        viewPager.setOnPageChangeListener(this);
        c();
    }

    public IconPageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setHorizontalScrollBarEnabled(false);
        b bVar = new b(context, c.vpiIconPageIndicatorStyle);
        this.f73753a = bVar;
        addView(bVar, new FrameLayout.LayoutParams(-2, -1, 17));
    }

    public void setViewPager(ViewPager viewPager, int i11) {
        setViewPager(viewPager);
        setCurrentItem(i11);
    }
}
