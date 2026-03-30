package com.tplink.iot.widget.calendarView;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.tplink.iot.widget.calendarView.YearRecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class CalendarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.iot.widget.calendarView.c f62958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MonthViewPager f62959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeekViewPager f62960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f62961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private YearViewPager f62962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeekBar f62963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CalendarLayout f62964g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TimeZone f62965i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.iot.widget.calendarView.c f62966k;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f62958a.getClass();
            CalendarView calendarView = CalendarView.this;
            CalendarLayout calendarLayout = calendarView.f62964g;
            if (calendarLayout != null) {
                calendarLayout.s();
                if (CalendarView.this.f62964g.o()) {
                    CalendarView.this.f62959b.setVisibility(0);
                } else {
                    CalendarView.this.f62960c.setVisibility(0);
                    CalendarView.this.f62964g.u();
                }
            } else {
                calendarView.f62959b.setVisibility(0);
            }
            CalendarView.this.f62959b.clearAnimation();
        }
    }

    class c implements o {
        c() {
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.o
        public void a(Calendar calendar, boolean z11) {
            CalendarView.this.f62958a.f63089y0 = calendar;
            if (CalendarView.this.f62958a.I() == 0 || z11 || CalendarView.this.f62958a.f63089y0.equals(CalendarView.this.f62958a.f63087x0)) {
                CalendarView.this.f62958a.f63087x0 = calendar;
            }
            int year = (((calendar.getYear() - CalendarView.this.f62958a.x()) * 12) + CalendarView.this.f62958a.f63089y0.getMonth()) - CalendarView.this.f62958a.z();
            CalendarView.this.f62960c.v();
            CalendarView.this.f62959b.setCurrentItem(year, false);
            CalendarView.this.f62959b.E();
            if (CalendarView.this.f62963f != null) {
                if (CalendarView.this.f62958a.I() == 0 || z11 || CalendarView.this.f62958a.f63089y0.equals(CalendarView.this.f62958a.f63087x0)) {
                    CalendarView.this.f62963f.b(calendar, CalendarView.this.f62958a.R(), z11);
                }
            }
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.o
        public void b(Calendar calendar, boolean z11) {
            if (calendar.getYear() == CalendarView.this.f62958a.j().getYear() && calendar.getMonth() == CalendarView.this.f62958a.j().getMonth() && CalendarView.this.f62959b.getCurrentItem() != CalendarView.this.f62958a.f63075r0) {
                return;
            }
            CalendarView.this.f62958a.f63089y0 = calendar;
            if (CalendarView.this.f62958a.I() == 0 || z11) {
                CalendarView.this.f62958a.f63087x0 = calendar;
            }
            CalendarView.this.f62960c.t(CalendarView.this.f62958a.f63089y0, false);
            CalendarView.this.f62959b.E();
            if (CalendarView.this.f62963f != null) {
                if (CalendarView.this.f62958a.I() == 0 || z11) {
                    CalendarView.this.f62963f.b(calendar, CalendarView.this.f62958a.R(), z11);
                }
            }
        }
    }

    class d implements YearRecyclerView.b {
        d() {
        }

        @Override // com.tplink.iot.widget.calendarView.YearRecyclerView.b
        public void a(int i11, int i12) {
            CalendarView.this.h((((i11 - CalendarView.this.f62958a.x()) * 12) + i12) - CalendarView.this.f62958a.z());
            CalendarView.this.f62958a.f63041a0 = false;
        }
    }

    class f implements o {
        f() {
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.o
        public void a(Calendar calendar, boolean z11) {
            CalendarView.this.f62958a.f63089y0 = calendar;
            if (CalendarView.this.f62958a.I() == 0 || z11 || CalendarView.this.f62958a.f63089y0.equals(CalendarView.this.f62958a.f63087x0)) {
                CalendarView.this.f62958a.f63087x0 = calendar;
            }
            int year = (((calendar.getYear() - CalendarView.this.f62958a.x()) * 12) + CalendarView.this.f62958a.f63089y0.getMonth()) - CalendarView.this.f62958a.z();
            CalendarView.this.f62960c.v();
            CalendarView.this.f62959b.setCurrentItem(year, false);
            CalendarView.this.f62959b.E();
            if (CalendarView.this.f62963f != null) {
                if (CalendarView.this.f62958a.I() == 0 || z11 || CalendarView.this.f62958a.f63089y0.equals(CalendarView.this.f62958a.f63087x0)) {
                    CalendarView.this.f62963f.b(calendar, CalendarView.this.f62958a.R(), z11);
                }
            }
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.o
        public void b(Calendar calendar, boolean z11) {
            if (calendar.getYear() == CalendarView.this.f62958a.j().getYear() && calendar.getMonth() == CalendarView.this.f62958a.j().getMonth() && CalendarView.this.f62959b.getCurrentItem() != CalendarView.this.f62958a.f63075r0) {
                return;
            }
            CalendarView.this.f62958a.f63089y0 = calendar;
            if (CalendarView.this.f62958a.I() == 0 || z11) {
                CalendarView.this.f62958a.f63087x0 = calendar;
            }
            CalendarView.this.f62960c.t(CalendarView.this.f62958a.f63089y0, false);
            CalendarView.this.f62959b.E();
            if (CalendarView.this.f62963f != null) {
                if (CalendarView.this.f62958a.I() == 0 || z11) {
                    CalendarView.this.f62963f.b(calendar, CalendarView.this.f62958a.R(), z11);
                }
            }
        }
    }

    class g implements YearRecyclerView.b {
        g() {
        }

        @Override // com.tplink.iot.widget.calendarView.YearRecyclerView.b
        public void a(int i11, int i12) {
            CalendarView.this.h((((i11 - CalendarView.this.f62958a.x()) * 12) + i12) - CalendarView.this.f62958a.z());
            CalendarView.this.f62958a.f63041a0 = false;
        }
    }

    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f62963f.setVisibility(0);
        }
    }

    public interface i {
        void a(Calendar calendar, boolean z11);

        boolean b(Calendar calendar);
    }

    public interface j {
    }

    public interface k {
    }

    public interface l {
    }

    public interface m {
        void a(Calendar calendar);

        void b(Calendar calendar, boolean z11);
    }

    public interface n {
    }

    interface o {
        void a(Calendar calendar, boolean z11);

        void b(Calendar calendar, boolean z11);
    }

    public interface p {
        void a(int i11, int i12);
    }

    public interface q {
    }

    public interface r {
    }

    public interface s {
    }

    public interface t {
    }

    public CalendarView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i11) {
        this.f62962e.setVisibility(8);
        this.f62963f.setVisibility(0);
        if (i11 == this.f62959b.getCurrentItem()) {
            com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
            if (cVar.f63081u0 != null && cVar.I() != 1) {
                com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
                cVar2.f63081u0.b(cVar2.f63087x0, false);
            }
        } else {
            this.f62959b.setCurrentItem(i11, false);
        }
        this.f62963f.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new h());
        this.f62959b.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new a());
    }

    private void i(Context context) {
        LayoutInflater.from(context).inflate(R.layout.cv_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frameContent);
        WeekViewPager weekViewPager = (WeekViewPager) findViewById(R.id.vp_week);
        this.f62960c = weekViewPager;
        weekViewPager.setup(this.f62958a);
        try {
            this.f62963f = (WeekBar) this.f62958a.N().getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        frameLayout.addView(this.f62963f, 2);
        this.f62963f.setup(this.f62958a);
        this.f62963f.c(this.f62958a.R());
        View viewFindViewById = findViewById(R.id.line);
        this.f62961d = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.f62958a.P());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f62961d.getLayoutParams();
        layoutParams.setMargins(this.f62958a.Q(), this.f62958a.O(), this.f62958a.Q(), 0);
        this.f62961d.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(R.id.vp_month);
        this.f62959b = monthViewPager;
        monthViewPager.f62989p = this.f62960c;
        monthViewPager.f62990q = this.f62963f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) monthViewPager.getLayoutParams();
        layoutParams2.setMargins(0, this.f62958a.O() + com.tplink.iot.widget.calendarView.b.c(context, 1.0f), 0, 0);
        this.f62960c.setLayoutParams(layoutParams2);
        YearViewPager yearViewPager = (YearViewPager) findViewById(R.id.selectLayout);
        this.f62962e = yearViewPager;
        yearViewPager.setPadding(this.f62958a.i0(), 0, this.f62958a.j0(), 0);
        this.f62962e.setBackgroundColor(this.f62958a.V());
        this.f62962e.addOnPageChangeListener(new e());
        this.f62958a.f63083v0 = new f();
        if (this.f62958a.I() != 0) {
            this.f62958a.f63087x0 = new Calendar();
        } else if (j(this.f62958a.j())) {
            com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
            cVar.f63087x0 = cVar.d();
        } else {
            com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
            cVar2.f63087x0 = cVar2.v();
        }
        com.tplink.iot.widget.calendarView.c cVar3 = this.f62958a;
        Calendar calendar = cVar3.f63087x0;
        cVar3.f63089y0 = calendar;
        this.f62963f.b(calendar, cVar3.R(), false);
        this.f62959b.setup(this.f62958a);
        this.f62959b.setCurrentItem(this.f62958a.f63075r0);
        this.f62962e.setOnMonthSelectedListener(new g());
        this.f62962e.setup(this.f62958a);
        this.f62960c.t(this.f62958a.d(), false);
    }

    private void setShowMode(int i11) {
        if ((i11 == 0 || i11 == 1 || i11 == 2) && this.f62958a.B() != i11) {
            this.f62958a.C0(i11);
            this.f62960c.u();
            this.f62959b.F();
            this.f62960c.k();
        }
    }

    private void setWeekStart(int i11) {
        if ((i11 == 1 || i11 == 2 || i11 == 7) && i11 != this.f62958a.R()) {
            this.f62958a.O0(i11);
            this.f62963f.c(i11);
            this.f62963f.b(this.f62958a.f63087x0, i11, false);
            this.f62960c.x();
            this.f62959b.H();
            this.f62962e.k();
        }
    }

    public final void f() {
        this.f62958a.f63091z0.clear();
        this.f62959b.q();
        this.f62960c.g();
    }

    public final void g() {
        this.f62958a.b();
        this.f62959b.r();
        this.f62960c.h();
    }

    public int getCurDay() {
        return this.f62958a.j().getDay();
    }

    public int getCurMonth() {
        return this.f62958a.j().getMonth();
    }

    public int getCurYear() {
        return this.f62958a.j().getYear();
    }

    public List<Calendar> getCurrentMonthCalendars() {
        return this.f62959b.getCurrentMonthCalendars();
    }

    public List<Calendar> getCurrentWeekCalendars() {
        return this.f62960c.getCurrentWeekCalendars();
    }

    public final int getMaxMultiSelectSize() {
        return this.f62958a.p();
    }

    public Calendar getMaxRangeCalendar() {
        return this.f62958a.q();
    }

    public final int getMaxSelectRange() {
        return this.f62958a.r();
    }

    public Calendar getMinRangeCalendar() {
        return this.f62958a.v();
    }

    public final int getMinSelectRange() {
        return this.f62958a.w();
    }

    public MonthViewPager getMonthViewPager() {
        return this.f62959b;
    }

    public final List<Calendar> getMultiSelectCalendars() {
        ArrayList arrayList = new ArrayList();
        if (this.f62958a.f63091z0.size() == 0) {
            return arrayList;
        }
        arrayList.addAll(this.f62958a.f63091z0.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public Calendar getSelectedCalendar() {
        return this.f62958a.f63087x0;
    }

    public WeekViewPager getWeekViewPager() {
        return this.f62960c;
    }

    protected final boolean j(Calendar calendar) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        return cVar != null && com.tplink.iot.widget.calendarView.b.z(calendar, cVar, this.f62965i);
    }

    public boolean k() {
        return this.f62962e.getVisibility() == 0;
    }

    protected final boolean l(Calendar calendar) {
        i iVar = this.f62958a.f63079t0;
        return iVar != null && iVar.b(calendar);
    }

    public void m(int i11, int i12, int i13) {
        n(i11, i12, i13, false, true);
    }

    public void n(int i11, int i12, int i13, boolean z11, boolean z12) {
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        if (calendar.isAvailable() && j(calendar)) {
            i iVar = this.f62958a.f63079t0;
            if (iVar != null && iVar.b(calendar)) {
                this.f62958a.f63079t0.a(calendar, false);
            } else if (this.f62960c.getVisibility() == 0) {
                this.f62960c.l(i11, i12, i13, z11, z12);
            } else {
                this.f62959b.v(i11, i12, i13, z11, z12);
            }
        }
    }

    public void o() {
        p(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() == null || !(getParent() instanceof CalendarLayout)) {
            return;
        }
        CalendarLayout calendarLayout = (CalendarLayout) getParent();
        this.f62964g = calendarLayout;
        this.f62959b.f62988o = calendarLayout;
        this.f62960c.f63000e = calendarLayout;
        calendarLayout.f62933e = this.f62963f;
        calendarLayout.setup(this.f62958a);
        this.f62964g.n();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i12);
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null || !cVar.q0()) {
            super.onMeasure(i11, i12);
        } else {
            setCalendarItemHeight((size - this.f62958a.O()) / 6);
            super.onMeasure(i11, i12);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        this.f62958a.f63087x0 = (Calendar) bundle.getSerializable("selected_calendar");
        this.f62958a.f63089y0 = (Calendar) bundle.getSerializable("index_calendar");
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        m mVar = cVar.f63081u0;
        if (mVar != null) {
            mVar.b(cVar.f63087x0, false);
        }
        Calendar calendar = this.f62958a.f63089y0;
        if (calendar != null) {
            m(calendar.getYear(), this.f62958a.f63089y0.getMonth(), this.f62958a.f63089y0.getDay());
        }
        s();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        if (this.f62958a == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", this.f62958a.f63087x0);
        bundle.putSerializable("index_calendar", this.f62958a.f63089y0);
        return bundle;
    }

    public void p(boolean z11) {
        if (j(this.f62958a.j())) {
            Calendar calendarD = this.f62958a.d();
            i iVar = this.f62958a.f63079t0;
            if (iVar != null && iVar.b(calendarD)) {
                this.f62958a.f63079t0.a(calendarD, false);
                return;
            }
            com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
            cVar.f63087x0 = cVar.d();
            com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
            cVar2.f63089y0 = cVar2.f63087x0;
            cVar2.U0();
            WeekBar weekBar = this.f62963f;
            com.tplink.iot.widget.calendarView.c cVar3 = this.f62958a;
            weekBar.b(cVar3.f63087x0, cVar3.R(), false);
            if (this.f62959b.getVisibility() == 0) {
                this.f62959b.w(z11);
                this.f62960c.t(this.f62958a.f63089y0, false);
            } else {
                this.f62960c.m(z11);
            }
            this.f62962e.g(this.f62958a.j().getYear(), z11);
        }
    }

    public void q(boolean z11) {
        if (k()) {
            YearViewPager yearViewPager = this.f62962e;
            yearViewPager.setCurrentItem(yearViewPager.getCurrentItem() + 1, z11);
        } else if (this.f62960c.getVisibility() == 0) {
            WeekViewPager weekViewPager = this.f62960c;
            weekViewPager.setCurrentItem(weekViewPager.getCurrentItem() + 1, z11);
        } else {
            MonthViewPager monthViewPager = this.f62959b;
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() + 1, z11);
        }
    }

    public void r(boolean z11) {
        if (k()) {
            this.f62962e.setCurrentItem(r0.getCurrentItem() - 1, z11);
        } else if (this.f62960c.getVisibility() == 0) {
            this.f62960c.setCurrentItem(r0.getCurrentItem() - 1, z11);
        } else {
            this.f62959b.setCurrentItem(r0.getCurrentItem() - 1, z11);
        }
    }

    public final void s() {
        this.f62963f.c(this.f62958a.R());
        this.f62962e.h();
        this.f62959b.D();
        this.f62960c.r();
    }

    public void setAllMode() {
        setShowMode(0);
    }

    public void setBackground(int i11, int i12, int i13) {
        this.f62963f.setBackgroundColor(i12);
        this.f62962e.setBackgroundColor(i11);
        this.f62961d.setBackgroundColor(i13);
    }

    public final void setCalendarItemHeight(int i11) {
        if (this.f62958a.e() == i11) {
            return;
        }
        this.f62958a.u0(i11);
        this.f62959b.z();
        this.f62960c.p();
        CalendarLayout calendarLayout = this.f62964g;
        if (calendarLayout == null) {
            return;
        }
        calendarLayout.x();
    }

    public void setCalendarPadding(int i11) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null) {
            return;
        }
        cVar.v0(i11);
        s();
    }

    public void setCalendarPaddingLeft(int i11) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null) {
            return;
        }
        cVar.w0(i11);
        s();
    }

    public void setCalendarPaddingRight(int i11) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null) {
            return;
        }
        cVar.x0(i11);
        s();
    }

    public final void setDefaultMonthViewSelectDay() {
        this.f62958a.y0(0);
    }

    public void setFixMode() {
        setShowMode(2);
    }

    public final void setLastMonthViewSelectDay() {
        this.f62958a.y0(1);
    }

    public final void setLastMonthViewSelectDayIgnoreCurrent() {
        this.f62958a.y0(2);
    }

    public final void setMaxMultiSelectSize(int i11) {
        this.f62958a.z0(i11);
    }

    public final void setMonthView(Class<?> cls) {
        if (cls == null || this.f62958a.A().equals(cls)) {
            return;
        }
        this.f62958a.A0(cls);
        this.f62959b.A();
    }

    public final void setMonthViewScrollable(boolean z11) {
        this.f62958a.B0(z11);
    }

    public final void setOnCalendarInterceptListener(i iVar) {
        if (iVar == null) {
            this.f62958a.f63079t0 = null;
        }
        if (iVar == null || this.f62958a.I() == 0) {
            return;
        }
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        cVar.f63079t0 = iVar;
        if (iVar.b(cVar.f63087x0)) {
            this.f62958a.f63087x0 = new Calendar();
        }
    }

    public void setOnCalendarLongClickListener(j jVar) {
        this.f62958a.getClass();
    }

    public final void setOnCalendarMultiSelectListener(k kVar) {
        this.f62958a.getClass();
    }

    public final void setOnCalendarRangeSelectListener(l lVar) {
        this.f62958a.getClass();
    }

    public void setOnCalendarSelectListener(m mVar) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        cVar.f63081u0 = mVar;
        if (mVar != null && cVar.I() == 0 && j(this.f62958a.f63087x0)) {
            this.f62958a.U0();
        }
    }

    public final void setOnClickCalendarPaddingListener(n nVar) {
        if (nVar == null) {
            this.f62958a.getClass();
        }
        if (nVar == null) {
            return;
        }
        this.f62958a.getClass();
    }

    public void setOnMonthChangeListener(p pVar) {
        this.f62958a.f63085w0 = pVar;
    }

    public void setOnViewChangeListener(q qVar) {
        this.f62958a.getClass();
    }

    public void setOnWeekChangeListener(r rVar) {
        this.f62958a.getClass();
    }

    public void setOnYearChangeListener(s sVar) {
        this.f62958a.getClass();
    }

    public void setOnYearViewChangeListener(t tVar) {
        this.f62958a.getClass();
    }

    public void setOnlyCurrentMode() {
        setShowMode(1);
    }

    public void setRange(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (com.tplink.iot.widget.calendarView.b.a(i11, i12, i13, i14, i15, i16) > 0) {
            return;
        }
        this.f62958a.F0(i11, i12, i13, i14, i15, i16);
        this.f62960c.k();
        this.f62962e.f();
        this.f62959b.u();
        if (!j(this.f62958a.f63087x0)) {
            com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
            cVar.f63087x0 = cVar.v();
            this.f62958a.U0();
            com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
            cVar2.f63089y0 = cVar2.f63087x0;
        }
        this.f62960c.q();
        this.f62959b.C();
        this.f62962e.i();
    }

    public void setSchemeColor(int i11, int i12, int i13) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null || this.f62959b == null || this.f62960c == null) {
            return;
        }
        cVar.G0(i11, i12, i13);
        this.f62959b.G();
        this.f62960c.w();
    }

    public final void setSchemeDate(Map<String, Calendar> map) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        cVar.f63077s0 = map;
        cVar.U0();
        this.f62962e.h();
        this.f62959b.D();
        this.f62960c.r();
    }

    public final void setSelectCalendarRange(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (this.f62958a.I() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i14);
        calendar2.setMonth(i15);
        calendar2.setDay(i16);
        setSelectCalendarRange(calendar, calendar2);
    }

    public final void setSelectDefaultMode() {
        if (this.f62958a.I() == 0) {
            return;
        }
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        cVar.f63087x0 = cVar.f63089y0;
        cVar.I0(0);
        WeekBar weekBar = this.f62963f;
        com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
        weekBar.b(cVar2.f63087x0, cVar2.R(), false);
        this.f62959b.y();
        this.f62960c.o();
    }

    public final void setSelectEndCalendar(int i11, int i12, int i13) {
        if (this.f62958a.I() == 2 && this.f62958a.B0 != null) {
            Calendar calendar = new Calendar();
            calendar.setYear(i11);
            calendar.setMonth(i12);
            calendar.setDay(i13);
            setSelectEndCalendar(calendar);
        }
    }

    public void setSelectMultiMode() {
        if (this.f62958a.I() == 3) {
            return;
        }
        this.f62958a.I0(3);
        f();
    }

    public final void setSelectRange(int i11, int i12) {
        if (i11 > i12) {
            return;
        }
        this.f62958a.J0(i11, i12);
    }

    public void setSelectRangeMode() {
        if (this.f62958a.I() == 2) {
            return;
        }
        this.f62958a.I0(2);
        g();
    }

    public void setSelectSingleMode() {
        if (this.f62958a.I() == 1) {
            return;
        }
        this.f62958a.I0(1);
        this.f62960c.s();
        this.f62959b.E();
    }

    public final void setSelectStartCalendar(int i11, int i12, int i13) {
        if (this.f62958a.I() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        setSelectStartCalendar(calendar);
    }

    public void setSelectedColor(int i11, int i12, int i13) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null || this.f62959b == null || this.f62960c == null) {
            return;
        }
        cVar.H0(i11, i12, i13);
        this.f62959b.G();
        this.f62960c.w();
    }

    public void setTextColor(int i11, int i12, int i13, int i14, int i15) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null || this.f62959b == null || this.f62960c == null) {
            return;
        }
        cVar.K0(i11, i12, i13, i14, i15);
        this.f62959b.G();
        this.f62960c.w();
    }

    public void setThemeColor(int i11, int i12) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null || this.f62959b == null || this.f62960c == null) {
            return;
        }
        cVar.L0(i11, i12);
        this.f62959b.G();
        this.f62960c.w();
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f62965i = timeZone;
        this.f62958a.M0(timeZone);
        t();
        if (getParent() != null && (getParent() instanceof CalendarLayout)) {
            CalendarLayout calendarLayout = (CalendarLayout) getParent();
            this.f62964g = calendarLayout;
            calendarLayout.setTimeZone(timeZone);
            MonthViewPager monthViewPager = this.f62959b;
            CalendarLayout calendarLayout2 = this.f62964g;
            monthViewPager.f62988o = calendarLayout2;
            this.f62960c.f63000e = calendarLayout2;
            calendarLayout2.f62933e = this.f62963f;
            calendarLayout2.setup(this.f62958a);
            this.f62964g.n();
        }
        this.f62960c.setTimeZone(timeZone);
        this.f62960c.setup(this.f62958a);
        this.f62963f.setup(this.f62958a);
        this.f62963f.c(this.f62958a.R());
        MonthViewPager monthViewPager2 = this.f62959b;
        monthViewPager2.f62989p = this.f62960c;
        monthViewPager2.f62990q = this.f62963f;
        monthViewPager2.setTimeZone(timeZone);
        this.f62962e.setTimeZone(timeZone);
        this.f62962e.addOnPageChangeListener(new b());
        this.f62958a.f63083v0 = new c();
        if (this.f62958a.I() != 0) {
            this.f62958a.f63087x0 = new Calendar();
        } else if (j(this.f62958a.j())) {
            com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
            cVar.f63087x0 = cVar.d();
        } else {
            com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
            cVar2.f63087x0 = cVar2.v();
        }
        com.tplink.iot.widget.calendarView.c cVar3 = this.f62958a;
        Calendar calendar = cVar3.f63087x0;
        cVar3.f63089y0 = calendar;
        this.f62963f.b(calendar, cVar3.R(), false);
        this.f62959b.setup(this.f62958a);
        this.f62959b.setCurrentItem(this.f62958a.f63075r0);
        this.f62962e.setOnMonthSelectedListener(new d());
        this.f62962e.setup(this.f62958a);
        this.f62960c.t(this.f62958a.d(), false);
    }

    public void setWeeColor(int i11, int i12) {
        WeekBar weekBar = this.f62963f;
        if (weekBar == null) {
            return;
        }
        weekBar.setBackgroundColor(i11);
        this.f62963f.setTextColor(i12);
    }

    public final void setWeekBar(Class<?> cls) {
        if (cls == null || this.f62958a.N().equals(cls)) {
            return;
        }
        this.f62958a.N0(cls);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frameContent);
        frameLayout.removeView(this.f62963f);
        try {
            this.f62963f = (WeekBar) cls.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        frameLayout.addView(this.f62963f, 2);
        this.f62963f.setup(this.f62958a);
        this.f62963f.c(this.f62958a.R());
        MonthViewPager monthViewPager = this.f62959b;
        WeekBar weekBar = this.f62963f;
        monthViewPager.f62990q = weekBar;
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        weekBar.b(cVar.f63087x0, cVar.R(), false);
    }

    public void setWeekStarWithMon() {
        setWeekStart(2);
    }

    public void setWeekStarWithSat() {
        setWeekStart(7);
    }

    public void setWeekStarWithSun() {
        setWeekStart(1);
    }

    public final void setWeekView(Class<?> cls) {
        if (cls == null || this.f62958a.N().equals(cls)) {
            return;
        }
        this.f62958a.P0(cls);
        this.f62960c.y();
    }

    public final void setWeekViewScrollable(boolean z11) {
        this.f62958a.Q0(z11);
    }

    public final void setYearViewScrollable(boolean z11) {
        this.f62958a.R0(z11);
    }

    public void setYearViewTextColor(int i11, int i12, int i13) {
        com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
        if (cVar == null || this.f62962e == null) {
            return;
        }
        cVar.S0(i11, i12, i13);
        this.f62962e.j();
    }

    public final void t() {
        if (this.f62958a == null || this.f62959b == null || this.f62960c == null) {
            return;
        }
        if (getCurDay() == java.util.Calendar.getInstance(this.f62965i).get(5)) {
            return;
        }
        this.f62958a.T0(this.f62965i);
        this.f62959b.x();
        this.f62960c.n();
    }

    public CalendarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62965i = TimeZone.getDefault();
        this.f62958a = new com.tplink.iot.widget.calendarView.c(context, attributeSet);
        this.f62966k = new com.tplink.iot.widget.calendarView.c(context, attributeSet);
        i(context);
    }

    public void setOnCalendarLongClickListener(j jVar, boolean z11) {
        this.f62958a.getClass();
        this.f62958a.D0(z11);
    }

    public final void setSelectStartCalendar(Calendar calendar) {
        if (this.f62958a.I() == 2 && calendar != null) {
            if (!j(calendar)) {
                this.f62958a.getClass();
                return;
            }
            if (l(calendar)) {
                i iVar = this.f62958a.f63079t0;
                if (iVar != null) {
                    iVar.a(calendar, false);
                    return;
                }
                return;
            }
            com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
            cVar.C0 = null;
            cVar.B0 = calendar;
            m(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    public final void setSelectEndCalendar(Calendar calendar) {
        Calendar calendar2;
        if (this.f62958a.I() == 2 && (calendar2 = this.f62958a.B0) != null) {
            setSelectCalendarRange(calendar2, calendar);
        }
    }

    public final void setSelectCalendarRange(Calendar calendar, Calendar calendar2) {
        if (this.f62958a.I() != 2 || calendar == null || calendar2 == null) {
            return;
        }
        if (l(calendar)) {
            i iVar = this.f62958a.f63079t0;
            if (iVar != null) {
                iVar.a(calendar, false);
                return;
            }
            return;
        }
        if (l(calendar2)) {
            i iVar2 = this.f62958a.f63079t0;
            if (iVar2 != null) {
                iVar2.a(calendar2, false);
                return;
            }
            return;
        }
        int iDiffer = calendar2.differ(calendar, this.f62965i);
        if (iDiffer >= 0 && j(calendar) && j(calendar2)) {
            if (this.f62958a.w() != -1 && this.f62958a.w() > iDiffer + 1) {
                this.f62958a.getClass();
                return;
            }
            if (this.f62958a.r() != -1 && this.f62958a.r() < iDiffer + 1) {
                this.f62958a.getClass();
                return;
            }
            if (this.f62958a.w() == -1 && iDiffer == 0) {
                com.tplink.iot.widget.calendarView.c cVar = this.f62958a;
                cVar.B0 = calendar;
                cVar.C0 = null;
                cVar.getClass();
                m(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                return;
            }
            com.tplink.iot.widget.calendarView.c cVar2 = this.f62958a;
            cVar2.B0 = calendar;
            cVar2.C0 = calendar2;
            cVar2.getClass();
            m(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (CalendarView.this.f62960c.getVisibility() == 0) {
                return;
            }
            CalendarView.this.f62958a.getClass();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    class e implements ViewPager.OnPageChangeListener {
        e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (CalendarView.this.f62960c.getVisibility() == 0) {
                return;
            }
            CalendarView.this.f62958a.getClass();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
