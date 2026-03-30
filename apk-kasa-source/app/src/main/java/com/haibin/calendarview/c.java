package com.haibin.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.haibin.calendarview.CalendarView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CalendarViewDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
final class c {
    private int A;
    private int A0;
    private int B;
    private int B0;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private String S;
    private Class<?> T;
    private String U;
    private Class<?> V;
    private String W;
    private Class<?> X;
    private String Y;
    private Class<?> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9349a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    boolean f9350a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9351b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private String f9352b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9353c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f9354c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9355d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f9356d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9357e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f9358e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9359f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f9360f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9361g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f9362g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9363h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f9364h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9365i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f9366i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9367j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f9368j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9369k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f9370k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9371l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f9372l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9373m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f9374m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f9375n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Calendar f9376n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9377o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f9378o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9379p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f9380p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9381q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f9382q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9383r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    int f9384r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9385s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    Map<String, Calendar> f9386s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9387t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    CalendarView.l f9388t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9389u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    Calendar f9390u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9391v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    Calendar f9392v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9393w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    Map<String, Calendar> f9394w0 = new HashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f9395x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f9396x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9397y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    Calendar f9398y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f9399z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    Calendar f9400z0;

    c(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.CalendarView);
        d.i(context);
        this.f9395x = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_calendar_padding, 0.0f);
        this.f9397y = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_calendar_padding_left, 0.0f);
        this.f9399z = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_calendar_padding_right, 0.0f);
        int i11 = this.f9395x;
        if (i11 != 0) {
            this.f9397y = i11;
            this.f9399z = i11;
        }
        this.f9363h = typedArrayObtainStyledAttributes.getColor(i.CalendarView_scheme_text_color, -1);
        this.f9365i = typedArrayObtainStyledAttributes.getColor(i.CalendarView_scheme_lunar_text_color, -1973791);
        this.Q = typedArrayObtainStyledAttributes.getColor(i.CalendarView_scheme_theme_color, 1355796431);
        this.S = typedArrayObtainStyledAttributes.getString(i.CalendarView_month_view);
        this.W = typedArrayObtainStyledAttributes.getString(i.CalendarView_year_view);
        this.U = typedArrayObtainStyledAttributes.getString(i.CalendarView_week_view);
        this.Y = typedArrayObtainStyledAttributes.getString(i.CalendarView_week_bar_view);
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_week_text_size, b.c(context, 12.0f));
        this.f9374m0 = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_week_bar_height, b.c(context, 40.0f));
        this.O = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_week_line_margin, b.c(context, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(i.CalendarView_scheme_text);
        this.f9352b0 = string;
        if (TextUtils.isEmpty(string)) {
            this.f9352b0 = "记";
        }
        this.f9378o0 = typedArrayObtainStyledAttributes.getBoolean(i.CalendarView_month_view_scrollable, true);
        this.f9380p0 = typedArrayObtainStyledAttributes.getBoolean(i.CalendarView_week_view_scrollable, true);
        this.f9382q0 = typedArrayObtainStyledAttributes.getBoolean(i.CalendarView_year_view_scrollable, true);
        this.f9349a = typedArrayObtainStyledAttributes.getInt(i.CalendarView_month_view_auto_select_day, 0);
        this.f9353c = typedArrayObtainStyledAttributes.getInt(i.CalendarView_month_view_show_mode, 0);
        this.f9351b = typedArrayObtainStyledAttributes.getInt(i.CalendarView_week_start_with, 1);
        this.f9355d = typedArrayObtainStyledAttributes.getInt(i.CalendarView_select_mode, 0);
        this.f9396x0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_max_multi_select_size, Integer.MAX_VALUE);
        this.A0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_min_select_range, -1);
        int i12 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_max_select_range, -1);
        this.B0 = i12;
        K0(this.A0, i12);
        this.N = typedArrayObtainStyledAttributes.getColor(i.CalendarView_week_background, -1);
        this.L = typedArrayObtainStyledAttributes.getColor(i.CalendarView_week_line_background, 0);
        this.M = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_background, -1);
        this.f9361g = typedArrayObtainStyledAttributes.getColor(i.CalendarView_week_text_color, -13421773);
        this.f9357e = typedArrayObtainStyledAttributes.getColor(i.CalendarView_current_day_text_color, SupportMenu.CATEGORY_MASK);
        this.f9359f = typedArrayObtainStyledAttributes.getColor(i.CalendarView_current_day_lunar_text_color, SupportMenu.CATEGORY_MASK);
        this.R = typedArrayObtainStyledAttributes.getColor(i.CalendarView_selected_theme_color, 1355796431);
        this.f9371l = typedArrayObtainStyledAttributes.getColor(i.CalendarView_selected_text_color, -15658735);
        this.f9373m = typedArrayObtainStyledAttributes.getColor(i.CalendarView_selected_lunar_text_color, -15658735);
        this.f9369k = typedArrayObtainStyledAttributes.getColor(i.CalendarView_current_month_text_color, -15658735);
        this.f9367j = typedArrayObtainStyledAttributes.getColor(i.CalendarView_other_month_text_color, -1973791);
        this.f9375n = typedArrayObtainStyledAttributes.getColor(i.CalendarView_current_month_lunar_text_color, -1973791);
        this.f9377o = typedArrayObtainStyledAttributes.getColor(i.CalendarView_other_month_lunar_text_color, -1973791);
        this.f9354c0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_min_year, 1971);
        this.f9356d0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_max_year, 2055);
        this.f9358e0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_min_year_month, 1);
        this.f9360f0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_max_year_month, 12);
        this.f9362g0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_min_year_day, 1);
        this.f9364h0 = typedArrayObtainStyledAttributes.getInt(i.CalendarView_max_year_day, -1);
        this.f9366i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_day_text_size, b.c(context, 16.0f));
        this.f9368j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_lunar_text_size, b.c(context, 10.0f));
        this.f9370k0 = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_calendar_height, b.c(context, 56.0f));
        this.f9372l0 = typedArrayObtainStyledAttributes.getBoolean(i.CalendarView_calendar_match_parent, false);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_year_view_month_text_size, b.c(context, 18.0f));
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_year_view_day_text_size, b.c(context, 7.0f));
        this.F = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_month_text_color, -15658735);
        this.G = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_day_text_color, -15658735);
        this.H = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_scheme_color, this.Q);
        this.K = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_week_text_color, -13421773);
        this.J = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_current_day_text_color, this.f9357e);
        this.I = typedArrayObtainStyledAttributes.getColor(i.CalendarView_year_view_select_text_color, -13421773);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_year_view_week_text_size, b.c(context, 8.0f));
        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_year_view_month_height, b.c(context, 32.0f));
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.CalendarView_year_view_week_height, b.c(context, 0.0f));
        this.f9381q = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_padding, b.c(context, 12.0f));
        this.f9383r = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_padding_left, b.c(context, 12.0f));
        this.f9385s = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_padding_right, b.c(context, 12.0f));
        int i13 = this.f9381q;
        if (i13 != 0) {
            this.f9383r = i13;
            this.f9385s = i13;
        }
        this.f9391v = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_month_padding_top, b.c(context, 4.0f));
        this.f9393w = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_month_padding_bottom, b.c(context, 4.0f));
        this.f9387t = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_month_padding_left, b.c(context, 4.0f));
        this.f9389u = (int) typedArrayObtainStyledAttributes.getDimension(i.CalendarView_year_view_month_padding_right, b.c(context, 4.0f));
        if (this.f9354c0 <= 1900) {
            this.f9354c0 = 1900;
        }
        if (this.f9356d0 >= 2099) {
            this.f9356d0 = 2099;
        }
        typedArrayObtainStyledAttributes.recycle();
        q0();
    }

    private void F0(int i11, int i12, int i13, int i14) {
        this.f9354c0 = i11;
        this.f9358e0 = i12;
        this.f9356d0 = i13;
        this.f9360f0 = i14;
        if (i13 < this.f9376n0.getYear()) {
            this.f9356d0 = this.f9376n0.getYear();
        }
        if (this.f9364h0 == -1) {
            this.f9364h0 = b.g(this.f9356d0, this.f9360f0);
        }
        this.f9384r0 = (((this.f9376n0.getYear() - this.f9354c0) * 12) + this.f9376n0.getMonth()) - this.f9358e0;
    }

    private void q0() {
        Class<?> cls;
        Class<?> cls2;
        this.f9376n0 = new Calendar();
        Date date = new Date();
        this.f9376n0.setYear(b.d("yyyy", date));
        this.f9376n0.setMonth(b.d("MM", date));
        this.f9376n0.setDay(b.d("dd", date));
        this.f9376n0.setCurrentDay(true);
        d.l(this.f9376n0);
        F0(this.f9354c0, this.f9358e0, this.f9356d0, this.f9360f0);
        try {
            if (TextUtils.isEmpty(this.Y)) {
                cls2 = WeekBar.class;
                this.Z = cls2;
            } else {
                cls2 = Class.forName(this.Y);
            }
            this.Z = cls2;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            if (TextUtils.isEmpty(this.W)) {
                cls = DefaultYearView.class;
                this.X = cls;
            } else {
                cls = Class.forName(this.W);
            }
            this.X = cls;
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        try {
            this.T = TextUtils.isEmpty(this.S) ? DefaultMonthView.class : Class.forName(this.S);
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        try {
            this.V = TextUtils.isEmpty(this.U) ? DefaultWeekView.class : Class.forName(this.U);
        } catch (Exception e14) {
            e14.printStackTrace();
        }
    }

    Class<?> A() {
        return this.T;
    }

    void A0(int i11) {
        this.f9396x0 = i11;
    }

    int B() {
        return this.f9353c;
    }

    void B0(Class<?> cls) {
        this.T = cls;
    }

    int C() {
        return this.f9377o;
    }

    void C0(boolean z11) {
        this.f9378o0 = z11;
    }

    int D() {
        return this.f9367j;
    }

    void D0(int i11) {
        this.f9353c = i11;
    }

    int E() {
        return this.f9365i;
    }

    void E0(boolean z11) {
        this.f9379p = z11;
    }

    String F() {
        return this.f9352b0;
    }

    int G() {
        return this.f9363h;
    }

    void G0(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f9354c0 = i11;
        this.f9358e0 = i12;
        this.f9362g0 = i13;
        this.f9356d0 = i14;
        this.f9360f0 = i15;
        this.f9364h0 = i16;
        if (i16 == -1) {
            this.f9364h0 = b.g(i14, i15);
        }
        this.f9384r0 = (((this.f9376n0.getYear() - this.f9354c0) * 12) + this.f9376n0.getMonth()) - this.f9358e0;
    }

    int H() {
        return this.Q;
    }

    void H0(int i11, int i12, int i13) {
        this.Q = i11;
        this.f9363h = i12;
        this.f9365i = i13;
    }

    final List<Calendar> I() {
        if (this.f9355d != 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f9398y0 != null && this.f9400z0 != null) {
            java.util.Calendar calendar = java.util.Calendar.getInstance();
            calendar.set(this.f9398y0.getYear(), this.f9398y0.getMonth() - 1, this.f9398y0.getDay());
            calendar.set(this.f9400z0.getYear(), this.f9400z0.getMonth() - 1, this.f9400z0.getDay());
            long timeInMillis = calendar.getTimeInMillis();
            for (long timeInMillis2 = calendar.getTimeInMillis(); timeInMillis2 <= timeInMillis; timeInMillis2 += 86400000) {
                calendar.setTimeInMillis(timeInMillis2);
                Calendar calendar2 = new Calendar();
                calendar2.setYear(calendar.get(1));
                calendar2.setMonth(calendar.get(2) + 1);
                calendar2.setDay(calendar.get(5));
                d.l(calendar2);
                T0(calendar2);
                arrayList.add(calendar2);
            }
            a(arrayList);
        }
        return arrayList;
    }

    void I0(int i11, int i12, int i13) {
        this.R = i11;
        this.f9371l = i12;
        this.f9373m = i13;
    }

    int J() {
        return this.f9355d;
    }

    void J0(int i11) {
        this.f9355d = i11;
    }

    int K() {
        return this.f9373m;
    }

    final void K0(int i11, int i12) {
        if (i11 > i12 && i12 > 0) {
            this.B0 = i11;
            this.A0 = i11;
            return;
        }
        if (i11 <= 0) {
            this.A0 = -1;
        } else {
            this.A0 = i11;
        }
        if (i12 <= 0) {
            this.B0 = -1;
        } else {
            this.B0 = i12;
        }
    }

    int L() {
        return this.f9371l;
    }

    void L0(int i11, int i12, int i13, int i14, int i15) {
        this.f9357e = i11;
        this.f9367j = i13;
        this.f9369k = i12;
        this.f9375n = i14;
        this.f9377o = i15;
    }

    int M() {
        return this.R;
    }

    void M0(int i11, int i12) {
        this.R = i11;
        this.Q = i12;
    }

    int N() {
        return this.N;
    }

    void N0(Class<?> cls) {
        this.Z = cls;
    }

    Class<?> O() {
        return this.Z;
    }

    void O0(int i11) {
        this.f9351b = i11;
    }

    int P() {
        return this.f9374m0;
    }

    void P0(Class<?> cls) {
        this.V = cls;
    }

    int Q() {
        return this.L;
    }

    void Q0(boolean z11) {
        this.f9380p0 = z11;
    }

    int R() {
        return this.O;
    }

    void R0(boolean z11) {
        this.f9382q0 = z11;
    }

    int S() {
        return this.f9351b;
    }

    void S0(int i11, int i12, int i13) {
        this.F = i11;
        this.G = i12;
        this.H = i13;
    }

    int T() {
        return this.f9361g;
    }

    final void T0(Calendar calendar) {
        Map<String, Calendar> map;
        if (calendar == null || (map = this.f9386s0) == null || map.size() == 0) {
            return;
        }
        String string = calendar.toString();
        if (this.f9386s0.containsKey(string)) {
            calendar.mergeScheme(this.f9386s0.get(string), F());
        }
    }

    int U() {
        return this.P;
    }

    final void U0() {
        Map<String, Calendar> map = this.f9386s0;
        if (map == null || map.size() <= 0) {
            c();
            return;
        }
        String string = this.f9390u0.toString();
        if (this.f9386s0.containsKey(string)) {
            this.f9390u0.mergeScheme(this.f9386s0.get(string), F());
        }
    }

    Class<?> V() {
        return this.V;
    }

    int W() {
        return this.M;
    }

    Class<?> X() {
        return this.X;
    }

    String Y() {
        return this.W;
    }

    int Z() {
        return this.J;
    }

    final void a(List<Calendar> list) {
        Map<String, Calendar> map = this.f9386s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : list) {
            if (this.f9386s0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f9386s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? F() : calendar2.getScheme());
                    calendar.setSchemeColor(calendar2.getSchemeColor());
                    calendar.setSchemes(calendar2.getSchemes());
                }
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                calendar.setSchemes(null);
            }
        }
    }

    int a0() {
        return this.G;
    }

    final void b() {
        this.f9398y0 = null;
        this.f9400z0 = null;
    }

    int b0() {
        return this.B;
    }

    void c() {
        this.f9390u0.clearScheme();
    }

    int c0() {
        return this.D;
    }

    Calendar d() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f9376n0.getYear());
        calendar.setWeek(this.f9376n0.getWeek());
        calendar.setMonth(this.f9376n0.getMonth());
        calendar.setDay(this.f9376n0.getDay());
        calendar.setCurrentDay(true);
        d.l(calendar);
        return calendar;
    }

    int d0() {
        return this.f9393w;
    }

    int e() {
        return this.f9370k0;
    }

    int e0() {
        return this.f9387t;
    }

    int f() {
        return this.f9397y;
    }

    int f0() {
        return this.f9389u;
    }

    int g() {
        return this.f9399z;
    }

    int g0() {
        return this.f9391v;
    }

    int h() {
        return this.f9359f;
    }

    int h0() {
        return this.F;
    }

    int i() {
        return this.f9357e;
    }

    int i0() {
        return this.A;
    }

    Calendar j() {
        return this.f9376n0;
    }

    int j0() {
        return this.f9383r;
    }

    int k() {
        return this.f9375n;
    }

    int k0() {
        return this.f9385s;
    }

    int l() {
        return this.f9369k;
    }

    int l0() {
        return this.H;
    }

    int m() {
        return this.f9366i0;
    }

    int m0() {
        return this.I;
    }

    int n() {
        return this.f9349a;
    }

    int n0() {
        return this.E;
    }

    int o() {
        return this.f9368j0;
    }

    int o0() {
        return this.K;
    }

    int p() {
        return this.f9396x0;
    }

    int p0() {
        return this.C;
    }

    final Calendar q() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f9356d0);
        calendar.setMonth(this.f9360f0);
        calendar.setDay(this.f9364h0);
        calendar.setCurrentDay(calendar.equals(this.f9376n0));
        d.l(calendar);
        return calendar;
    }

    int r() {
        return this.B0;
    }

    boolean r0() {
        return this.f9372l0;
    }

    int s() {
        return this.f9356d0;
    }

    boolean s0() {
        return this.f9378o0;
    }

    int t() {
        return this.f9364h0;
    }

    boolean t0() {
        return this.f9380p0;
    }

    int u() {
        return this.f9360f0;
    }

    boolean u0() {
        return this.f9382q0;
    }

    final Calendar v() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f9354c0);
        calendar.setMonth(this.f9358e0);
        calendar.setDay(this.f9362g0);
        calendar.setCurrentDay(calendar.equals(this.f9376n0));
        d.l(calendar);
        return calendar;
    }

    void v0(int i11) {
        this.f9370k0 = i11;
    }

    int w() {
        return this.A0;
    }

    void w0(int i11) {
        this.f9395x = i11;
        this.f9397y = i11;
        this.f9399z = i11;
    }

    int x() {
        return this.f9354c0;
    }

    void x0(int i11) {
        this.f9397y = i11;
    }

    int y() {
        return this.f9362g0;
    }

    void y0(int i11) {
        this.f9399z = i11;
    }

    int z() {
        return this.f9358e0;
    }

    void z0(int i11) {
        this.f9349a = i11;
    }
}
