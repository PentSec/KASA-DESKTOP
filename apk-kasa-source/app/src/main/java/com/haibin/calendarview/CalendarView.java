package com.haibin.calendarview;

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
import com.haibin.calendarview.YearRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CalendarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.haibin.calendarview.c f9278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MonthViewPager f9279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeekViewPager f9280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f9281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private YearViewPager f9282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeekBar f9283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CalendarLayout f9284g;

    class b implements l {
        b() {
        }

        @Override // com.haibin.calendarview.CalendarView.l
        public void a(Calendar calendar, boolean z11) {
            CalendarView.this.f9278a.f9392v0 = calendar;
            if (CalendarView.this.f9278a.J() == 0 || z11 || CalendarView.this.f9278a.f9392v0.equals(CalendarView.this.f9278a.f9390u0)) {
                CalendarView.this.f9278a.f9390u0 = calendar;
            }
            int year = (((calendar.getYear() - CalendarView.this.f9278a.x()) * 12) + CalendarView.this.f9278a.f9392v0.getMonth()) - CalendarView.this.f9278a.z();
            CalendarView.this.f9280c.s();
            CalendarView.this.f9279b.setCurrentItem(year, false);
            CalendarView.this.f9279b.v();
            if (CalendarView.this.f9283f != null) {
                if (CalendarView.this.f9278a.J() == 0 || z11 || CalendarView.this.f9278a.f9392v0.equals(CalendarView.this.f9278a.f9390u0)) {
                    CalendarView.this.f9283f.b(calendar, CalendarView.this.f9278a.S(), z11);
                }
            }
        }

        @Override // com.haibin.calendarview.CalendarView.l
        public void b(Calendar calendar, boolean z11) {
            if (calendar.getYear() == CalendarView.this.f9278a.j().getYear() && calendar.getMonth() == CalendarView.this.f9278a.j().getMonth() && CalendarView.this.f9279b.getCurrentItem() != CalendarView.this.f9278a.f9384r0) {
                return;
            }
            CalendarView.this.f9278a.f9392v0 = calendar;
            if (CalendarView.this.f9278a.J() == 0 || z11) {
                CalendarView.this.f9278a.f9390u0 = calendar;
            }
            CalendarView.this.f9280c.q(CalendarView.this.f9278a.f9392v0, false);
            CalendarView.this.f9279b.v();
            if (CalendarView.this.f9283f != null) {
                if (CalendarView.this.f9278a.J() == 0 || z11) {
                    CalendarView.this.f9283f.b(calendar, CalendarView.this.f9278a.S(), z11);
                }
            }
        }
    }

    class c implements YearRecyclerView.b {
        c() {
        }

        @Override // com.haibin.calendarview.YearRecyclerView.b
        public void a(int i11, int i12) {
            CalendarView.this.h((((i11 - CalendarView.this.f9278a.x()) * 12) + i12) - CalendarView.this.f9278a.z());
            CalendarView.this.f9278a.f9350a0 = false;
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f9283f.setVisibility(0);
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f9278a.getClass();
            CalendarView calendarView = CalendarView.this;
            CalendarLayout calendarLayout = calendarView.f9284g;
            if (calendarLayout != null) {
                calendarLayout.s();
                if (CalendarView.this.f9284g.o()) {
                    CalendarView.this.f9279b.setVisibility(0);
                } else {
                    CalendarView.this.f9280c.setVisibility(0);
                    CalendarView.this.f9284g.u();
                }
            } else {
                calendarView.f9279b.setVisibility(0);
            }
            CalendarView.this.f9279b.clearAnimation();
        }
    }

    public interface f {
        boolean a(Calendar calendar);
    }

    public interface g {
    }

    public interface h {
    }

    public interface i {
    }

    public interface j {
    }

    public interface k {
    }

    interface l {
        void a(Calendar calendar, boolean z11);

        void b(Calendar calendar, boolean z11);
    }

    public interface m {
    }

    public interface n {
    }

    public interface o {
    }

    public interface p {
    }

    public interface q {
    }

    public CalendarView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i11) {
        this.f9282e.setVisibility(8);
        this.f9283f.setVisibility(0);
        if (i11 == this.f9279b.getCurrentItem()) {
            this.f9278a.getClass();
        } else {
            this.f9279b.setCurrentItem(i11, false);
        }
        this.f9283f.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new d());
        this.f9279b.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new e());
    }

    private void i(Context context) {
        LayoutInflater.from(context).inflate(com.haibin.calendarview.h.cv_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(com.haibin.calendarview.g.frameContent);
        WeekViewPager weekViewPager = (WeekViewPager) findViewById(com.haibin.calendarview.g.vp_week);
        this.f9280c = weekViewPager;
        weekViewPager.setup(this.f9278a);
        try {
            this.f9283f = (WeekBar) this.f9278a.O().getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        frameLayout.addView(this.f9283f, 2);
        this.f9283f.setup(this.f9278a);
        this.f9283f.c(this.f9278a.S());
        View viewFindViewById = findViewById(com.haibin.calendarview.g.line);
        this.f9281d = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.f9278a.Q());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f9281d.getLayoutParams();
        layoutParams.setMargins(this.f9278a.R(), this.f9278a.P(), this.f9278a.R(), 0);
        this.f9281d.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(com.haibin.calendarview.g.vp_month);
        this.f9279b = monthViewPager;
        monthViewPager.f9302i = this.f9280c;
        monthViewPager.f9303k = this.f9283f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) monthViewPager.getLayoutParams();
        layoutParams2.setMargins(0, this.f9278a.P() + com.haibin.calendarview.b.c(context, 1.0f), 0, 0);
        this.f9280c.setLayoutParams(layoutParams2);
        YearViewPager yearViewPager = (YearViewPager) findViewById(com.haibin.calendarview.g.selectLayout);
        this.f9282e = yearViewPager;
        yearViewPager.setPadding(this.f9278a.j0(), 0, this.f9278a.k0(), 0);
        this.f9282e.setBackgroundColor(this.f9278a.W());
        this.f9282e.addOnPageChangeListener(new a());
        this.f9278a.f9388t0 = new b();
        if (this.f9278a.J() != 0) {
            this.f9278a.f9390u0 = new Calendar();
        } else if (j(this.f9278a.j())) {
            com.haibin.calendarview.c cVar = this.f9278a;
            cVar.f9390u0 = cVar.d();
        } else {
            com.haibin.calendarview.c cVar2 = this.f9278a;
            cVar2.f9390u0 = cVar2.v();
        }
        com.haibin.calendarview.c cVar3 = this.f9278a;
        Calendar calendar = cVar3.f9390u0;
        cVar3.f9392v0 = calendar;
        this.f9283f.b(calendar, cVar3.S(), false);
        this.f9279b.setup(this.f9278a);
        this.f9279b.setCurrentItem(this.f9278a.f9384r0);
        this.f9282e.setOnMonthSelectedListener(new c());
        this.f9282e.setup(this.f9278a);
        this.f9280c.q(this.f9278a.d(), false);
    }

    private void setShowMode(int i11) {
        if ((i11 == 0 || i11 == 1 || i11 == 2) && this.f9278a.B() != i11) {
            this.f9278a.D0(i11);
            this.f9280c.r();
            this.f9279b.w();
            this.f9280c.j();
        }
    }

    private void setWeekStart(int i11) {
        if ((i11 == 1 || i11 == 2 || i11 == 7) && i11 != this.f9278a.S()) {
            this.f9278a.O0(i11);
            this.f9283f.c(i11);
            this.f9283f.b(this.f9278a.f9390u0, i11, false);
            this.f9280c.u();
            this.f9279b.y();
            this.f9282e.i();
        }
    }

    public final void f() {
        this.f9278a.f9394w0.clear();
        this.f9279b.j();
        this.f9280c.f();
    }

    public final void g() {
        this.f9278a.b();
        this.f9279b.k();
        this.f9280c.g();
    }

    public int getCurDay() {
        return this.f9278a.j().getDay();
    }

    public int getCurMonth() {
        return this.f9278a.j().getMonth();
    }

    public int getCurYear() {
        return this.f9278a.j().getYear();
    }

    public List<Calendar> getCurrentMonthCalendars() {
        return this.f9279b.getCurrentMonthCalendars();
    }

    public List<Calendar> getCurrentWeekCalendars() {
        return this.f9280c.getCurrentWeekCalendars();
    }

    public final int getMaxMultiSelectSize() {
        return this.f9278a.p();
    }

    public Calendar getMaxRangeCalendar() {
        return this.f9278a.q();
    }

    public final int getMaxSelectRange() {
        return this.f9278a.r();
    }

    public Calendar getMinRangeCalendar() {
        return this.f9278a.v();
    }

    public final int getMinSelectRange() {
        return this.f9278a.w();
    }

    public MonthViewPager getMonthViewPager() {
        return this.f9279b;
    }

    public final List<Calendar> getMultiSelectCalendars() {
        ArrayList arrayList = new ArrayList();
        if (this.f9278a.f9394w0.size() == 0) {
            return arrayList;
        }
        arrayList.addAll(this.f9278a.f9394w0.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public final List<Calendar> getSelectCalendarRange() {
        return this.f9278a.I();
    }

    public Calendar getSelectedCalendar() {
        return this.f9278a.f9390u0;
    }

    public WeekViewPager getWeekViewPager() {
        return this.f9280c;
    }

    protected final boolean j(Calendar calendar) {
        com.haibin.calendarview.c cVar = this.f9278a;
        return cVar != null && com.haibin.calendarview.b.C(calendar, cVar);
    }

    protected final boolean k(Calendar calendar) {
        this.f9278a.getClass();
        return false;
    }

    public void l(int i11, int i12, int i13) {
        m(i11, i12, i13, false, true);
    }

    public void m(int i11, int i12, int i13, boolean z11, boolean z12) {
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        if (calendar.isAvailable() && j(calendar)) {
            this.f9278a.getClass();
            if (this.f9280c.getVisibility() == 0) {
                this.f9280c.k(i11, i12, i13, z11, z12);
            } else {
                this.f9279b.o(i11, i12, i13, z11, z12);
            }
        }
    }

    public final void n() {
        this.f9283f.c(this.f9278a.S());
        this.f9282e.f();
        this.f9279b.u();
        this.f9280c.o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() == null || !(getParent() instanceof CalendarLayout)) {
            return;
        }
        CalendarLayout calendarLayout = (CalendarLayout) getParent();
        this.f9284g = calendarLayout;
        this.f9279b.f9301g = calendarLayout;
        this.f9280c.f9311d = calendarLayout;
        calendarLayout.f9252d = this.f9283f;
        calendarLayout.setup(this.f9278a);
        this.f9284g.n();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i12);
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null || !cVar.r0()) {
            super.onMeasure(i11, i12);
        } else {
            setCalendarItemHeight((size - this.f9278a.P()) / 6);
            super.onMeasure(i11, i12);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        this.f9278a.f9390u0 = (Calendar) bundle.getSerializable("selected_calendar");
        this.f9278a.f9392v0 = (Calendar) bundle.getSerializable("index_calendar");
        this.f9278a.getClass();
        Calendar calendar = this.f9278a.f9392v0;
        if (calendar != null) {
            l(calendar.getYear(), this.f9278a.f9392v0.getMonth(), this.f9278a.f9392v0.getDay());
        }
        n();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        if (this.f9278a == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", this.f9278a.f9390u0);
        bundle.putSerializable("index_calendar", this.f9278a.f9392v0);
        return bundle;
    }

    public void setAllMode() {
        setShowMode(0);
    }

    public void setBackground(int i11, int i12, int i13) {
        this.f9283f.setBackgroundColor(i12);
        this.f9282e.setBackgroundColor(i11);
        this.f9281d.setBackgroundColor(i13);
    }

    public final void setCalendarItemHeight(int i11) {
        if (this.f9278a.e() == i11) {
            return;
        }
        this.f9278a.v0(i11);
        this.f9279b.q();
        this.f9280c.m();
        CalendarLayout calendarLayout = this.f9284g;
        if (calendarLayout == null) {
            return;
        }
        calendarLayout.x();
    }

    public void setCalendarPadding(int i11) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null) {
            return;
        }
        cVar.w0(i11);
        n();
    }

    public void setCalendarPaddingLeft(int i11) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null) {
            return;
        }
        cVar.x0(i11);
        n();
    }

    public void setCalendarPaddingRight(int i11) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null) {
            return;
        }
        cVar.y0(i11);
        n();
    }

    public final void setDefaultMonthViewSelectDay() {
        this.f9278a.z0(0);
    }

    public void setFixMode() {
        setShowMode(2);
    }

    public final void setLastMonthViewSelectDay() {
        this.f9278a.z0(1);
    }

    public final void setLastMonthViewSelectDayIgnoreCurrent() {
        this.f9278a.z0(2);
    }

    public final void setMaxMultiSelectSize(int i11) {
        this.f9278a.A0(i11);
    }

    public final void setMonthView(Class<?> cls) {
        if (cls == null || this.f9278a.A().equals(cls)) {
            return;
        }
        this.f9278a.B0(cls);
        this.f9279b.r();
    }

    public final void setMonthViewScrollable(boolean z11) {
        this.f9278a.C0(z11);
    }

    public final void setOnCalendarInterceptListener(f fVar) {
        if (fVar == null) {
            this.f9278a.getClass();
        }
        if (fVar == null || this.f9278a.J() == 0) {
            return;
        }
        this.f9278a.getClass();
        if (fVar.a(this.f9278a.f9390u0)) {
            this.f9278a.f9390u0 = new Calendar();
        }
    }

    public void setOnCalendarLongClickListener(g gVar) {
        this.f9278a.getClass();
    }

    public final void setOnCalendarMultiSelectListener(h hVar) {
        this.f9278a.getClass();
    }

    public final void setOnCalendarRangeSelectListener(i iVar) {
        this.f9278a.getClass();
    }

    public void setOnCalendarSelectListener(j jVar) {
        this.f9278a.getClass();
        this.f9278a.getClass();
    }

    public final void setOnClickCalendarPaddingListener(k kVar) {
        if (kVar == null) {
            this.f9278a.getClass();
        }
        if (kVar == null) {
            return;
        }
        this.f9278a.getClass();
    }

    public void setOnMonthChangeListener(m mVar) {
        this.f9278a.getClass();
    }

    public void setOnViewChangeListener(n nVar) {
        this.f9278a.getClass();
    }

    public void setOnWeekChangeListener(o oVar) {
        this.f9278a.getClass();
    }

    public void setOnYearChangeListener(p pVar) {
        this.f9278a.getClass();
    }

    public void setOnYearViewChangeListener(q qVar) {
        this.f9278a.getClass();
    }

    public void setOnlyCurrentMode() {
        setShowMode(1);
    }

    public void setRange(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (com.haibin.calendarview.b.a(i11, i12, i13, i14, i15, i16) > 0) {
            return;
        }
        this.f9278a.G0(i11, i12, i13, i14, i15, i16);
        this.f9280c.j();
        this.f9282e.e();
        this.f9279b.n();
        if (!j(this.f9278a.f9390u0)) {
            com.haibin.calendarview.c cVar = this.f9278a;
            cVar.f9390u0 = cVar.v();
            this.f9278a.U0();
            com.haibin.calendarview.c cVar2 = this.f9278a;
            cVar2.f9392v0 = cVar2.f9390u0;
        }
        this.f9280c.n();
        this.f9279b.t();
        this.f9282e.g();
    }

    public void setSchemeColor(int i11, int i12, int i13) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null || this.f9279b == null || this.f9280c == null) {
            return;
        }
        cVar.H0(i11, i12, i13);
        this.f9279b.x();
        this.f9280c.t();
    }

    public final void setSchemeDate(Map<String, Calendar> map) {
        com.haibin.calendarview.c cVar = this.f9278a;
        cVar.f9386s0 = map;
        cVar.U0();
        this.f9282e.f();
        this.f9279b.u();
        this.f9280c.o();
    }

    public final void setSelectCalendarRange(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (this.f9278a.J() != 2) {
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
        if (this.f9278a.J() == 0) {
            return;
        }
        com.haibin.calendarview.c cVar = this.f9278a;
        cVar.f9390u0 = cVar.f9392v0;
        cVar.J0(0);
        WeekBar weekBar = this.f9283f;
        com.haibin.calendarview.c cVar2 = this.f9278a;
        weekBar.b(cVar2.f9390u0, cVar2.S(), false);
        this.f9279b.p();
        this.f9280c.l();
    }

    public final void setSelectEndCalendar(int i11, int i12, int i13) {
        if (this.f9278a.J() == 2 && this.f9278a.f9398y0 != null) {
            Calendar calendar = new Calendar();
            calendar.setYear(i11);
            calendar.setMonth(i12);
            calendar.setDay(i13);
            setSelectEndCalendar(calendar);
        }
    }

    public void setSelectMultiMode() {
        if (this.f9278a.J() == 3) {
            return;
        }
        this.f9278a.J0(3);
        f();
    }

    public final void setSelectRange(int i11, int i12) {
        if (i11 > i12) {
            return;
        }
        this.f9278a.K0(i11, i12);
    }

    public void setSelectRangeMode() {
        if (this.f9278a.J() == 2) {
            return;
        }
        this.f9278a.J0(2);
        g();
    }

    public void setSelectSingleMode() {
        if (this.f9278a.J() == 1) {
            return;
        }
        this.f9278a.J0(1);
        this.f9280c.p();
        this.f9279b.v();
    }

    public final void setSelectStartCalendar(int i11, int i12, int i13) {
        if (this.f9278a.J() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        setSelectStartCalendar(calendar);
    }

    public void setSelectedColor(int i11, int i12, int i13) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null || this.f9279b == null || this.f9280c == null) {
            return;
        }
        cVar.I0(i11, i12, i13);
        this.f9279b.x();
        this.f9280c.t();
    }

    public void setTextColor(int i11, int i12, int i13, int i14, int i15) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null || this.f9279b == null || this.f9280c == null) {
            return;
        }
        cVar.L0(i11, i12, i13, i14, i15);
        this.f9279b.x();
        this.f9280c.t();
    }

    public void setThemeColor(int i11, int i12) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null || this.f9279b == null || this.f9280c == null) {
            return;
        }
        cVar.M0(i11, i12);
        this.f9279b.x();
        this.f9280c.t();
    }

    public void setWeeColor(int i11, int i12) {
        WeekBar weekBar = this.f9283f;
        if (weekBar == null) {
            return;
        }
        weekBar.setBackgroundColor(i11);
        this.f9283f.setTextColor(i12);
    }

    public final void setWeekBar(Class<?> cls) {
        if (cls == null || this.f9278a.O().equals(cls)) {
            return;
        }
        this.f9278a.N0(cls);
        FrameLayout frameLayout = (FrameLayout) findViewById(com.haibin.calendarview.g.frameContent);
        frameLayout.removeView(this.f9283f);
        try {
            this.f9283f = (WeekBar) cls.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        frameLayout.addView(this.f9283f, 2);
        this.f9283f.setup(this.f9278a);
        this.f9283f.c(this.f9278a.S());
        MonthViewPager monthViewPager = this.f9279b;
        WeekBar weekBar = this.f9283f;
        monthViewPager.f9303k = weekBar;
        com.haibin.calendarview.c cVar = this.f9278a;
        weekBar.b(cVar.f9390u0, cVar.S(), false);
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
        if (cls == null || this.f9278a.O().equals(cls)) {
            return;
        }
        this.f9278a.P0(cls);
        this.f9280c.v();
    }

    public final void setWeekViewScrollable(boolean z11) {
        this.f9278a.Q0(z11);
    }

    public final void setYearViewScrollable(boolean z11) {
        this.f9278a.R0(z11);
    }

    public void setYearViewTextColor(int i11, int i12, int i13) {
        com.haibin.calendarview.c cVar = this.f9278a;
        if (cVar == null || this.f9282e == null) {
            return;
        }
        cVar.S0(i11, i12, i13);
        this.f9282e.h();
    }

    public CalendarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9278a = new com.haibin.calendarview.c(context, attributeSet);
        i(context);
    }

    public void setOnCalendarLongClickListener(g gVar, boolean z11) {
        this.f9278a.getClass();
        this.f9278a.E0(z11);
    }

    public final void setSelectStartCalendar(Calendar calendar) {
        if (this.f9278a.J() == 2 && calendar != null) {
            if (!j(calendar)) {
                this.f9278a.getClass();
                return;
            }
            if (k(calendar)) {
                this.f9278a.getClass();
                return;
            }
            com.haibin.calendarview.c cVar = this.f9278a;
            cVar.f9400z0 = null;
            cVar.f9398y0 = calendar;
            l(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    public final void setSelectEndCalendar(Calendar calendar) {
        Calendar calendar2;
        if (this.f9278a.J() == 2 && (calendar2 = this.f9278a.f9398y0) != null) {
            setSelectCalendarRange(calendar2, calendar);
        }
    }

    public final void setSelectCalendarRange(Calendar calendar, Calendar calendar2) {
        if (this.f9278a.J() != 2 || calendar == null || calendar2 == null) {
            return;
        }
        if (k(calendar)) {
            this.f9278a.getClass();
            return;
        }
        if (k(calendar2)) {
            this.f9278a.getClass();
            return;
        }
        int iDiffer = calendar2.differ(calendar);
        if (iDiffer >= 0 && j(calendar) && j(calendar2)) {
            if (this.f9278a.w() != -1 && this.f9278a.w() > iDiffer + 1) {
                this.f9278a.getClass();
                return;
            }
            if (this.f9278a.r() != -1 && this.f9278a.r() < iDiffer + 1) {
                this.f9278a.getClass();
                return;
            }
            if (this.f9278a.w() == -1 && iDiffer == 0) {
                com.haibin.calendarview.c cVar = this.f9278a;
                cVar.f9398y0 = calendar;
                cVar.f9400z0 = null;
                cVar.getClass();
                l(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                return;
            }
            com.haibin.calendarview.c cVar2 = this.f9278a;
            cVar2.f9398y0 = calendar;
            cVar2.f9400z0 = calendar2;
            cVar2.getClass();
            l(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (CalendarView.this.f9280c.getVisibility() == 0) {
                return;
            }
            CalendarView.this.f9278a.getClass();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
