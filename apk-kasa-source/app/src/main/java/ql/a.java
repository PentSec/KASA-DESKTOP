package ql;

import android.util.Log;
import com.tplink.common.c;
import com.tplinkra.iot.devices.common.Stat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: compiled from: StatsCalculator.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f87225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f87226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f87227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f87228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f87229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Calendar f87230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<Calendar> f87231n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<Calendar> f87232o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f87218a = 0.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f87219b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f87220c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f87221d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f87222e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double f87223f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double f87224g = 0.0d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f87233p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f87234q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f87235r = "StatsCalculator";

    public a() {
        k();
    }

    private void k() {
        Calendar calendar = Calendar.getInstance();
        this.f87230m = calendar;
        this.f87225h = c.f(calendar);
        this.f87226i = c.d(this.f87230m);
        this.f87227j = c.a(this.f87230m);
        this.f87228k = this.f87225h - 1;
        int i11 = this.f87226i - 1;
        this.f87229l = i11;
        if (i11 <= 0) {
            this.f87229l = 12;
        }
        l(this.f87230m);
    }

    private void l(Calendar calendar) {
        this.f87231n = new ArrayList();
        this.f87232o = new ArrayList();
        Calendar calendar2 = (Calendar) calendar.clone();
        for (int i11 = 0; i11 < 30; i11++) {
            calendar.add(5, -1);
            Calendar calendar3 = (Calendar) calendar.clone();
            this.f87231n.add(calendar3);
            if (i11 < 7) {
                this.f87232o.add(calendar3);
            }
        }
        this.f87233p = c.d(calendar2) != c.d(calendar);
        this.f87234q = c.f(calendar2) != c.f(calendar);
    }

    public void a() {
        double d11 = this.f87219b;
        if (d11 == 0.0d) {
            this.f87223f = 0.0d;
        } else {
            this.f87223f = d11 / 30.0d;
        }
        double d12 = this.f87220c;
        if (d12 == 0.0d) {
            this.f87224g = 0.0d;
        } else {
            this.f87224g = d12 / 7.0d;
        }
    }

    public double b() {
        return this.f87218a;
    }

    public double c() {
        return this.f87223f;
    }

    public double d() {
        return this.f87219b;
    }

    public double e() {
        return this.f87224g;
    }

    public double f() {
        return this.f87220c;
    }

    public int g() {
        return this.f87226i;
    }

    public int h() {
        return this.f87225h;
    }

    public int i() {
        return this.f87229l;
    }

    public int j() {
        return this.f87228k;
    }

    public boolean m() {
        return this.f87233p;
    }

    public boolean n() {
        return this.f87234q;
    }

    public void o(List<Stat> list) {
        Log.d("StatsCalculator", "process MonthData");
        if (list == null || list.isEmpty() || list.get(0).getMonth() == null) {
            return;
        }
        int iIntValue = list.get(0).getMonth().intValue();
        for (Stat stat : list) {
            if (stat.getStat() == null || stat.getDay() == null) {
                return;
            }
            int iIntValue2 = stat.getDay().intValue();
            double dDoubleValue = stat.getStat().doubleValue();
            for (Calendar calendar : this.f87231n) {
                if (iIntValue == c.d(calendar) && iIntValue2 == c.a(calendar) && dDoubleValue >= 0.0d) {
                    this.f87219b += dDoubleValue;
                    this.f87222e++;
                }
            }
            for (Calendar calendar2 : this.f87232o) {
                if (iIntValue == c.d(calendar2) && iIntValue2 == c.a(calendar2) && dDoubleValue >= 0.0d) {
                    this.f87220c += dDoubleValue;
                    this.f87221d++;
                }
            }
            if (this.f87227j == iIntValue2 && this.f87226i == iIntValue) {
                this.f87218a = stat.getStat().doubleValue();
            }
        }
    }

    public void p() {
        this.f87223f = 0.0d;
        this.f87224g = 0.0d;
        this.f87218a = 0.0d;
        this.f87219b = 0.0d;
        this.f87220c = 0.0d;
        this.f87222e = 0;
        this.f87221d = 0;
    }
}
