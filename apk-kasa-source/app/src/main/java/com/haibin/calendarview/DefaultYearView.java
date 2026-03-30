package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultYearView extends YearView {
    private int P;

    public DefaultYearView(Context context) {
        super(context);
        this.P = b.c(context, 3.0f);
    }

    @Override // com.haibin.calendarview.YearView
    protected void g(Canvas canvas, int i11, int i12, int i13, int i14, int i15, int i16) {
        canvas.drawText(getContext().getResources().getStringArray(f.month_string_array)[i12 - 1], (i13 + (this.f9336y / 2)) - this.P, i14 + this.A, this.f9332s);
    }

    @Override // com.haibin.calendarview.YearView
    protected boolean j(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11) {
        return false;
    }

    @Override // com.haibin.calendarview.YearView
    protected void k(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12) {
        float f11 = this.f9337z + i12;
        int i13 = i11 + (this.f9336y / 2);
        if (z12) {
            canvas.drawText(String.valueOf(calendar.getDay()), i13, f11, z11 ? this.f9328o : this.f9329p);
        } else if (z11) {
            canvas.drawText(String.valueOf(calendar.getDay()), i13, f11, calendar.isCurrentDay() ? this.f9330q : calendar.isCurrentMonth() ? this.f9328o : this.f9321c);
        } else {
            canvas.drawText(String.valueOf(calendar.getDay()), i13, f11, calendar.isCurrentDay() ? this.f9330q : calendar.isCurrentMonth() ? this.f9320b : this.f9321c);
        }
    }

    @Override // com.haibin.calendarview.YearView
    protected void m(Canvas canvas, int i11, int i12, int i13, int i14, int i15) {
        canvas.drawText(getContext().getResources().getStringArray(f.year_view_week_string_array)[i11], i12 + (i14 / 2), i13 + this.B, this.f9333v);
    }

    @Override // com.haibin.calendarview.YearView
    protected void i(Canvas canvas, Calendar calendar, int i11, int i12) {
    }
}
