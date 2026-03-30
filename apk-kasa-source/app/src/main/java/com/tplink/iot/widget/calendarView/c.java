package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.tplink.iot.widget.calendarView.CalendarView;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: CalendarViewDelegate.java */
/* JADX INFO: loaded from: classes6.dex */
final class c {
    private int A;
    private int A0;
    private int B;
    Calendar B0;
    private int C;
    Calendar C0;
    private int D;
    private int D0;
    private int E;
    private int E0;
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
    private int f63040a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    boolean f63041a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63042b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private String f63043b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63044c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f63045c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63046d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f63047d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63048e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f63049e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63050f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f63051f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63052g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f63053g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f63054h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f63055h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f63056i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f63057i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f63058j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f63059j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63060k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f63061k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f63062l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f63063l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f63064m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f63065m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f63066n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Calendar f63067n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f63068o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f63069o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f63070p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f63071p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f63072q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f63073q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f63074r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    int f63075r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63076s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    Map<String, Calendar> f63077s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f63078t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    CalendarView.i f63079t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f63080u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    CalendarView.m f63081u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f63082v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    CalendarView.o f63083v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f63084w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    CalendarView.p f63085w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f63086x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    Calendar f63087x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f63088y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    Calendar f63089y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63090z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    Map<String, Calendar> f63091z0 = new HashMap();
    private TimeZone F0 = TimeZone.getDefault();

    c(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.CalendarView);
        this.f63086x = (int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f63088y = (int) typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f63090z = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        int i11 = this.f63086x;
        if (i11 != 0) {
            this.f63088y = i11;
            this.f63090z = i11;
        }
        this.f63054h = typedArrayObtainStyledAttributes.getColor(29, -1);
        this.f63056i = typedArrayObtainStyledAttributes.getColor(26, -1973791);
        this.Q = typedArrayObtainStyledAttributes.getColor(30, 1355796431);
        this.S = typedArrayObtainStyledAttributes.getString(20);
        this.W = typedArrayObtainStyledAttributes.getString(45);
        this.U = typedArrayObtainStyledAttributes.getString(43);
        this.Y = typedArrayObtainStyledAttributes.getString(37);
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(42, b.c(context, 12.0f));
        this.f63065m0 = (int) typedArrayObtainStyledAttributes.getDimension(36, b.c(context, 40.0f));
        this.O = (int) typedArrayObtainStyledAttributes.getDimension(39, b.c(context, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(28);
        this.f63043b0 = string;
        if (TextUtils.isEmpty(string)) {
            this.f63043b0 = "记";
        }
        this.f63069o0 = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.f63071p0 = typedArrayObtainStyledAttributes.getBoolean(44, true);
        this.f63073q0 = typedArrayObtainStyledAttributes.getBoolean(61, true);
        this.f63040a = typedArrayObtainStyledAttributes.getInt(21, 0);
        this.f63044c = typedArrayObtainStyledAttributes.getInt(23, 0);
        this.f63042b = typedArrayObtainStyledAttributes.getInt(40, 1);
        this.f63046d = typedArrayObtainStyledAttributes.getInt(31, 0);
        this.A0 = typedArrayObtainStyledAttributes.getInt(11, Integer.MAX_VALUE);
        this.D0 = typedArrayObtainStyledAttributes.getInt(16, -1);
        int i12 = typedArrayObtainStyledAttributes.getInt(12, -1);
        this.E0 = i12;
        J0(this.D0, i12);
        this.N = typedArrayObtainStyledAttributes.getColor(35, -1);
        this.L = typedArrayObtainStyledAttributes.getColor(38, 0);
        this.M = typedArrayObtainStyledAttributes.getColor(46, -1);
        this.f63052g = typedArrayObtainStyledAttributes.getColor(41, -13421773);
        this.f63048e = typedArrayObtainStyledAttributes.getColor(6, SupportMenu.CATEGORY_MASK);
        this.f63050f = typedArrayObtainStyledAttributes.getColor(5, SupportMenu.CATEGORY_MASK);
        this.R = typedArrayObtainStyledAttributes.getColor(34, 1355796431);
        this.f63062l = typedArrayObtainStyledAttributes.getColor(33, -15658735);
        this.f63064m = typedArrayObtainStyledAttributes.getColor(32, -15658735);
        this.f63060k = typedArrayObtainStyledAttributes.getColor(8, -15658735);
        this.f63058j = typedArrayObtainStyledAttributes.getColor(25, -1973791);
        this.f63066n = typedArrayObtainStyledAttributes.getColor(7, -1973791);
        this.f63068o = typedArrayObtainStyledAttributes.getColor(24, -1973791);
        this.f63045c0 = typedArrayObtainStyledAttributes.getInt(17, 1971);
        this.f63047d0 = typedArrayObtainStyledAttributes.getInt(13, 2055);
        this.f63049e0 = typedArrayObtainStyledAttributes.getInt(19, 1);
        this.f63051f0 = typedArrayObtainStyledAttributes.getInt(15, 12);
        this.f63053g0 = typedArrayObtainStyledAttributes.getInt(18, 1);
        this.f63055h0 = typedArrayObtainStyledAttributes.getInt(14, -1);
        this.f63057i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, b.c(context, 16.0f));
        this.f63059j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, b.c(context, 10.0f));
        this.f63061k0 = (int) typedArrayObtainStyledAttributes.getDimension(0, b.c(context, 56.0f));
        this.f63063l0 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(56, b.c(context, 18.0f));
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(49, b.c(context, 7.0f));
        this.F = typedArrayObtainStyledAttributes.getColor(55, -15658735);
        this.G = typedArrayObtainStyledAttributes.getColor(48, -15658735);
        this.H = typedArrayObtainStyledAttributes.getColor(60, this.Q);
        this.K = typedArrayObtainStyledAttributes.getColor(64, -13421773);
        this.J = typedArrayObtainStyledAttributes.getColor(47, this.f63048e);
        this.I = typedArrayObtainStyledAttributes.getColor(62, -13421773);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(65, b.c(context, 8.0f));
        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(50, b.c(context, 32.0f));
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(63, b.c(context, 0.0f));
        this.f63072q = (int) typedArrayObtainStyledAttributes.getDimension(57, b.c(context, 12.0f));
        this.f63074r = (int) typedArrayObtainStyledAttributes.getDimension(58, b.c(context, 12.0f));
        this.f63076s = (int) typedArrayObtainStyledAttributes.getDimension(59, b.c(context, 12.0f));
        int i13 = this.f63072q;
        if (i13 != 0) {
            this.f63074r = i13;
            this.f63076s = i13;
        }
        this.f63082v = (int) typedArrayObtainStyledAttributes.getDimension(54, b.c(context, 4.0f));
        this.f63084w = (int) typedArrayObtainStyledAttributes.getDimension(51, b.c(context, 4.0f));
        this.f63078t = (int) typedArrayObtainStyledAttributes.getDimension(52, b.c(context, 4.0f));
        this.f63080u = (int) typedArrayObtainStyledAttributes.getDimension(53, b.c(context, 4.0f));
        if (this.f63045c0 <= 1900) {
            this.f63045c0 = 1900;
        }
        if (this.f63047d0 >= 2099) {
            this.f63047d0 = 2099;
        }
        typedArrayObtainStyledAttributes.recycle();
        p0();
    }

    private void E0(int i11, int i12, int i13, int i14) {
        this.f63045c0 = i11;
        this.f63049e0 = i12;
        this.f63047d0 = i13;
        this.f63051f0 = i14;
        if (i13 < this.f63067n0.getYear()) {
            this.f63047d0 = this.f63067n0.getYear();
        }
        if (this.f63055h0 == -1) {
            this.f63055h0 = b.g(this.f63047d0, this.f63051f0);
        }
        this.f63075r0 = (((this.f63067n0.getYear() - this.f63045c0) * 12) + this.f63067n0.getMonth()) - this.f63049e0;
    }

    private void p0() {
        Class<?> cls;
        Class<?> cls2;
        this.f63067n0 = new Calendar();
        Date date = new Date();
        this.f63067n0.setYear(b.d("yyyy", date, this.F0));
        this.f63067n0.setMonth(b.d("MM", date, this.F0));
        this.f63067n0.setDay(b.d("dd", date, this.F0));
        this.f63067n0.setCurrentDay(true);
        E0(this.f63045c0, this.f63049e0, this.f63047d0, this.f63051f0);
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

    void A0(Class<?> cls) {
        this.T = cls;
    }

    int B() {
        return this.f63044c;
    }

    void B0(boolean z11) {
        this.f63069o0 = z11;
    }

    int C() {
        return this.f63068o;
    }

    void C0(int i11) {
        this.f63044c = i11;
    }

    int D() {
        return this.f63058j;
    }

    void D0(boolean z11) {
        this.f63070p = z11;
    }

    int E() {
        return this.f63056i;
    }

    String F() {
        return this.f63043b0;
    }

    void F0(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f63045c0 = i11;
        this.f63049e0 = i12;
        this.f63053g0 = i13;
        this.f63047d0 = i14;
        this.f63051f0 = i15;
        this.f63055h0 = i16;
        if (i16 == -1) {
            this.f63055h0 = b.g(i14, i15);
        }
        this.f63075r0 = (((this.f63067n0.getYear() - this.f63045c0) * 12) + this.f63067n0.getMonth()) - this.f63049e0;
    }

    int G() {
        return this.f63054h;
    }

    void G0(int i11, int i12, int i13) {
        this.Q = i11;
        this.f63054h = i12;
        this.f63056i = i13;
    }

    int H() {
        return this.Q;
    }

    void H0(int i11, int i12, int i13) {
        this.R = i11;
        this.f63062l = i12;
        this.f63064m = i13;
    }

    int I() {
        return this.f63046d;
    }

    void I0(int i11) {
        this.f63046d = i11;
    }

    int J() {
        return this.f63064m;
    }

    final void J0(int i11, int i12) {
        if (i11 > i12 && i12 > 0) {
            this.E0 = i11;
            this.D0 = i11;
            return;
        }
        if (i11 <= 0) {
            this.D0 = -1;
        } else {
            this.D0 = i11;
        }
        if (i12 <= 0) {
            this.E0 = -1;
        } else {
            this.E0 = i12;
        }
    }

    int K() {
        return this.f63062l;
    }

    void K0(int i11, int i12, int i13, int i14, int i15) {
        this.f63048e = i11;
        this.f63058j = i13;
        this.f63060k = i12;
        this.f63066n = i14;
        this.f63068o = i15;
    }

    int L() {
        return this.R;
    }

    void L0(int i11, int i12) {
        this.R = i11;
        this.Q = i12;
    }

    int M() {
        return this.N;
    }

    public void M0(TimeZone timeZone) {
        this.F0 = timeZone;
    }

    Class<?> N() {
        return this.Z;
    }

    void N0(Class<?> cls) {
        this.Z = cls;
    }

    int O() {
        return this.f63065m0;
    }

    void O0(int i11) {
        this.f63042b = i11;
    }

    int P() {
        return this.L;
    }

    void P0(Class<?> cls) {
        this.V = cls;
    }

    int Q() {
        return this.O;
    }

    void Q0(boolean z11) {
        this.f63071p0 = z11;
    }

    int R() {
        return this.f63042b;
    }

    void R0(boolean z11) {
        this.f63073q0 = z11;
    }

    int S() {
        return this.f63052g;
    }

    void S0(int i11, int i12, int i13) {
        this.F = i11;
        this.G = i12;
        this.H = i13;
    }

    int T() {
        return this.P;
    }

    void T0(TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        this.f63067n0.setYear(calendar.get(1));
        this.f63067n0.setMonth(calendar.get(2) + 1);
        this.f63067n0.setDay(calendar.get(5));
    }

    Class<?> U() {
        return this.V;
    }

    final void U0() {
        Map<String, Calendar> map = this.f63077s0;
        if (map == null || map.size() <= 0) {
            c();
            return;
        }
        String string = this.f63087x0.toString();
        if (this.f63077s0.containsKey(string)) {
            this.f63087x0.mergeScheme(this.f63077s0.get(string), F());
        }
    }

    int V() {
        return this.M;
    }

    Class<?> W() {
        return this.X;
    }

    String X() {
        return this.W;
    }

    int Y() {
        return this.J;
    }

    int Z() {
        return this.G;
    }

    final void a(List<Calendar> list) {
        Map<String, Calendar> map = this.f63077s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : list) {
            if (this.f63077s0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f63077s0.get(calendar.toString());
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
        return this.B;
    }

    final void b() {
        this.B0 = null;
        this.C0 = null;
    }

    int b0() {
        return this.D;
    }

    void c() {
        this.f63087x0.clearScheme();
    }

    int c0() {
        return this.f63084w;
    }

    Calendar d() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f63067n0.getYear());
        calendar.setWeek(this.f63067n0.getWeek());
        calendar.setMonth(this.f63067n0.getMonth());
        calendar.setDay(this.f63067n0.getDay());
        calendar.setCurrentDay(true);
        return calendar;
    }

    int d0() {
        return this.f63078t;
    }

    int e() {
        return this.f63061k0;
    }

    int e0() {
        return this.f63080u;
    }

    int f() {
        return this.f63088y;
    }

    int f0() {
        return this.f63082v;
    }

    int g() {
        return this.f63090z;
    }

    int g0() {
        return this.F;
    }

    int h() {
        return this.f63050f;
    }

    int h0() {
        return this.A;
    }

    int i() {
        return this.f63048e;
    }

    int i0() {
        return this.f63074r;
    }

    Calendar j() {
        return this.f63067n0;
    }

    int j0() {
        return this.f63076s;
    }

    int k() {
        return this.f63066n;
    }

    int k0() {
        return this.H;
    }

    int l() {
        return this.f63060k;
    }

    int l0() {
        return this.I;
    }

    int m() {
        return this.f63057i0;
    }

    int m0() {
        return this.E;
    }

    int n() {
        return this.f63040a;
    }

    int n0() {
        return this.K;
    }

    int o() {
        return this.f63059j0;
    }

    int o0() {
        return this.C;
    }

    int p() {
        return this.A0;
    }

    final Calendar q() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f63047d0);
        calendar.setMonth(this.f63051f0);
        calendar.setDay(this.f63055h0);
        calendar.setCurrentDay(calendar.equals(this.f63067n0));
        return calendar;
    }

    boolean q0() {
        return this.f63063l0;
    }

    int r() {
        return this.E0;
    }

    boolean r0() {
        return this.f63069o0;
    }

    int s() {
        return this.f63047d0;
    }

    boolean s0() {
        return this.f63071p0;
    }

    int t() {
        return this.f63055h0;
    }

    boolean t0() {
        return this.f63073q0;
    }

    int u() {
        return this.f63051f0;
    }

    void u0(int i11) {
        this.f63061k0 = i11;
    }

    final Calendar v() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.f63045c0);
        calendar.setMonth(this.f63049e0);
        calendar.setDay(this.f63053g0);
        calendar.setCurrentDay(calendar.equals(this.f63067n0));
        return calendar;
    }

    void v0(int i11) {
        this.f63086x = i11;
        this.f63088y = i11;
        this.f63090z = i11;
    }

    int w() {
        return this.D0;
    }

    void w0(int i11) {
        this.f63088y = i11;
    }

    int x() {
        return this.f63045c0;
    }

    void x0(int i11) {
        this.f63090z = i11;
    }

    int y() {
        return this.f63053g0;
    }

    void y0(int i11) {
        this.f63040a = i11;
    }

    int z() {
        return this.f63049e0;
    }

    void z0(int i11) {
        this.A0 = i11;
    }
}
