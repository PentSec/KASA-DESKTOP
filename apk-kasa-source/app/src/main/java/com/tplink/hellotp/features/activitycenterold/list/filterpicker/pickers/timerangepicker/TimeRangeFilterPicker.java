package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.timerangepicker;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import gh.b;
import j9.c;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p9.a;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TimeRangeFilterPicker extends FrameLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a<o9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f11615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o9.a f11616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gh.a f11617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gh.a f11618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o9.b f11619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    DateFormat f11620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    DateFormat f11621g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f11622i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f11623k;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.timerangepicker.TimeRangeFilterPicker$a$a, reason: collision with other inner class name */
        class C0233a implements a.g {
            C0233a() {
            }

            @Override // p9.a.g
            public void a(Date date) {
                TimeRangeFilterPicker.this.f11617c.x(TimeRangeFilterPicker.this.h(date));
                TimeRangeFilterPicker.this.f11616b.e(date.getTime());
                TimeRangeFilterPicker timeRangeFilterPicker = TimeRangeFilterPicker.this;
                timeRangeFilterPicker.i(timeRangeFilterPicker.f11616b);
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p9.a aVarF = new a.f(TimeRangeFilterPicker.this.getContext(), new C0233a()).g(h9.b.c() + 1).h(TimeRangeFilterPicker.this.f11616b.c()).f();
            if (TimeRangeFilterPicker.this.getContext() instanceof Activity) {
                aVarF.o((Activity) TimeRangeFilterPicker.this.getContext());
            }
        }
    }

    class b implements View.OnClickListener {

        class a implements a.g {
            a() {
            }

            @Override // p9.a.g
            public void a(Date date) {
                TimeRangeFilterPicker.this.f11618d.x(TimeRangeFilterPicker.this.h(date));
                TimeRangeFilterPicker.this.f11616b.d(date.getTime());
                TimeRangeFilterPicker timeRangeFilterPicker = TimeRangeFilterPicker.this;
                timeRangeFilterPicker.i(timeRangeFilterPicker.f11616b);
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p9.a aVarF = new a.f(TimeRangeFilterPicker.this.getContext(), new a()).g(h9.b.c() + 1).h(TimeRangeFilterPicker.this.f11616b.b()).f();
            if (TimeRangeFilterPicker.this.getContext() instanceof Activity) {
                aVarF.o((Activity) TimeRangeFilterPicker.this.getContext());
            }
        }
    }

    public TimeRangeFilterPicker(@NonNull Context context) {
        super(context);
        Locale locale = Locale.ENGLISH;
        this.f11620f = new SimpleDateFormat("d MMM, hh:mm a", locale);
        this.f11621g = new SimpleDateFormat("d MMM, HH:mm", locale);
        this.f11622i = new a();
        this.f11623k = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String h(Date date) {
        return android.text.format.DateFormat.is24HourFormat(getContext()) ? this.f11621g.format(date) : this.f11620f.format(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(o9.a aVar) {
        this.f11619e.c(aVar);
        j9.b bVarQ1 = this.f11615a.q1();
        if (bVarQ1 == null) {
            return;
        }
        if (this.f11619e.d()) {
            bVarQ1.c(this.f11619e);
        } else {
            bVarQ1.d(this.f11619e);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void f(o9.a aVar) {
        this.f11616b = aVar;
        if (aVar.b() != 0 && aVar.c() != 0) {
            this.f11617c.x(h(new Date(aVar.c())));
            this.f11618d.x(h(new Date(aVar.b())));
        }
        i(aVar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(i.start_time);
        View viewFindViewById2 = findViewById(i.end_time);
        this.f11617c = new gh.a(viewFindViewById);
        this.f11618d = new gh.a(viewFindViewById2);
        gh.a aVar = this.f11617c;
        b.C0502b c0502bO = new b.C0502b().o(getResources().getString(p.activity_center_time_picker_start_time));
        Resources resources = getResources();
        int i11 = p.activity_center_time_picker_set_time;
        aVar.a(c0502bO.v(resources.getString(i11)).n());
        this.f11618d.a(new b.C0502b().o(getResources().getString(p.activity_center_time_picker_end_time)).v(getResources().getString(i11)).n());
        viewFindViewById.setOnClickListener(this.f11622i);
        viewFindViewById2.setOnClickListener(this.f11623k);
        this.f11619e = new o9.b();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    public void setActivityFilterDelegate(c cVar) {
        this.f11615a = cVar;
    }

    public o9.a getViewModel() {
        return this.f11616b;
    }

    public TimeRangeFilterPicker(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Locale locale = Locale.ENGLISH;
        this.f11620f = new SimpleDateFormat("d MMM, hh:mm a", locale);
        this.f11621g = new SimpleDateFormat("d MMM, HH:mm", locale);
        this.f11622i = new a();
        this.f11623k = new b();
    }

    public TimeRangeFilterPicker(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Locale locale = Locale.ENGLISH;
        this.f11620f = new SimpleDateFormat("d MMM, hh:mm a", locale);
        this.f11621g = new SimpleDateFormat("d MMM, HH:mm", locale);
        this.f11622i = new a();
        this.f11623k = new b();
    }
}
