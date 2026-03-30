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
import com.haibin.calendarview.CalendarView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class WeekViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    CalendarLayout f9311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9312e;

    private class b extends PagerAdapter {
        private b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
            BaseWeekView baseWeekView = (BaseWeekView) obj;
            baseWeekView.f();
            viewGroup.removeView(baseWeekView);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return WeekViewPager.this.f9309b;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (WeekViewPager.this.f9308a) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
            Calendar calendarF = com.haibin.calendarview.b.f(WeekViewPager.this.f9310c.x(), WeekViewPager.this.f9310c.z(), WeekViewPager.this.f9310c.y(), i11 + 1, WeekViewPager.this.f9310c.S());
            try {
                BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.f9310c.V().getConstructor(Context.class).newInstance(WeekViewPager.this.getContext());
                WeekViewPager weekViewPager = WeekViewPager.this;
                baseWeekView.f9243s = weekViewPager.f9311d;
                baseWeekView.setup(weekViewPager.f9310c);
                baseWeekView.setup(calendarF);
                baseWeekView.setTag(Integer.valueOf(i11));
                baseWeekView.setSelectedCalendar(WeekViewPager.this.f9310c.f9390u0);
                viewGroup.addView(baseWeekView);
                return baseWeekView;
            } catch (Exception e11) {
                e11.printStackTrace();
                return new DefaultWeekView(WeekViewPager.this.getContext());
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view.equals(obj);
        }

        /* synthetic */ b(WeekViewPager weekViewPager, a aVar) {
            this();
        }
    }

    public WeekViewPager(Context context) {
        this(context, null);
    }

    private void h() {
        this.f9309b = com.haibin.calendarview.b.s(this.f9310c.x(), this.f9310c.z(), this.f9310c.y(), this.f9310c.s(), this.f9310c.u(), this.f9310c.t(), this.f9310c.S());
        setAdapter(new b(this, null));
        addOnPageChangeListener(new a());
    }

    private void i() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    final void f() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.H = -1;
            baseWeekView.invalidate();
        }
    }

    final void g() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).invalidate();
        }
    }

    List<Calendar> getCurrentWeekCalendars() {
        c cVar = this.f9310c;
        List<Calendar> listR = com.haibin.calendarview.b.r(cVar.f9392v0, cVar);
        this.f9310c.a(listR);
        return listR;
    }

    void j() {
        this.f9309b = com.haibin.calendarview.b.s(this.f9310c.x(), this.f9310c.z(), this.f9310c.y(), this.f9310c.s(), this.f9310c.u(), this.f9310c.t(), this.f9310c.S());
        i();
    }

    void k(int i11, int i12, int i13, boolean z11, boolean z12) {
        this.f9312e = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        calendar.setCurrentDay(calendar.equals(this.f9310c.j()));
        d.l(calendar);
        c cVar = this.f9310c;
        cVar.f9392v0 = calendar;
        cVar.f9390u0 = calendar;
        cVar.U0();
        q(calendar, z11);
        CalendarView.l lVar = this.f9310c.f9388t0;
        if (lVar != null) {
            lVar.a(calendar, false);
        }
        this.f9310c.getClass();
        this.f9311d.A(com.haibin.calendarview.b.v(calendar, this.f9310c.S()));
    }

    void l() {
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(this.f9310c.f9390u0);
            baseWeekView.invalidate();
        }
    }

    final void m() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.i();
            baseWeekView.requestLayout();
        }
    }

    void n() {
        this.f9308a = true;
        j();
        this.f9308a = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f9312e = true;
        Calendar calendar = this.f9310c.f9390u0;
        q(calendar, false);
        CalendarView.l lVar = this.f9310c.f9388t0;
        if (lVar != null) {
            lVar.a(calendar, false);
        }
        this.f9310c.getClass();
        this.f9311d.A(com.haibin.calendarview.b.v(calendar, this.f9310c.S()));
    }

    void o() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).h();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9310c.t0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f9310c.e(), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f9310c.t0() && super.onTouchEvent(motionEvent);
    }

    void p() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.setSelectedCalendar(this.f9310c.f9390u0);
            baseWeekView.invalidate();
        }
    }

    void q(Calendar calendar, boolean z11) {
        int iU = com.haibin.calendarview.b.u(calendar, this.f9310c.x(), this.f9310c.z(), this.f9310c.y(), this.f9310c.S()) - 1;
        this.f9312e = getCurrentItem() != iU;
        setCurrentItem(iU, z11);
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(iU));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(calendar);
            baseWeekView.invalidate();
        }
    }

    void r() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).q();
        }
    }

    void s() {
        if (this.f9310c.J() == 0) {
            return;
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).r();
        }
    }

    void setup(c cVar) {
        this.f9310c = cVar;
        h();
    }

    final void t() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.j();
            baseWeekView.invalidate();
        }
    }

    void u() {
        if (getAdapter() == null) {
            return;
        }
        int count = getAdapter().getCount();
        int iS = com.haibin.calendarview.b.s(this.f9310c.x(), this.f9310c.z(), this.f9310c.y(), this.f9310c.s(), this.f9310c.u(), this.f9310c.t(), this.f9310c.S());
        this.f9309b = iS;
        if (count != iS) {
            this.f9308a = true;
            getAdapter().notifyDataSetChanged();
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).s();
        }
        this.f9308a = false;
        q(this.f9310c.f9390u0, false);
    }

    void v() {
        this.f9308a = true;
        i();
        this.f9308a = false;
    }

    public WeekViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9312e = false;
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (WeekViewPager.this.getVisibility() != 0) {
                WeekViewPager.this.f9312e = false;
                return;
            }
            if (WeekViewPager.this.f9312e) {
                WeekViewPager.this.f9312e = false;
                return;
            }
            BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.findViewWithTag(Integer.valueOf(i11));
            if (baseWeekView != null) {
                baseWeekView.p(WeekViewPager.this.f9310c.J() != 0 ? WeekViewPager.this.f9310c.f9392v0 : WeekViewPager.this.f9310c.f9390u0, !WeekViewPager.this.f9312e);
                WeekViewPager.this.f9310c.getClass();
            }
            WeekViewPager.this.f9312e = false;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
