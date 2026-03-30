package com.viewpagerindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes7.dex */
public class TabPageIndicator extends HorizontalScrollView implements PageIndicator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final CharSequence f73773i = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f73774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.OnClickListener f73775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.viewpagerindicator.b f73776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewPager f73777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewPager.OnPageChangeListener f73778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f73779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f73780g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentItem = TabPageIndicator.this.f73777d.getCurrentItem();
            int iB = ((d) view).b();
            TabPageIndicator.this.f73777d.setCurrentItem(iB);
            if (currentItem == iB) {
                TabPageIndicator.b(TabPageIndicator.this);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f73782a;

        b(View view) {
            this.f73782a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            TabPageIndicator.this.smoothScrollTo(this.f73782a.getLeft() - ((TabPageIndicator.this.getWidth() - this.f73782a.getWidth()) / 2), 0);
            TabPageIndicator.this.f73774a = null;
        }
    }

    public interface c {
    }

    private class d extends TextView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f73784a;

        public d(Context context) {
            super(context, null, com.viewpagerindicator.c.vpiTabPageIndicatorStyle);
        }

        public int b() {
            return this.f73784a;
        }

        @Override // android.widget.TextView, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            if (TabPageIndicator.this.f73779f <= 0 || getMeasuredWidth() <= TabPageIndicator.this.f73779f) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(TabPageIndicator.this.f73779f, 1073741824), i12);
        }
    }

    public TabPageIndicator(Context context) {
        this(context, null);
    }

    static /* synthetic */ c b(TabPageIndicator tabPageIndicator) {
        tabPageIndicator.getClass();
        return null;
    }

    private void e(int i11, CharSequence charSequence, int i12) {
        d dVar = new d(getContext());
        dVar.f73784a = i11;
        dVar.setFocusable(true);
        dVar.setOnClickListener(this.f73775b);
        dVar.setText(charSequence);
        if (i12 != 0) {
            dVar.setCompoundDrawablesWithIntrinsicBounds(i12, 0, 0, 0);
        }
        this.f73776c.addView(dVar, new LinearLayout.LayoutParams(0, -1, 1.0f));
    }

    private void f(int i11) {
        View childAt = this.f73776c.getChildAt(i11);
        Runnable runnable = this.f73774a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        b bVar = new b(childAt);
        this.f73774a = bVar;
        post(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void g() {
        this.f73776c.removeAllViews();
        PagerAdapter adapter = this.f73777d.getAdapter();
        com.viewpagerindicator.a aVar = adapter instanceof com.viewpagerindicator.a ? (com.viewpagerindicator.a) adapter : null;
        int count = adapter.getCount();
        for (int i11 = 0; i11 < count; i11++) {
            CharSequence pageTitle = adapter.getPageTitle(i11);
            if (pageTitle == null) {
                pageTitle = f73773i;
            }
            e(i11, pageTitle, aVar != null ? aVar.a(i11) : 0);
        }
        if (this.f73780g > count) {
            this.f73780g = count - 1;
        }
        setCurrentItem(this.f73780g);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f73774a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f73774a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        boolean z11 = mode == 1073741824;
        setFillViewport(z11);
        int childCount = this.f73776c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f73779f = -1;
        } else if (childCount > 2) {
            this.f73779f = (int) (View.MeasureSpec.getSize(i11) * 0.4f);
        } else {
            this.f73779f = View.MeasureSpec.getSize(i11) / 2;
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i11, i12);
        int measuredWidth2 = getMeasuredWidth();
        if (!z11 || measuredWidth == measuredWidth2) {
            return;
        }
        setCurrentItem(this.f73780g);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73778e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73778e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        setCurrentItem(i11);
        ViewPager.OnPageChangeListener onPageChangeListener = this.f73778e;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i11);
        }
    }

    public void setCurrentItem(int i11) {
        ViewPager viewPager = this.f73777d;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        this.f73780g = i11;
        viewPager.setCurrentItem(i11);
        int childCount = this.f73776c.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = this.f73776c.getChildAt(i12);
            boolean z11 = i12 == i11;
            childAt.setSelected(z11);
            if (z11) {
                f(i11);
            }
            i12++;
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f73778e = onPageChangeListener;
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f73777d;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f73777d = viewPager;
        viewPager.setOnPageChangeListener(this);
        g();
    }

    public TabPageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73775b = new a();
        setHorizontalScrollBarEnabled(false);
        com.viewpagerindicator.b bVar = new com.viewpagerindicator.b(context, com.viewpagerindicator.c.vpiTabPageIndicatorStyle);
        this.f73776c = bVar;
        addView(bVar, new ViewGroup.LayoutParams(-2, -1));
    }

    public void setViewPager(ViewPager viewPager, int i11) {
        setViewPager(viewPager);
        setCurrentItem(i11);
    }

    public void setOnTabReselectedListener(c cVar) {
    }
}
