package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultWeekView extends WeekView {
    private Paint M;
    private Paint P;
    private float Q;
    private int W;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f62980p0;

    public DefaultWeekView(Context context) {
        super(context);
        this.M = new Paint();
        this.P = new Paint();
        this.M.setTextSize(b.c(context, 8.0f));
        this.M.setColor(-1);
        this.M.setAntiAlias(true);
        this.M.setFakeBoldText(true);
        this.P.setAntiAlias(true);
        this.P.setStyle(Paint.Style.FILL);
        this.P.setTextAlign(Paint.Align.CENTER);
        this.P.setColor(-1223853);
        this.P.setFakeBoldText(true);
        this.Q = b.c(getContext(), 7.0f);
        this.W = b.c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.P.getFontMetrics();
        this.f62980p0 = (this.Q - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + b.c(getContext(), 1.0f);
    }

    private float x(String str) {
        return this.M.measureText(str);
    }

    @Override // com.tplink.iot.widget.calendarView.WeekView
    protected void u(Canvas canvas, Calendar calendar, int i11) {
        this.P.setColor(calendar.getSchemeColor());
        int i12 = this.f62927y + i11;
        int i13 = this.W;
        float f11 = this.Q;
        canvas.drawCircle((i12 - i13) - (f11 / 2.0f), i13 + f11, f11, this.P);
        canvas.drawText(calendar.getScheme(), (((i11 + this.f62927y) - this.W) - (this.Q / 2.0f)) - (x(calendar.getScheme()) / 2.0f), this.W + this.f62980p0, this.M);
    }

    @Override // com.tplink.iot.widget.calendarView.WeekView
    protected boolean v(Canvas canvas, Calendar calendar, int i11, boolean z11) {
        this.f62919o.setStyle(Paint.Style.FILL);
        canvas.drawRect(i11 + r8, this.W, (i11 + this.f62927y) - r8, this.f62926x - r8, this.f62919o);
        return true;
    }

    @Override // com.tplink.iot.widget.calendarView.WeekView
    protected void w(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12) {
        int i12 = i11 + (this.f62927y / 2);
        int i13 = (-this.f62926x) / 6;
        if (z12) {
            float f11 = i12;
            canvas.drawText(String.valueOf(calendar.getDay()), f11, this.f62928z + i13, this.f62921q);
            canvas.drawText(calendar.getLunar(), f11, this.f62928z + (this.f62926x / 10), this.f62915f);
        } else if (z11) {
            float f12 = i12;
            canvas.drawText(String.valueOf(calendar.getDay()), f12, this.f62928z + i13, calendar.isCurrentDay() ? this.f62922r : calendar.isCurrentMonth() ? this.f62920p : this.f62913d);
            canvas.drawText(calendar.getLunar(), f12, this.f62928z + (this.f62926x / 10), calendar.isCurrentDay() ? this.f62923s : this.f62917i);
        } else {
            float f13 = i12;
            canvas.drawText(String.valueOf(calendar.getDay()), f13, this.f62928z + i13, calendar.isCurrentDay() ? this.f62922r : calendar.isCurrentMonth() ? this.f62912c : this.f62913d);
            canvas.drawText(calendar.getLunar(), f13, this.f62928z + (this.f62926x / 10), calendar.isCurrentDay() ? this.f62923s : calendar.isCurrentMonth() ? this.f62914e : this.f62916g);
        }
    }
}
