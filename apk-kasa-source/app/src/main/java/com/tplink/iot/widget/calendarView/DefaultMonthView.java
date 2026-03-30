package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultMonthView extends MonthView {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Paint f62975i1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Paint f62976p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f62977v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f62978x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private float f62979y1;

    public DefaultMonthView(Context context) {
        super(context);
        this.f62975i1 = new Paint();
        this.f62976p1 = new Paint();
        this.f62975i1.setTextSize(b.c(context, 8.0f));
        this.f62975i1.setColor(-1);
        this.f62975i1.setAntiAlias(true);
        this.f62975i1.setFakeBoldText(true);
        this.f62976p1.setAntiAlias(true);
        this.f62976p1.setStyle(Paint.Style.FILL);
        this.f62976p1.setTextAlign(Paint.Align.CENTER);
        this.f62976p1.setColor(-1223853);
        this.f62976p1.setFakeBoldText(true);
        this.f62977v1 = b.c(getContext(), 7.0f);
        this.f62978x1 = b.c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.f62976p1.getFontMetrics();
        this.f62979y1 = (this.f62977v1 - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + b.c(getContext(), 1.0f);
    }

    private float x(String str) {
        return this.f62975i1.measureText(str);
    }

    @Override // com.tplink.iot.widget.calendarView.MonthView
    protected void u(Canvas canvas, Calendar calendar, int i11, int i12) {
        this.f62976p1.setColor(calendar.getSchemeColor());
        int i13 = this.f62927y + i11;
        int i14 = this.f62978x1;
        float f11 = this.f62977v1;
        canvas.drawCircle((i13 - i14) - (f11 / 2.0f), i14 + i12 + f11, f11, this.f62976p1);
        canvas.drawText(calendar.getScheme(), (((i11 + this.f62927y) - this.f62978x1) - (this.f62977v1 / 2.0f)) - (x(calendar.getScheme()) / 2.0f), i12 + this.f62978x1 + this.f62979y1, this.f62975i1);
    }

    @Override // com.tplink.iot.widget.calendarView.MonthView
    protected boolean v(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11) {
        this.f62919o.setStyle(Paint.Style.FILL);
        int i13 = this.f62978x1;
        canvas.drawRect(i11 + i13, i12 + i13, (i11 + this.f62927y) - i13, (i12 + this.f62926x) - i13, this.f62919o);
        return true;
    }

    @Override // com.tplink.iot.widget.calendarView.MonthView
    protected void w(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12) {
        int i13 = i11 + (this.f62927y / 2);
        int i14 = i12 - (this.f62926x / 6);
        if (z12) {
            float f11 = i13;
            canvas.drawText(String.valueOf(calendar.getDay()), f11, this.f62928z + i14, this.f62921q);
            canvas.drawText(calendar.getLunar(), f11, this.f62928z + i12 + (this.f62926x / 10), this.f62915f);
        } else if (z11) {
            float f12 = i13;
            canvas.drawText(String.valueOf(calendar.getDay()), f12, this.f62928z + i14, calendar.isCurrentDay() ? this.f62922r : calendar.isCurrentMonth() ? this.f62920p : this.f62913d);
            canvas.drawText(calendar.getLunar(), f12, this.f62928z + i12 + (this.f62926x / 10), calendar.isCurrentDay() ? this.f62923s : this.f62917i);
        } else {
            float f13 = i13;
            canvas.drawText(String.valueOf(calendar.getDay()), f13, this.f62928z + i14, calendar.isCurrentDay() ? this.f62922r : calendar.isCurrentMonth() ? this.f62912c : this.f62913d);
            canvas.drawText(calendar.getLunar(), f13, this.f62928z + i12 + (this.f62926x / 10), calendar.isCurrentDay() ? this.f62923s : calendar.isCurrentMonth() ? this.f62914e : this.f62916g);
        }
    }
}
