package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class WeekBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f9307a;

    public WeekBar(Context context) {
        super(context);
        if ("com.haibin.calendarview.WeekBar".equals(getClass().getName())) {
            LayoutInflater.from(context).inflate(h.cv_week_bar, (ViewGroup) this, true);
        }
    }

    private String a(int i11, int i12) {
        String[] stringArray = getContext().getResources().getStringArray(f.week_string_array);
        if (i12 == 1) {
            return stringArray[i11];
        }
        if (i12 == 2) {
            return stringArray[i11 == 6 ? 0 : i11 + 1];
        }
        return stringArray[i11 != 0 ? i11 - 1 : 6];
    }

    protected void c(int i11) {
        if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(getClass().getName())) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                ((TextView) getChildAt(i12)).setText(a(i12, i11));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        c cVar = this.f9307a;
        super.onMeasure(i11, cVar != null ? View.MeasureSpec.makeMeasureSpec(cVar.P(), 1073741824) : View.MeasureSpec.makeMeasureSpec(b.c(getContext(), 40.0f), 1073741824));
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
        this.f9307a = cVar;
        if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(getClass().getName())) {
            setTextSize(this.f9307a.U());
            setTextColor(cVar.T());
            setBackgroundColor(cVar.N());
            setPadding(cVar.f(), 0, cVar.g(), 0);
        }
    }

    protected void b(Calendar calendar, int i11, boolean z11) {
    }
}
