package com.tplink.libbaseui.base.widget.calendar.scrollCalendar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import r00.b;
import r00.c;
import rz.d;
import rz.f;
import rz.g;
import rz.k;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollCalendar extends FrameLayout implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScrollCalendarViewPager f64883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f64884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeZone f64885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.libbaseui.base.widget.calendar.a f64886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f64887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScrollCalendarStatus f64889g;

    private enum ScrollCalendarStatus {
        HIDDEN,
        SHOWN
    }

    public ScrollCalendar(Context context) {
        this(context, null);
    }

    private int a(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (this.f64886d == null) {
            this.f64886d = new com.tplink.libbaseui.base.widget.calendar.a(aVar.e(), aVar.d(), aVar.c());
        }
        return 99 - (((this.f64886d.e() - aVar.e()) * 12) + (this.f64886d.d() - aVar.d()));
    }

    private void b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.ScrollCalendar);
            int i11 = k.ScrollCalendar_sWeedayColor;
            Context context2 = getContext();
            int i12 = d.background_black;
            typedArrayObtainStyledAttributes.getColor(i11, ContextCompat.getColor(context2, i12));
            typedArrayObtainStyledAttributes.getColor(k.ScrollCalendar_sWeekendColor, ContextCompat.getColor(getContext(), i12));
            int color = typedArrayObtainStyledAttributes.getColor(k.ScrollCalendar_sDayColor, ContextCompat.getColor(context, d.playback_calender_day));
            int color2 = typedArrayObtainStyledAttributes.getColor(k.ScrollCalendar_sInvalidDayColor, ContextCompat.getColor(context, d.playback_calender_invalid_day));
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(k.ScrollCalendar_sOnlyMarkClick, false);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(k.ScrollCalendar_sInterceptTouch, false);
            this.f64884b.c(color);
            this.f64884b.j(color2);
            this.f64884b.i(z11);
            this.f64884b.f(z12);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void c(Context context) {
        this.f64883a = (ScrollCalendarViewPager) LayoutInflater.from(context).inflate(g.widget_scroll_calendar, (ViewGroup) this, true).findViewById(f.widget_scroll_calendar_view_pager);
        a aVar = new a(getContext());
        this.f64884b = aVar;
        this.f64883a.setAdapter(aVar);
        this.f64883a.addOnPageChangeListener(this);
        this.f64883a.setCurrentItem(99);
    }

    public void d(Calendar calendar) {
        this.f64888f = 99;
        this.f64884b.l(calendar, 99);
        this.f64883a.setCurrentItem(this.f64888f);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        com.tplink.libbaseui.base.widget.calendar.a aVarA;
        if (this.f64888f == i11) {
            return;
        }
        this.f64888f = i11;
        if (this.f64887e == null || (aVarA = this.f64884b.a(i11)) == null) {
            return;
        }
        this.f64887e.u8(aVarA.clone());
    }

    public void setCurrentDate(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        this.f64886d = aVar;
        this.f64884b.b(aVar);
        this.f64888f = 99;
    }

    public void setEnableDays(@Nullable List<com.tplink.libbaseui.base.widget.calendar.a> list) {
        if (list == null) {
            this.f64884b.d(null);
            return;
        }
        HashMap map = new HashMap();
        for (com.tplink.libbaseui.base.widget.calendar.a aVar : list) {
            String strValueOf = String.valueOf(a(aVar));
            List arrayList = (List) map.get(strValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(Integer.valueOf(aVar.c()));
            map.put(strValueOf, arrayList);
        }
        this.f64884b.d(map);
    }

    public void setIgnoreLastDay(boolean z11) {
        this.f64884b.e(z11);
    }

    public void setMarkDays(List<com.tplink.libbaseui.base.widget.calendar.a> list) {
        if (list == null) {
            this.f64884b.h(null);
            return;
        }
        HashMap map = new HashMap();
        for (com.tplink.libbaseui.base.widget.calendar.a aVar : list) {
            String strValueOf = String.valueOf(a(aVar));
            List arrayList = (List) map.get(strValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(Integer.valueOf(aVar.c()));
            map.put(strValueOf, arrayList);
        }
        this.f64884b.h(map);
    }

    public void setMonthDateClickListener(b bVar) {
        this.f64884b.g(bVar);
    }

    public void setOnMonthSelectedListener(c cVar) {
        this.f64887e = cVar;
    }

    public void setSelectMonth(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        int iA = a(aVar);
        this.f64888f = iA;
        this.f64883a.setCurrentItem(iA);
    }

    public void setSelectedDay(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f64886d == null) {
            this.f64886d = new com.tplink.libbaseui.base.widget.calendar.a(aVar.e(), aVar.d(), aVar.c());
        }
        int iA = a(aVar);
        this.f64888f = iA;
        this.f64884b.k(aVar, iA);
        this.f64883a.setCurrentItem(this.f64888f);
    }

    public void setTimeZone(TimeZone timeZone, long j11) {
        if (timeZone == null) {
            return;
        }
        if (this.f64886d == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(timeZone);
            calendar.setTimeInMillis(j11);
            this.f64886d = new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        }
        this.f64884b.b(this.f64886d);
        com.tplink.libbaseui.base.widget.calendar.a aVarA = this.f64884b.a(99);
        if (aVarA != null) {
            this.f64887e.u8(aVarA.clone().clone());
        }
    }

    public ScrollCalendar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        c(context);
        b(context, attributeSet);
    }

    public ScrollCalendar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64885c = TimeZone.getDefault();
        this.f64889g = ScrollCalendarStatus.HIDDEN;
        c(context);
        b(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}
