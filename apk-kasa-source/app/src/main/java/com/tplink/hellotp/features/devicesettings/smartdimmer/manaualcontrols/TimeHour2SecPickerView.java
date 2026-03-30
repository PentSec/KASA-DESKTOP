package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.libtpmediastatistics.SSLClient;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TimeHour2SecPickerView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduleWheelView f17351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduleWheelView f17352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduleWheelView f17353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduleWheelView f17354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduleWheelView f17355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScheduleWheelView f17356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17357g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private am.a f17358i;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class d implements am.a {
        d() {
        }

        @Override // am.a
        public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
            if (TimeHour2SecPickerView.this.f17351a.getCurrentItem() == 12) {
                TimeHour2SecPickerView.this.f17353c.setCurrentItem(0);
                TimeHour2SecPickerView.this.f17355e.setCurrentItem(0);
            }
            if (TimeHour2SecPickerView.this.f17351a.getCurrentItem() == 0 && TimeHour2SecPickerView.this.f17353c.getCurrentItem() == 0 && TimeHour2SecPickerView.this.f17355e.getCurrentItem() == 0) {
                TimeHour2SecPickerView.this.f17355e.setCurrentItem(1);
            }
        }
    }

    public TimeHour2SecPickerView(Context context) {
        super(context);
        this.f17357g = 300;
        this.f17358i = new d();
    }

    private void a() {
        int i11 = this.f17357g;
        this.f17351a.setCurrentItem(i11 / 3600);
        this.f17353c.setCurrentItem((i11 % 3600) / 60);
        this.f17355e.setCurrentItem(((i11 % 3600) % 60) / 5);
    }

    private void f() {
        this.f17351a.setValueTextSize(20.0f);
        this.f17351a.setItemTextSize(20.0f);
        this.f17352b.setValueTextSize(20.0f);
        this.f17352b.setItemTextSize(20.0f);
        this.f17353c.setValueTextSize(20.0f);
        this.f17353c.setItemTextSize(20.0f);
        this.f17354d.setValueTextSize(20.0f);
        this.f17354d.setItemTextSize(20.0f);
        this.f17355e.setValueTextSize(20.0f);
        this.f17355e.setItemTextSize(20.0f);
        this.f17356f.setValueTextSize(20.0f);
        this.f17356f.setItemTextSize(20.0f);
        this.f17351a.setCyclic(false);
        this.f17352b.setCyclic(false);
        this.f17353c.setCyclic(false);
        this.f17354d.setCyclic(false);
        this.f17355e.setCyclic(false);
        this.f17356f.setCyclic(false);
        this.f17352b.setOnTouchListener(new a());
        this.f17354d.setOnTouchListener(new b());
        this.f17356f.setOnTouchListener(new c());
        ScheduleWheelView scheduleWheelView = this.f17353c;
        Resources resources = getResources();
        int i11 = h.rule_wheel_time_picker_center;
        scheduleWheelView.setCenterDrawable(resources.getDrawable(i11));
        this.f17354d.setCenterDrawable(getResources().getDrawable(i11));
        this.f17351a.setCenterDrawable(getResources().getDrawable(i11));
        this.f17352b.setCenterDrawable(getResources().getDrawable(i11));
        this.f17355e.setCenterDrawable(getResources().getDrawable(i11));
        this.f17356f.setCenterDrawable(getResources().getDrawable(i11));
        this.f17351a.setAdapter(getHourArrayAdapter());
        this.f17352b.setAdapter(getHourTextAdapter());
        this.f17351a.setScrollingRestrictedByBounds(true);
        this.f17351a.o(this.f17358i);
        this.f17353c.setAdapter(getMinsArrayAdapter());
        this.f17354d.setAdapter(getMinTextAdapter());
        this.f17353c.setScrollingRestrictedByBounds(true);
        this.f17353c.o(this.f17358i);
        this.f17355e.setAdapter(getSecArrayAdapter());
        this.f17356f.setAdapter(getSecTextAdapter());
        this.f17355e.setScrollingRestrictedByBounds(true);
        this.f17355e.o(this.f17358i);
    }

    private wd0.a<String> getHourArrayAdapter() {
        String[] strArr = new String[13];
        for (int i11 = 0; i11 < 13; i11++) {
            strArr[i11] = String.format("%01d", Integer.valueOf(i11)).replace("", SSLClient.WHITE_SPACE).trim();
        }
        return new wd0.a<>(strArr);
    }

    private wd0.a<String> getHourTextAdapter() {
        return new wd0.a<>(new String[]{getResources().getString(p.text_hours_lower)});
    }

    private wd0.a<String> getMinTextAdapter() {
        return new wd0.a<>(new String[]{getResources().getString(p.set_auto_off_min)});
    }

    private wd0.a<String> getMinsArrayAdapter() {
        String[] strArr = new String[60];
        for (int i11 = 0; i11 < 60; i11++) {
            strArr[i11] = String.format("%01d", Integer.valueOf(i11)).replace("", SSLClient.WHITE_SPACE).trim();
        }
        return new wd0.a<>(strArr);
    }

    private wd0.a<String> getSecArrayAdapter() {
        String[] strArr = new String[12];
        for (int i11 = 0; i11 < 12; i11++) {
            strArr[i11] = String.format("%01d", Integer.valueOf(i11 * 5)).replace("", SSLClient.WHITE_SPACE).trim();
        }
        return new wd0.a<>(strArr);
    }

    private wd0.a<String> getSecTextAdapter() {
        return new wd0.a<>(new String[]{getResources().getString(p.text_sec)});
    }

    public void e(am.a aVar) {
        this.f17351a.o(aVar);
        this.f17353c.o(aVar);
        this.f17355e.o(aVar);
    }

    public void g(int i11) {
        if (i11 < 5 || i11 > 43200) {
            return;
        }
        this.f17357g = i11;
        a();
    }

    public int getSecs() {
        int currentItem = (this.f17351a.getCurrentItem() * 3600) + (this.f17353c.getCurrentItem() * 60) + (this.f17355e.getCurrentItem() * 5);
        this.f17357g = currentItem;
        return currentItem;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17351a = (ScheduleWheelView) findViewById(i.hour_picker);
        this.f17352b = (ScheduleWheelView) findViewById(i.text_hour);
        this.f17353c = (ScheduleWheelView) findViewById(i.min_picker);
        this.f17354d = (ScheduleWheelView) findViewById(i.text_mins);
        this.f17355e = (ScheduleWheelView) findViewById(i.sec_picker);
        this.f17356f = (ScheduleWheelView) findViewById(i.text_sec);
        f();
    }

    public TimeHour2SecPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17357g = 300;
        this.f17358i = new d();
    }

    public TimeHour2SecPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17357g = 300;
        this.f17358i = new d();
    }
}
