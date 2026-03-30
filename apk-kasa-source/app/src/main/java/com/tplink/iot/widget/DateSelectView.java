package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
public class DateSelectView extends LinearLayout implements View.OnClickListener, r00.b, r00.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScrollCalendar f62486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f62487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f62488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f62489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f62490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Calendar f62491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Calendar f62492g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f62493i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f62494k;

    public interface a {
        void Hg(String str, long j11);
    }

    public DateSelectView(Context context) {
        this(context, null);
    }

    private void b(boolean z11) {
        if (z11) {
            this.f62492g.add(2, 1);
        } else {
            this.f62492g.add(2, -1);
        }
        this.f62486a.setSelectMonth(new com.tplink.libbaseui.base.widget.calendar.a(this.f62492g.get(1), this.f62492g.get(2) + 1, 1));
        e(this.f62492g);
    }

    private void c() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        this.f62486a.setIgnoreLastDay(false);
        this.f62486a.d(calendar);
        this.f62486a.setCurrentDate(new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5)));
        this.f62486a.setMonthDateClickListener(this);
        this.f62486a.setOnMonthSelectedListener(this);
        this.f62486a.setMarkDays(null);
        this.f62487b = (ImageView) findViewById(R.id.date_move_backward);
        this.f62488c = (ImageView) findViewById(R.id.date_move_forward);
        this.f62489d = (TextView) findViewById(R.id.date_cur_date);
        this.f62490e = (TextView) findViewById(R.id.date_today);
        this.f62487b.setOnClickListener(this);
        this.f62488c.setOnClickListener(this);
        this.f62490e.setOnClickListener(this);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        this.f62492g = calendar2;
        d();
    }

    private void d() {
        this.f62486a.setSelectedDay(new com.tplink.libbaseui.base.widget.calendar.a(this.f62492g.get(1), this.f62492g.get(2) + 1, -1));
        e(this.f62492g);
    }

    private void e(Calendar calendar) {
        this.f62489d.setText(new SimpleDateFormat("yyyy-MM").format(calendar.getTime()));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        g(this.f62492g, calendar2);
        this.f62490e.setVisibility(a0.j(this.f62491f, calendar2) ? 8 : 0);
    }

    private void f(int i11, int i12, int i13) {
        if (this.f62491f == null) {
            this.f62491f = Calendar.getInstance();
        }
        this.f62491f.set(1, i11);
        this.f62491f.set(2, i12);
        this.f62491f.set(5, i13);
        int i14 = i12 + 1;
        this.f62486a.setSelectedDay(new com.tplink.libbaseui.base.widget.calendar.a(i11, i14, i13));
        this.f62486a.setSelectMonth(new com.tplink.libbaseui.base.widget.calendar.a(i11, i14, i13));
        e(this.f62491f);
    }

    private void g(Calendar calendar, Calendar calendar2) {
        boolean zM = a0.m(calendar, calendar2);
        this.f62488c.setEnabled(!zM);
        this.f62488c.setAlpha(zM ? 0.4f : 1.0f);
    }

    private Calendar getCurrentSelectDate() {
        if (this.f62491f == null) {
            this.f62491f = Calendar.getInstance();
        }
        return this.f62491f;
    }

    @Override // r00.b
    public void Xd(int i11, int i12, int i13) {
        f(i11, i12, i13);
        a aVar = this.f62494k;
        if (aVar != null) {
            aVar.Hg(this.f62493i, getCurrentSelectDate().getTimeInMillis());
        }
    }

    public void a() {
        this.f62491f = null;
        this.f62486a.setMarkDays(null);
        d();
        a aVar = this.f62494k;
        if (aVar != null) {
            aVar.Hg(this.f62493i, -1L);
        }
    }

    public String getCallbackTag() {
        return this.f62493i;
    }

    public Long getEndTime() {
        Calendar calendar = this.f62491f;
        if (calendar == null) {
            return null;
        }
        calendar.set(calendar.get(1), this.f62491f.get(2), this.f62491f.get(5), 23, 59, 59);
        return Long.valueOf(this.f62491f.getTimeInMillis());
    }

    public Long getStartTime() {
        Calendar calendar = this.f62491f;
        if (calendar == null) {
            return null;
        }
        calendar.set(calendar.get(1), this.f62491f.get(2), this.f62491f.get(5), 0, 0, 0);
        return Long.valueOf(this.f62491f.getTimeInMillis());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.date_move_backward /* 2131363418 */:
                b(false);
                break;
            case R.id.date_move_forward /* 2131363419 */:
                b(true);
                break;
            case R.id.date_today /* 2131363425 */:
                Calendar currentSelectDate = getCurrentSelectDate();
                long jCurrentTimeMillis = System.currentTimeMillis();
                currentSelectDate.setTimeInMillis(jCurrentTimeMillis);
                this.f62492g.setTimeInMillis(jCurrentTimeMillis);
                f(currentSelectDate.get(1), currentSelectDate.get(2), currentSelectDate.get(5));
                a aVar = this.f62494k;
                if (aVar != null) {
                    aVar.Hg(this.f62493i, getCurrentSelectDate().getTimeInMillis());
                }
                break;
        }
    }

    public void setCallbackTag(String str) {
        this.f62493i = str;
    }

    public void setOnSelectDateListener(a aVar, String str) {
        this.f62494k = aVar;
        this.f62493i = str;
    }

    public void setTime(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        this.f62492g.setTimeInMillis(j11);
        f(calendar.get(1), calendar.get(2), calendar.get(5));
    }

    @Override // r00.c
    public void u8(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (aVar == null) {
            return;
        }
        com.tplink.libbaseui.base.widget.calendar.a aVar2 = new com.tplink.libbaseui.base.widget.calendar.a(this.f62492g.get(1), this.f62492g.get(2) + 1, this.f62492g.get(5));
        if (aVar.b(aVar2) > 0) {
            this.f62492g.add(2, 1);
        } else if (aVar.b(aVar2) < 0) {
            this.f62492g.add(2, -1);
        }
        this.f62486a.setSelectMonth(aVar);
        e(this.f62492g);
    }

    public DateSelectView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DateSelectView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.view_date_select_layout, (ViewGroup) this, true);
        this.f62486a = (ScrollCalendar) findViewById(R.id.scroll_calendar);
        c();
    }
}
