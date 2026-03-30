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
import com.tplink.iot.widget.calendarView.CalendarView;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public final class WeekViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f62996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f62998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeZone f62999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    CalendarLayout f63000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f63001f;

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
            return WeekViewPager.this.f62997b;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (WeekViewPager.this.f62996a) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
            Calendar calendarF = com.tplink.iot.widget.calendarView.b.f(WeekViewPager.this.f62998c.x(), WeekViewPager.this.f62998c.z(), WeekViewPager.this.f62998c.y(), i11 + 1, WeekViewPager.this.f62998c.R(), WeekViewPager.this.f62999d);
            try {
                BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.f62998c.U().getConstructor(Context.class).newInstance(WeekViewPager.this.getContext());
                WeekViewPager weekViewPager = WeekViewPager.this;
                baseWeekView.f62924v = weekViewPager.f63000e;
                baseWeekView.setup(weekViewPager.f62998c);
                baseWeekView.setup(calendarF);
                baseWeekView.setTag(Integer.valueOf(i11));
                baseWeekView.setTimeZone(WeekViewPager.this.f62999d);
                baseWeekView.setSelectedCalendar(WeekViewPager.this.f62998c.f63087x0);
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

    private void i() {
        this.f62997b = com.tplink.iot.widget.calendarView.b.q(this.f62998c.x(), this.f62998c.z(), this.f62998c.y(), this.f62998c.s(), this.f62998c.u(), this.f62998c.t(), this.f62998c.R(), this.f62999d);
        setAdapter(new b(this, null));
        addOnPageChangeListener(new a());
    }

    private void j() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    final void g() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.I = -1;
            baseWeekView.invalidate();
        }
    }

    List<Calendar> getCurrentWeekCalendars() {
        c cVar = this.f62998c;
        List<Calendar> listP = com.tplink.iot.widget.calendarView.b.p(cVar.f63089y0, cVar, this.f62999d);
        this.f62998c.a(listP);
        return listP;
    }

    final void h() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).invalidate();
        }
    }

    void k() {
        this.f62997b = com.tplink.iot.widget.calendarView.b.q(this.f62998c.x(), this.f62998c.z(), this.f62998c.y(), this.f62998c.s(), this.f62998c.u(), this.f62998c.t(), this.f62998c.R(), this.f62999d);
        j();
    }

    void l(int i11, int i12, int i13, boolean z11, boolean z12) {
        this.f63001f = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        calendar.setCurrentDay(calendar.equals(this.f62998c.j()));
        c cVar = this.f62998c;
        cVar.f63089y0 = calendar;
        cVar.f63087x0 = calendar;
        cVar.U0();
        t(calendar, z11);
        CalendarView.o oVar = this.f62998c.f63083v0;
        if (oVar != null) {
            oVar.a(calendar, false);
        }
        CalendarView.m mVar = this.f62998c.f63081u0;
        if (mVar != null && z12) {
            mVar.b(calendar, false);
        }
        this.f63000e.A(com.tplink.iot.widget.calendarView.b.s(calendar, this.f62998c.R(), this.f62999d));
    }

    void m(boolean z11) {
        this.f63001f = true;
        int iR = com.tplink.iot.widget.calendarView.b.r(this.f62998c.j(), this.f62998c.x(), this.f62998c.z(), this.f62998c.y(), this.f62998c.R(), this.f62999d) - 1;
        if (getCurrentItem() == iR) {
            this.f63001f = false;
        }
        setCurrentItem(iR, z11);
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(iR));
        if (baseWeekView != null) {
            baseWeekView.p(this.f62998c.j(), false);
            baseWeekView.setSelectedCalendar(this.f62998c.j());
            baseWeekView.invalidate();
        }
        if (this.f62998c.f63081u0 != null && getVisibility() == 0) {
            c cVar = this.f62998c;
            cVar.f63081u0.b(cVar.f63087x0, false);
        }
        if (getVisibility() == 0) {
            c cVar2 = this.f62998c;
            cVar2.f63083v0.a(cVar2.j(), false);
        }
        this.f63000e.A(com.tplink.iot.widget.calendarView.b.s(this.f62998c.j(), this.f62998c.R(), this.f62999d));
    }

    void n() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).q();
        }
    }

    void o() {
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(this.f62998c.f63087x0);
            baseWeekView.invalidate();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f62998c.s0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f62998c.e(), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f62998c.s0() && super.onTouchEvent(motionEvent);
    }

    final void p() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.i();
            baseWeekView.requestLayout();
        }
    }

    void q() {
        this.f62996a = true;
        k();
        this.f62996a = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f63001f = true;
        Calendar calendar = this.f62998c.f63087x0;
        t(calendar, false);
        CalendarView.o oVar = this.f62998c.f63083v0;
        if (oVar != null) {
            oVar.a(calendar, false);
        }
        CalendarView.m mVar = this.f62998c.f63081u0;
        if (mVar != null) {
            mVar.b(calendar, false);
        }
        this.f63000e.A(com.tplink.iot.widget.calendarView.b.s(calendar, this.f62998c.R(), this.f62999d));
    }

    void r() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).h();
        }
    }

    void s() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.setSelectedCalendar(this.f62998c.f63087x0);
            baseWeekView.invalidate();
        }
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f62999d = timeZone;
    }

    void setup(c cVar) {
        this.f62998c = cVar;
        i();
    }

    void t(Calendar calendar, boolean z11) {
        int iR = com.tplink.iot.widget.calendarView.b.r(calendar, this.f62998c.x(), this.f62998c.z(), this.f62998c.y(), this.f62998c.R(), this.f62999d) - 1;
        this.f63001f = getCurrentItem() != iR;
        setCurrentItem(iR, z11);
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(iR));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(calendar);
            baseWeekView.invalidate();
        }
    }

    void u() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).r();
        }
    }

    void v() {
        if (this.f62998c.I() == 0) {
            return;
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).s();
        }
    }

    final void w() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i11);
            baseWeekView.j();
            baseWeekView.invalidate();
        }
    }

    void x() {
        if (getAdapter() == null) {
            return;
        }
        int count = getAdapter().getCount();
        int iQ = com.tplink.iot.widget.calendarView.b.q(this.f62998c.x(), this.f62998c.z(), this.f62998c.y(), this.f62998c.s(), this.f62998c.u(), this.f62998c.t(), this.f62998c.R(), this.f62999d);
        this.f62997b = iQ;
        if (count != iQ) {
            this.f62996a = true;
            getAdapter().notifyDataSetChanged();
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseWeekView) getChildAt(i11)).t();
        }
        this.f62996a = false;
        t(this.f62998c.f63087x0, false);
    }

    void y() {
        this.f62996a = true;
        j();
        this.f62996a = false;
    }

    public WeekViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62999d = TimeZone.getDefault();
        this.f63001f = false;
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (WeekViewPager.this.getVisibility() != 0) {
                WeekViewPager.this.f63001f = false;
                return;
            }
            if (WeekViewPager.this.f63001f) {
                WeekViewPager.this.f63001f = false;
                return;
            }
            BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.findViewWithTag(Integer.valueOf(i11));
            if (baseWeekView != null) {
                baseWeekView.p(WeekViewPager.this.f62998c.I() != 0 ? WeekViewPager.this.f62998c.f63089y0 : WeekViewPager.this.f62998c.f63087x0, !WeekViewPager.this.f63001f);
                WeekViewPager.this.f62998c.getClass();
            }
            WeekViewPager.this.f63001f = false;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
