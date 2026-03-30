package com.tplink.libbaseui.base.widget.calendar.scrollCalendar;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.tplink.libbaseui.base.widget.calendar.MonthDateView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r00.b;
import rz.d;

/* JADX INFO: compiled from: ScrollCalendarAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
class a extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f64891a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, List<Integer>> f64895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.libbaseui.base.widget.calendar.a f64896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.libbaseui.base.widget.calendar.a f64897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f64898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f64899i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Calendar f64901k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f64903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f64904n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f64900j = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.tplink.libbaseui.base.widget.calendar.a> f64892b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, MonthDateView> f64893c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<Integer>> f64894d = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f64902l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f64905o = false;

    a(Context context) {
        this.f64891a = context;
        this.f64903m = ContextCompat.getColor(context, d.playback_calender_day);
        this.f64904n = ContextCompat.getColor(context, d.playback_calender_invalid_day);
    }

    com.tplink.libbaseui.base.widget.calendar.a a(int i11) {
        return this.f64892b.get(String.valueOf(i11));
    }

    void b(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        this.f64898h = 99;
        this.f64897g = aVar;
        this.f64896f = aVar;
        this.f64892b.clear();
        this.f64892b.put(String.valueOf(this.f64898h), this.f64897g);
    }

    public void c(int i11) {
        this.f64903m = i11;
    }

    public void d(@Nullable Map<String, List<Integer>> map) {
        this.f64895e = map;
        if (map != null) {
            for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
                MonthDateView monthDateView = this.f64893c.get(entry.getKey());
                if (monthDateView != null) {
                    monthDateView.setEnableDays(entry.getValue());
                }
            }
        } else {
            Iterator<MonthDateView> it = this.f64893c.values().iterator();
            while (it.hasNext()) {
                it.next().setEnableDays(null);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
        String strValueOf = String.valueOf(i11);
        MonthDateView monthDateViewRemove = this.f64893c.remove(strValueOf);
        if (monthDateViewRemove != null) {
            monthDateViewRemove.setMonthDateClickListener(null);
            viewGroup.removeView(monthDateViewRemove);
        }
        this.f64892b.remove(strValueOf);
    }

    void e(boolean z11) {
        this.f64900j = z11;
    }

    public void f(boolean z11) {
        this.f64902l = z11;
    }

    public void g(b bVar) {
        this.f64899i = bVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 100;
    }

    void h(Map<String, List<Integer>> map) {
        if (map == null) {
            this.f64894d.clear();
        } else {
            this.f64894d = map;
            for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
                MonthDateView monthDateView = this.f64893c.get(entry.getKey());
                if (monthDateView != null) {
                    monthDateView.setMarkedDays(entry.getValue());
                }
            }
        }
        notifyDataSetChanged();
    }

    public void i(boolean z11) {
        this.f64905o = z11;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i11) {
        MonthDateView monthDateView;
        com.tplink.libbaseui.base.widget.calendar.a aVarClone;
        String strValueOf = String.valueOf(i11);
        if (this.f64893c.containsKey(strValueOf)) {
            monthDateView = this.f64893c.remove(strValueOf);
        } else {
            monthDateView = new MonthDateView(this.f64891a);
            monthDateView.setIgnoreLastDay(this.f64900j);
            monthDateView.setLastDay(this.f64901k);
            monthDateView.setDayColor(this.f64903m);
            monthDateView.setInterceptTouch(this.f64902l);
            monthDateView.setOutOfDateTextColor(this.f64904n);
            monthDateView.setOnlyMarkClick(this.f64905o);
        }
        if (this.f64892b.containsKey(strValueOf)) {
            aVarClone = this.f64892b.get(strValueOf);
        } else {
            aVarClone = this.f64896f.clone();
            int i12 = 99 - i11;
            for (int i13 = 0; i13 < i12; i13++) {
                aVarClone.f();
            }
        }
        if (i11 == this.f64898h) {
            monthDateView.setSelectedDayInfo(this.f64897g);
        } else {
            monthDateView.setSelectedMonth(aVarClone.e(), aVarClone.d());
        }
        Map<String, List<Integer>> map = this.f64895e;
        if (map != null) {
            if (map.containsKey(strValueOf)) {
                monthDateView.setEnableDays(this.f64895e.get(strValueOf));
            } else {
                monthDateView.setEnableDays(new ArrayList());
            }
        }
        if (this.f64894d.containsKey(strValueOf)) {
            monthDateView.setMarkedDays(this.f64894d.get(strValueOf));
        } else {
            monthDateView.setMarkedDays(null);
        }
        monthDateView.setTag(Integer.valueOf(i11));
        monthDateView.setMonthDateClickListener(this.f64899i);
        viewGroup.addView(monthDateView);
        this.f64892b.put(strValueOf, aVarClone);
        this.f64893c.put(strValueOf, monthDateView);
        return monthDateView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void j(int i11) {
        this.f64904n = i11;
    }

    void k(com.tplink.libbaseui.base.widget.calendar.a aVar, int i11) {
        this.f64898h = i11;
        this.f64897g = aVar.clone();
        this.f64892b.put(String.valueOf(i11), aVar);
        String strValueOf = String.valueOf(i11);
        Iterator<Map.Entry<String, MonthDateView>> it = this.f64893c.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            MonthDateView monthDateView = this.f64893c.get(key);
            if (monthDateView != null) {
                if (key.equals(strValueOf)) {
                    monthDateView.setSelectedDayInfo(this.f64897g);
                } else {
                    monthDateView.setNotSelected();
                }
            }
        }
    }

    void l(Calendar calendar, int i11) {
        this.f64901k = calendar;
        this.f64898h = i11;
        String strValueOf = String.valueOf(i11);
        Iterator<Map.Entry<String, MonthDateView>> it = this.f64893c.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            MonthDateView monthDateView = this.f64893c.get(key);
            if (monthDateView != null && key.equals(strValueOf)) {
                monthDateView.m(calendar);
            }
        }
    }
}
