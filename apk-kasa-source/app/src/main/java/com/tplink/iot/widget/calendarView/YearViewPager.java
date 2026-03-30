package com.tplink.iot.widget.calendarView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.tplink.iot.widget.calendarView.YearRecyclerView;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public final class YearViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f63029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f63030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private YearRecyclerView.b f63031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeZone f63032e;

    class a extends PagerAdapter {
        a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return YearViewPager.this.f63028a;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (YearViewPager.this.f63029b) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
            YearRecyclerView yearRecyclerView = new YearRecyclerView(YearViewPager.this.getContext());
            viewGroup.addView(yearRecyclerView);
            yearRecyclerView.setup(YearViewPager.this.f63030c);
            yearRecyclerView.setOnMonthSelectedListener(YearViewPager.this.f63031d);
            yearRecyclerView.setTimeZone(YearViewPager.this.f63032e);
            yearRecyclerView.d(i11 + YearViewPager.this.f63030c.x());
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

    void f() {
        this.f63028a = (this.f63030c.s() - this.f63030c.x()) + 1;
        if (getAdapter() != null) {
            getAdapter().notifyDataSetChanged();
        }
    }

    void g(int i11, boolean z11) {
        setCurrentItem(i11 - this.f63030c.x(), z11);
    }

    final void h() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((YearRecyclerView) getChildAt(i11)).e();
        }
    }

    final void i() {
        this.f63029b = true;
        f();
        this.f63029b = false;
    }

    final void j() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((YearRecyclerView) getChildAt(i11)).f();
        }
    }

    final void k() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            YearRecyclerView yearRecyclerView = (YearRecyclerView) getChildAt(i11);
            yearRecyclerView.g();
            yearRecyclerView.e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f63030c.t0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f63030c.t0() && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11) {
        setCurrentItem(i11, false);
    }

    final void setOnMonthSelectedListener(YearRecyclerView.b bVar) {
        this.f63031d = bVar;
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f63032e = timeZone;
    }

    void setup(c cVar) {
        this.f63030c = cVar;
        this.f63028a = (cVar.s() - this.f63030c.x()) + 1;
        setAdapter(new a());
        setCurrentItem(this.f63030c.j().getYear() - this.f63030c.x());
    }

    public YearViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63032e = TimeZone.getDefault();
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
