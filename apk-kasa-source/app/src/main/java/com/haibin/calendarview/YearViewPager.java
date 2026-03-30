package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.haibin.calendarview.YearRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class YearViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private YearRecyclerView.b f9341d;

    class a extends PagerAdapter {
        a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return YearViewPager.this.f9338a;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (YearViewPager.this.f9339b) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
            YearRecyclerView yearRecyclerView = new YearRecyclerView(YearViewPager.this.getContext());
            viewGroup.addView(yearRecyclerView);
            yearRecyclerView.setup(YearViewPager.this.f9340c);
            yearRecyclerView.setOnMonthSelectedListener(YearViewPager.this.f9341d);
            yearRecyclerView.d(i11 + YearViewPager.this.f9340c.x());
            return yearRecyclerView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }
    }

    public YearViewPager(Context context) {
        this(context, null);
    }

    void e() {
        this.f9338a = (this.f9340c.s() - this.f9340c.x()) + 1;
        if (getAdapter() != null) {
            getAdapter().notifyDataSetChanged();
        }
    }

    final void f() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((YearRecyclerView) getChildAt(i11)).e();
        }
    }

    final void g() {
        this.f9339b = true;
        e();
        this.f9339b = false;
    }

    final void h() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((YearRecyclerView) getChildAt(i11)).f();
        }
    }

    final void i() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            YearRecyclerView yearRecyclerView = (YearRecyclerView) getChildAt(i11);
            yearRecyclerView.g();
            yearRecyclerView.e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9340c.u0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f9340c.u0() && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11) {
        setCurrentItem(i11, false);
    }

    final void setOnMonthSelectedListener(YearRecyclerView.b bVar) {
        this.f9341d = bVar;
    }

    void setup(c cVar) {
        this.f9340c = cVar;
        this.f9338a = (cVar.s() - this.f9340c.x()) + 1;
        setAdapter(new a());
        setCurrentItem(this.f9340c.j().getYear() - this.f9340c.x());
    }

    public YearViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11, boolean z11) {
        if (Math.abs(getCurrentItem() - i11) > 1) {
            super.setCurrentItem(i11, false);
        } else {
            super.setCurrentItem(i11, false);
        }
    }
}
