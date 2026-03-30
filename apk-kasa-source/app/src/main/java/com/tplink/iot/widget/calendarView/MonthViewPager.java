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
import com.booking.rtlviewpager.RtlViewPager;
import com.tplink.iot.widget.calendarView.CalendarView;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public final class MonthViewPager extends RtlViewPager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f62984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62985g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62986i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62987k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CalendarLayout f62988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    WeekViewPager f62989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    WeekBar f62990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TimeZone f62991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f62992s;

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
            return MonthViewPager.this.f62983e;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (MonthViewPager.this.f62982d) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
            int iZ = (((MonthViewPager.this.f62984f.z() + i11) - 1) / 12) + MonthViewPager.this.f62984f.x();
            int iZ2 = (((MonthViewPager.this.f62984f.z() + i11) - 1) % 12) + 1;
            try {
                BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.f62984f.A().getConstructor(Context.class).newInstance(MonthViewPager.this.getContext());
                MonthViewPager monthViewPager = MonthViewPager.this;
                baseMonthView.M = monthViewPager;
                baseMonthView.f62924v = monthViewPager.f62988o;
                baseMonthView.setup(monthViewPager.f62984f);
                baseMonthView.setTag(Integer.valueOf(i11));
                baseMonthView.m(iZ, iZ2);
                baseMonthView.setTimeZone(MonthViewPager.this.f62991r);
                baseMonthView.setSelectedCalendar(MonthViewPager.this.f62984f.f63087x0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i11, int i12) {
        if (this.f62984f.B() == 0) {
            this.f62987k = this.f62984f.e() * 6;
            getLayoutParams().height = this.f62987k;
            return;
        }
        if (this.f62988o != null) {
            if (getVisibility() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = com.tplink.iot.widget.calendarView.b.j(i11, i12, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
                setLayoutParams(layoutParams);
            }
            this.f62988o.y();
        }
        this.f62987k = com.tplink.iot.widget.calendarView.b.j(i11, i12, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
        if (i12 == 1) {
            this.f62986i = com.tplink.iot.widget.calendarView.b.j(i11 - 1, 12, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
            this.f62985g = com.tplink.iot.widget.calendarView.b.j(i11, 2, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
            return;
        }
        this.f62986i = com.tplink.iot.widget.calendarView.b.j(i11, i12 - 1, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
        if (i12 == 12) {
            this.f62985g = com.tplink.iot.widget.calendarView.b.j(i11 + 1, 1, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
        } else {
            this.f62985g = com.tplink.iot.widget.calendarView.b.j(i11, i12 + 1, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
        }
    }

    private void s() {
        this.f62983e = (((this.f62984f.s() - this.f62984f.x()) * 12) - this.f62984f.z()) + 1 + this.f62984f.u();
        setAdapter(new b(this, null));
        addOnPageChangeListener(new a());
    }

    private void t() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    void A() {
        this.f62982d = true;
        t();
        this.f62982d = false;
    }

    final void C() {
        this.f62982d = true;
        u();
        this.f62982d = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f62992s = false;
        Calendar calendar = this.f62984f.f63087x0;
        int year = (((calendar.getYear() - this.f62984f.x()) * 12) + calendar.getMonth()) - this.f62984f.z();
        setCurrentItem(year, false);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f62984f.f63089y0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f62988o;
            if (calendarLayout != null) {
                calendarLayout.z(baseMonthView.k(this.f62984f.f63089y0));
            }
        }
        if (this.f62988o != null) {
            this.f62988o.A(com.tplink.iot.widget.calendarView.b.s(calendar, this.f62984f.R(), this.f62991r));
        }
        CalendarView.o oVar = this.f62984f.f63083v0;
        if (oVar != null) {
            oVar.b(calendar, false);
        }
        CalendarView.m mVar = this.f62984f.f63081u0;
        if (mVar != null) {
            mVar.b(calendar, false);
        }
        E();
    }

    void D() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseMonthView) getChildAt(i11)).h();
        }
    }

    void E() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.setSelectedCalendar(this.f62984f.f63087x0);
            baseMonthView.invalidate();
        }
    }

    void F() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.r();
            baseMonthView.requestLayout();
        }
        if (this.f62984f.B() == 0) {
            int iE = this.f62984f.e() * 6;
            this.f62987k = iE;
            this.f62985g = iE;
            this.f62986i = iE;
        } else {
            B(this.f62984f.f63087x0.getYear(), this.f62984f.f63087x0.getMonth());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f62987k;
        setLayoutParams(layoutParams);
        CalendarLayout calendarLayout = this.f62988o;
        if (calendarLayout != null) {
            calendarLayout.y();
        }
    }

    final void G() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.j();
            baseMonthView.invalidate();
        }
    }

    void H() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.s();
            baseMonthView.requestLayout();
        }
        B(this.f62984f.f63087x0.getYear(), this.f62984f.f63087x0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f62987k;
        setLayoutParams(layoutParams);
        if (this.f62988o != null) {
            c cVar = this.f62984f;
            this.f62988o.A(com.tplink.iot.widget.calendarView.b.s(cVar.f63087x0, cVar.R(), this.f62991r));
        }
        E();
    }

    List<Calendar> getCurrentMonthCalendars() {
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView == null) {
            return null;
        }
        return baseMonthView.f62925w;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f62984f.r0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f62984f.r0() && super.onTouchEvent(motionEvent);
    }

    final void q() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.I = -1;
            baseMonthView.invalidate();
        }
    }

    final void r() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseMonthView) getChildAt(i11)).invalidate();
        }
    }

    @Override // com.booking.rtlviewpager.RtlViewPager, androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11) {
        setCurrentItem(i11, true);
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f62991r = timeZone;
    }

    void setup(c cVar) {
        this.f62984f = cVar;
        B(cVar.j().getYear(), this.f62984f.j().getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f62987k;
        setLayoutParams(layoutParams);
        s();
    }

    void u() {
        this.f62983e = (((this.f62984f.s() - this.f62984f.x()) * 12) - this.f62984f.z()) + 1 + this.f62984f.u();
        t();
    }

    void v(int i11, int i12, int i13, boolean z11, boolean z12) {
        this.f62992s = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        calendar.setCurrentDay(calendar.equals(this.f62984f.j()));
        c cVar = this.f62984f;
        cVar.f63089y0 = calendar;
        cVar.f63087x0 = calendar;
        cVar.U0();
        int year = (((calendar.getYear() - this.f62984f.x()) * 12) + calendar.getMonth()) - this.f62984f.z();
        if (getCurrentItem() == year) {
            this.f62992s = false;
        }
        setCurrentItem(year, z11);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f62984f.f63089y0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f62988o;
            if (calendarLayout != null) {
                calendarLayout.z(baseMonthView.k(this.f62984f.f63089y0));
            }
        }
        if (this.f62988o != null) {
            this.f62988o.A(com.tplink.iot.widget.calendarView.b.s(calendar, this.f62984f.R(), this.f62991r));
        }
        CalendarView.m mVar = this.f62984f.f63081u0;
        if (mVar != null && z12) {
            mVar.b(calendar, false);
        }
        CalendarView.o oVar = this.f62984f.f63083v0;
        if (oVar != null) {
            oVar.b(calendar, false);
        }
        E();
    }

    void w(boolean z11) {
        this.f62992s = true;
        int year = (((this.f62984f.j().getYear() - this.f62984f.x()) * 12) + this.f62984f.j().getMonth()) - this.f62984f.z();
        if (getCurrentItem() == year) {
            this.f62992s = false;
        }
        setCurrentItem(year, z11);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f62984f.j());
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f62988o;
            if (calendarLayout != null) {
                calendarLayout.z(baseMonthView.k(this.f62984f.j()));
            }
        }
        if (this.f62984f.f63081u0 == null || getVisibility() != 0) {
            return;
        }
        c cVar = this.f62984f;
        cVar.f63081u0.b(cVar.f63087x0, false);
    }

    void x() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((BaseMonthView) getChildAt(i11)).q();
        }
    }

    void y() {
        CalendarLayout calendarLayout;
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView != null) {
            int iK = baseMonthView.k(this.f62984f.f63087x0);
            baseMonthView.I = iK;
            if (iK >= 0 && (calendarLayout = this.f62988o) != null) {
                calendarLayout.z(iK);
            }
            baseMonthView.invalidate();
        }
    }

    final void z() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i11);
            baseMonthView.i();
            baseMonthView.requestLayout();
        }
        int year = this.f62984f.f63089y0.getYear();
        int month = this.f62984f.f63089y0.getMonth();
        this.f62987k = com.tplink.iot.widget.calendarView.b.j(year, month, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
        if (month == 1) {
            this.f62986i = com.tplink.iot.widget.calendarView.b.j(year - 1, 12, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
            this.f62985g = com.tplink.iot.widget.calendarView.b.j(year, 2, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
        } else {
            this.f62986i = com.tplink.iot.widget.calendarView.b.j(year, month - 1, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
            if (month == 12) {
                this.f62985g = com.tplink.iot.widget.calendarView.b.j(year + 1, 1, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
            } else {
                this.f62985g = com.tplink.iot.widget.calendarView.b.j(year, month + 1, this.f62984f.e(), this.f62984f.R(), this.f62984f.B(), this.f62991r);
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f62987k;
        setLayoutParams(layoutParams);
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62991r = TimeZone.getDefault();
        this.f62992s = false;
    }

    @Override // com.booking.rtlviewpager.RtlViewPager, androidx.viewpager.widget.ViewPager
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
            if (MonthViewPager.this.f62984f.B() == 0) {
                return;
            }
            if (i11 < MonthViewPager.this.getCurrentItem()) {
                f12 = MonthViewPager.this.f62986i * (1.0f - f11);
                i13 = MonthViewPager.this.f62987k;
            } else {
                f12 = MonthViewPager.this.f62987k * (1.0f - f11);
                i13 = MonthViewPager.this.f62985g;
            }
            int i14 = (int) (f12 + (i13 * f11));
            ViewGroup.LayoutParams layoutParams = MonthViewPager.this.getLayoutParams();
            layoutParams.height = i14;
            MonthViewPager.this.setLayoutParams(layoutParams);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            CalendarLayout calendarLayout;
            Calendar calendarE = com.tplink.iot.widget.calendarView.b.e(i11, MonthViewPager.this.f62984f, MonthViewPager.this.f62991r);
            if (MonthViewPager.this.getVisibility() == 0) {
                if (!MonthViewPager.this.f62984f.f63041a0 && MonthViewPager.this.f62984f.f63089y0 != null && calendarE.getYear() != MonthViewPager.this.f62984f.f63089y0.getYear()) {
                    MonthViewPager.this.f62984f.getClass();
                }
                MonthViewPager.this.f62984f.f63089y0 = calendarE;
            }
            if (MonthViewPager.this.f62984f.f63085w0 != null) {
                MonthViewPager.this.f62984f.f63085w0.a(calendarE.getYear(), calendarE.getMonth());
            }
            if (MonthViewPager.this.f62989p.getVisibility() == 0) {
                MonthViewPager.this.B(calendarE.getYear(), calendarE.getMonth());
                return;
            }
            if (MonthViewPager.this.f62984f.I() == 0) {
                if (calendarE.isCurrentMonth()) {
                    MonthViewPager.this.f62984f.f63087x0 = com.tplink.iot.widget.calendarView.b.o(calendarE, MonthViewPager.this.f62984f, MonthViewPager.this.f62991r);
                } else {
                    MonthViewPager.this.f62984f.f63087x0 = calendarE;
                }
                MonthViewPager.this.f62984f.f63089y0 = MonthViewPager.this.f62984f.f63087x0;
            } else if (MonthViewPager.this.f62984f.B0 != null && MonthViewPager.this.f62984f.B0.isSameMonth(MonthViewPager.this.f62984f.f63089y0)) {
                MonthViewPager.this.f62984f.f63089y0 = MonthViewPager.this.f62984f.B0;
            } else if (calendarE.isSameMonth(MonthViewPager.this.f62984f.f63087x0)) {
                MonthViewPager.this.f62984f.f63089y0 = MonthViewPager.this.f62984f.f63087x0;
            }
            MonthViewPager.this.f62984f.U0();
            if (!MonthViewPager.this.f62992s && MonthViewPager.this.f62984f.I() == 0) {
                MonthViewPager monthViewPager = MonthViewPager.this;
                monthViewPager.f62990q.b(monthViewPager.f62984f.f63087x0, MonthViewPager.this.f62984f.R(), false);
                if (MonthViewPager.this.f62984f.f63081u0 != null) {
                    MonthViewPager.this.f62984f.f63081u0.b(MonthViewPager.this.f62984f.f63087x0, false);
                }
            }
            BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.findViewWithTag(Integer.valueOf(i11));
            if (baseMonthView != null) {
                int iK = baseMonthView.k(MonthViewPager.this.f62984f.f63089y0);
                if (MonthViewPager.this.f62984f.I() == 0) {
                    baseMonthView.I = iK;
                }
                if (iK >= 0 && (calendarLayout = MonthViewPager.this.f62988o) != null) {
                    calendarLayout.z(iK);
                }
                baseMonthView.invalidate();
            }
            MonthViewPager monthViewPager2 = MonthViewPager.this;
            monthViewPager2.f62989p.t(monthViewPager2.f62984f.f63089y0, false);
            MonthViewPager.this.B(calendarE.getYear(), calendarE.getMonth());
            MonthViewPager.this.f62992s = false;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }
    }
}
