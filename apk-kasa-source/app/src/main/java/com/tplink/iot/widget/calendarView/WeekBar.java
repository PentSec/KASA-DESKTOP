package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class WeekBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f62995a;

    public WeekBar(Context context) {
        super(context);
        if ("com.tplink.iot.widget.calendarView.WeekBar".equals(getClass().getName())) {
            LayoutInflater.from(context).inflate(R.layout.cv_week_bar, (ViewGroup) this, true);
        }
    }

    private String a(int i11, int i12) {
        String[] strArr = {getResources().getString(R.string.week_sun), getResources().getString(R.string.week_mon), getResources().getString(R.string.week_tue), getResources().getString(R.string.week_wed), getResources().getString(R.string.week_thu), getResources().getString(R.string.week_fri), getResources().getString(R.string.week_sat)};
        if (i12 == 1) {
            return strArr[i11];
        }
        if (i12 == 2) {
            return strArr[i11 != 6 ? i11 + 1 : 0];
        }
        return strArr[i11 != 0 ? i11 - 1 : 6];
    }

    protected void c(int i11) {
        if ("com.tplink.iot.widget.calendarView.WeekBar".equalsIgnoreCase(getClass().getName())) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                ((TextView) getChildAt(i12)).setText(a(i12, i11));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        c cVar = this.f62995a;
        super.onMeasure(i11, cVar != null ? View.MeasureSpec.makeMeasureSpec(cVar.O(), 1073741824) : View.MeasureSpec.makeMeasureSpec(b.c(getContext(), 40.0f), 1073741824));
    }

    protected void setTextColor(int i11) {
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            ((TextView) getChildAt(i12)).setTextColor(i11);
        }
    }

    protected void setTextSize(int i11) {
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            ((TextView) getChildAt(i12)).setTextSize(0, i11);
        }
    }

    void setup(c cVar) {
        this.f62995a = cVar;
        if ("com.tplink.iot.widget.calendarView.WeekBar".equalsIgnoreCase(getClass().getName())) {
            setTextSize(this.f62995a.T());
            setTextColor(cVar.S());
            setBackgroundColor(cVar.M());
            setPadding(cVar.f(), 0, cVar.g(), 0);
        }
    }

    protected void b(Calendar calendar, int i11, boolean z11) {
    }
}
