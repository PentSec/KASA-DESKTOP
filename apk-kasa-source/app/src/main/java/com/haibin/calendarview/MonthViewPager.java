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
public final class MonthViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CalendarLayout f9301g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    WeekViewPager f9302i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    WeekBar f9303k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9304o;

    private final class b extends PagerAdapter {
        private b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
            BaseView baseView = (BaseView) obj;
            baseView.f();
            viewGroup.removeView(baseView);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return MonthViewPager.this.f9296b;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (MonthViewPager.this.f9295a) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
            int iZ = (((MonthViewPager.this.f9297c.z() + i11) - 1) / 12) + MonthViewPager.this.f9297c.x();
            int iZ2 = (((MonthViewPager.this.f9297c.z() + i11) - 1) % 12) + 1;
            try {
                BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.f9297c.A().getConstructor(Context.class).newInstance(MonthViewPager.this.getContext());
                MonthViewPager monthViewPager = MonthViewPager.this;
                baseMonthView.L = monthViewPager;
                baseMonthView.f9243s = monthViewPager.f9301g;
                baseMonthView.setup(monthViewPager.f9297c);
                baseMonthView.setTag(Integer.valueOf(i11));
                baseMonthView.m(iZ, iZ2);
                baseMonthView.setSelectedCalendar(MonthViewPager.this.f9297c.f9390u0);
                viewGroup.addView(baseMonthView);
                return baseMonthView;
            } catch (Exception e11) {
                e11.printStackTrace();
                return new DefaultMonthView(MonthViewPager.this.getContext());
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, @NonNull Object obj) {
            return view.equals(obj);
        }

        /* synthetic */ b(MonthViewPager monthViewPager, a aVar) {
            this();
        }
    }

    public MonthViewPager(Context context) {
        this(context, null);
    }

    private void l() {
        this.f9296b = (((this.f9297c.s() - this.f9297c.x()) * 12) - this.f9297c.z()) + 1 + this.f9297c.u();
        setAdapter(new b(this, null));
        addOnPageChangeListener(new a());
    }

    private void m() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(int i11, int i12) {
        if (this.f9297c.B() == 0) {
            this.f9300f = this.f9297c.e() * 6;
            getLayoutParams().height = this.f9300f;
            return;
        }
        if (this.f9301g != null) {
            if (getVisibility() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = com.haibin.calendarview.b.k(i11, i12, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
                setLayoutParams(layoutParams);
            }
            this.f9301g.y();
        }
        this.f9300f = com.haibin.calendarview.b.k(i11, i12, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
        if (i12 == 1) {
            this.f9299e = com.haibin.calendarview.b.k(i11 - 1, 12, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
            this.f9298d = com.haibin.calendarview.b.k(i11, 2, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
            return;
        }
        this.f9299e = com.haibin.calendarview.b.k(i11, i12 - 1, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
        if (i12 == 12) {
            this.f9298d = com.haibin.calendarview.b.k(i11 + 1, 1, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
        } else {
            this.f9298d = com.haibin.calendarview.b.k(i11, i12 + 1, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
        }
    }

    List<Calendar> getCurrentMonthCalendars() {
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView == null) {
            return null;
        }
        return baseMonthView.f9244v;
    }

    final void j() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.H = -1;
            baseMonthView.invalidate();
        }
    }

    final void k() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseMonthView) getChildAt(i11)).invalidate();
        }
    }

    void n() {
        this.f9296b = (((this.f9297c.s() - this.f9297c.x()) * 12) - this.f9297c.z()) + 1 + this.f9297c.u();
        m();
    }

    void o(int i11, int i12, int i13, boolean z11, boolean z12) {
        this.f9304o = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        calendar.setCurrentDay(calendar.equals(this.f9297c.j()));
        d.l(calendar);
        c cVar = this.f9297c;
        cVar.f9392v0 = calendar;
        cVar.f9390u0 = calendar;
        cVar.U0();
        int year = (((calendar.getYear() - this.f9297c.x()) * 12) + calendar.getMonth()) - this.f9297c.z();
        if (getCurrentItem() == year) {
            this.f9304o = false;
        }
        setCurrentItem(year, z11);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f9297c.f9392v0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f9301g;
            if (calendarLayout != null) {
                calendarLayout.z(baseMonthView.k(this.f9297c.f9392v0));
            }
        }
        if (this.f9301g != null) {
            this.f9301g.A(com.haibin.calendarview.b.v(calendar, this.f9297c.S()));
        }
        this.f9297c.getClass();
        CalendarView.l lVar = this.f9297c.f9388t0;
        if (lVar != null) {
            lVar.b(calendar, false);
        }
        v();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9297c.s0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f9297c.s0() && super.onTouchEvent(motionEvent);
    }

    void p() {
        CalendarLayout calendarLayout;
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView != null) {
            int iK = baseMonthView.k(this.f9297c.f9390u0);
            baseMonthView.H = iK;
            if (iK >= 0 && (calendarLayout = this.f9301g) != null) {
                calendarLayout.z(iK);
            }
            baseMonthView.invalidate();
        }
    }

    final void q() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.i();
            baseMonthView.requestLayout();
        }
        int year = this.f9297c.f9392v0.getYear();
        int month = this.f9297c.f9392v0.getMonth();
        this.f9300f = com.haibin.calendarview.b.k(year, month, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
        if (month == 1) {
            this.f9299e = com.haibin.calendarview.b.k(year - 1, 12, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
            this.f9298d = com.haibin.calendarview.b.k(year, 2, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
        } else {
            this.f9299e = com.haibin.calendarview.b.k(year, month - 1, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
            if (month == 12) {
                this.f9298d = com.haibin.calendarview.b.k(year + 1, 1, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
            } else {
                this.f9298d = com.haibin.calendarview.b.k(year, month + 1, this.f9297c.e(), this.f9297c.S(), this.f9297c.B());
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9300f;
        setLayoutParams(layoutParams);
    }

    void r() {
        this.f9295a = true;
        m();
        this.f9295a = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11) {
        setCurrentItem(i11, true);
    }

    void setup(c cVar) {
        this.f9297c = cVar;
        s(cVar.j().getYear(), this.f9297c.j().getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9300f;
        setLayoutParams(layoutParams);
        l();
    }

    final void t() {
        this.f9295a = true;
        n();
        this.f9295a = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f9304o = false;
        Calendar calendar = this.f9297c.f9390u0;
        int year = (((calendar.getYear() - this.f9297c.x()) * 12) + calendar.getMonth()) - this.f9297c.z();
        setCurrentItem(year, false);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f9297c.f9392v0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f9301g;
            if (calendarLayout != null) {
                calendarLayout.z(baseMonthView.k(this.f9297c.f9392v0));
            }
        }
        if (this.f9301g != null) {
            this.f9301g.A(com.haibin.calendarview.b.v(calendar, this.f9297c.S()));
        }
        CalendarView.l lVar = this.f9297c.f9388t0;
        if (lVar != null) {
            lVar.b(calendar, false);
        }
        this.f9297c.getClass();
        v();
    }

    void u() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseMonthView) getChildAt(i11)).h();
        }
    }

    void v() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.setSelectedCalendar(this.f9297c.f9390u0);
            baseMonthView.invalidate();
        }
    }

    void w() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.q();
            baseMonthView.requestLayout();
        }
        if (this.f9297c.B() == 0) {
            int iE = this.f9297c.e() * 6;
            this.f9300f = iE;
            this.f9298d = iE;
            this.f9299e = iE;
        } else {
            s(this.f9297c.f9390u0.getYear(), this.f9297c.f9390u0.getMonth());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9300f;
        setLayoutParams(layoutParams);
        CalendarLayout calendarLayout = this.f9301g;
        if (calendarLayout != null) {
            calendarLayout.y();
        }
    }

    final void x() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.j();
            baseMonthView.invalidate();
        }
    }

    void y() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.r();
            baseMonthView.requestLayout();
        }
        s(this.f9297c.f9390u0.getYear(), this.f9297c.f9390u0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9300f;
        setLayoutParams(layoutParams);
        if (this.f9301g != null) {
            c cVar = this.f9297c;
            this.f9301g.A(com.haibin.calendarview.b.v(cVar.f9390u0, cVar.S()));
        }
        v();
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9304o = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11, boolean z11) {
        if (Math.abs(getCurrentItem() - i11) > 1) {
            super.setCurrentItem(i11, false);
        } else {
            super.setCurrentItem(i11, z11);
        }
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
            float f12;
            int i13;
            if (MonthViewPager.this.f9297c.B() == 0) {
                return;
            }
            if (i11 < MonthViewPager.this.getCurrentItem()) {
                f12 = MonthViewPager.this.f9299e * (1.0f - f11);
                i13 = MonthViewPager.this.f9300f;
            } else {
                f12 = MonthViewPager.this.f9300f * (1.0f - f11);
                i13 = MonthViewPager.this.f9298d;
            }
            int i14 = (int) (f12 + (i13 * f11));
            ViewGroup.LayoutParams layoutParams = MonthViewPager.this.getLayoutParams();
            layoutParams.height = i14;
            MonthViewPager.this.setLayoutParams(layoutParams);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            CalendarLayout calendarLayout;
            Calendar calendarE = com.haibin.calendarview.b.e(i11, MonthViewPager.this.f9297c);
            if (MonthViewPager.this.getVisibility() == 0) {
                if (!MonthViewPager.this.f9297c.f9350a0 && MonthViewPager.this.f9297c.f9392v0 != null && calendarE.getYear() != MonthViewPager.this.f9297c.f9392v0.getYear()) {
                    MonthViewPager.this.f9297c.getClass();
                }
                MonthViewPager.this.f9297c.f9392v0 = calendarE;
            }
            MonthViewPager.this.f9297c.getClass();
            if (MonthViewPager.this.f9302i.getVisibility() == 0) {
                MonthViewPager.this.s(calendarE.getYear(), calendarE.getMonth());
                return;
            }
            if (MonthViewPager.this.f9297c.J() == 0) {
                if (calendarE.isCurrentMonth()) {
                    MonthViewPager.this.f9297c.f9390u0 = com.haibin.calendarview.b.q(calendarE, MonthViewPager.this.f9297c);
                } else {
                    MonthViewPager.this.f9297c.f9390u0 = calendarE;
                }
                MonthViewPager.this.f9297c.f9392v0 = MonthViewPager.this.f9297c.f9390u0;
            } else if (MonthViewPager.this.f9297c.f9398y0 != null && MonthViewPager.this.f9297c.f9398y0.isSameMonth(MonthViewPager.this.f9297c.f9392v0)) {
                MonthViewPager.this.f9297c.f9392v0 = MonthViewPager.this.f9297c.f9398y0;
            } else if (calendarE.isSameMonth(MonthViewPager.this.f9297c.f9390u0)) {
                MonthViewPager.this.f9297c.f9392v0 = MonthViewPager.this.f9297c.f9390u0;
            }
            MonthViewPager.this.f9297c.U0();
            if (!MonthViewPager.this.f9304o && MonthViewPager.this.f9297c.J() == 0) {
                MonthViewPager monthViewPager = MonthViewPager.this;
                monthViewPager.f9303k.b(monthViewPager.f9297c.f9390u0, MonthViewPager.this.f9297c.S(), false);
                MonthViewPager.this.f9297c.getClass();
            }
            BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.findViewWithTag(Integer.valueOf(i11));
            if (baseMonthView != null) {
                int iK = baseMonthView.k(MonthViewPager.this.f9297c.f9392v0);
                if (MonthViewPager.this.f9297c.J() == 0) {
                    baseMonthView.H = iK;
                }
                if (iK >= 0 && (calendarLayout = MonthViewPager.this.f9301g) != null) {
                    calendarLayout.z(iK);
                }
                baseMonthView.invalidate();
            }
            MonthViewPager monthViewPager2 = MonthViewPager.this;
            monthViewPager2.f9302i.q(monthViewPager2.f9297c.f9392v0, false);
            MonthViewPager.this.s(calendarE.getYear(), calendarE.getMonth());
            MonthViewPager.this.f9304o = false;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }
    }
}
