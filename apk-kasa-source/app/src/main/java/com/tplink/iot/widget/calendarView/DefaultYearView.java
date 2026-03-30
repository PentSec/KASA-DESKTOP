package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.graphics.Canvas;
import com.tplink.kasa_android.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultYearView extends YearView {
    private int Q;
    private String[] W;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String[] f62981p0;

    public DefaultYearView(Context context) {
        super(context);
        this.W = new String[7];
        this.f62981p0 = new String[12];
        this.Q = b.c(context, 3.0f);
        this.W[0] = getResources().getString(R.string.week_abbreviation_sunday);
        this.W[1] = getResources().getString(R.string.week_abbreviation_monday);
        this.W[2] = getResources().getString(R.string.week_abbreviation_tuesday);
        this.W[3] = getResources().getString(R.string.week_abbreviation_wednesday);
        this.W[4] = getResources().getString(R.string.week_abbreviation_thursday);
        this.W[5] = getResources().getString(R.string.week_abbreviation_friday);
        this.W[6] = getResources().getString(R.string.week_abbreviation_saturday);
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(2, 0);
        for (int i11 = 0; i11 < 12; i11++) {
            this.f62981p0[i11] = calendar.getDisplayName(2, 1, Locale.getDefault());
            calendar.add(2, 1);
        }
    }

    @Override // com.tplink.iot.widget.calendarView.YearView
    protected void g(Canvas canvas, int i11, int i12, int i13, int i14, int i15, int i16) {
        canvas.drawText(this.f62981p0[i12 - 1], (i13 + (this.f63027z / 2)) - this.Q, i14 + this.B, this.f63023v);
    }

    @Override // com.tplink.iot.widget.calendarView.YearView
    protected boolean j(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11) {
        return false;
    }

    @Override // com.tplink.iot.widget.calendarView.YearView
    protected void k(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12) {
        float f11 = this.A + i12;
        int i13 = i11 + (this.f63027z / 2);
        if (z12) {
            canvas.drawText(String.valueOf(calendar.getDay()), i13, f11, z11 ? this.f63019p : this.f63020q);
        } else if (z11) {
            canvas.drawText(String.valueOf(calendar.getDay()), i13, f11, calendar.isCurrentDay() ? this.f63021r : calendar.isCurrentMonth() ? this.f63019p : this.f63012d);
        } else {
            canvas.drawText(String.valueOf(calendar.getDay()), i13, f11, calendar.isCurrentDay() ? this.f63021r : calendar.isCurrentMonth() ? this.f63011c : this.f63012d);
        }
    }

    @Override // com.tplink.iot.widget.calendarView.YearView
    protected void m(Canvas canvas, int i11, int i12, int i13, int i14, int i15) {
        canvas.drawText(this.W[i11], i12 + (i14 / 2), i13 + this.H, this.f63024w);
    }

    @Override // com.tplink.iot.widget.calendarView.YearView
    protected void i(Canvas canvas, Calendar calendar, int i11, int i12) {
    }
}
