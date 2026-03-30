package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultWeekView extends WeekView {
    private Paint L;
    private Paint M;
    private float P;
    private int Q;
    private float W;

    public DefaultWeekView(Context context) {
        super(context);
        this.L = new Paint();
        this.M = new Paint();
        this.L.setTextSize(b.c(context, 8.0f));
        this.L.setColor(-1);
        this.L.setAntiAlias(true);
        this.L.setFakeBoldText(true);
        this.M.setAntiAlias(true);
        this.M.setStyle(Paint.Style.FILL);
        this.M.setTextAlign(Paint.Align.CENTER);
        this.M.setColor(-1223853);
        this.M.setFakeBoldText(true);
        this.P = b.c(getContext(), 7.0f);
        this.Q = b.c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.M.getFontMetrics();
        this.W = (this.P - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + b.c(getContext(), 1.0f);
    }

    private float w(String str) {
        return this.L.measureText(str);
    }

    @Override // com.haibin.calendarview.WeekView
    protected void t(Canvas canvas, Calendar calendar, int i11) {
        this.M.setColor(calendar.getSchemeColor());
        int i12 = this.f9246x + i11;
        int i13 = this.Q;
        float f11 = this.P;
        canvas.drawCircle((i12 - i13) - (f11 / 2.0f), i13 + f11, f11, this.M);
        canvas.drawText(calendar.getScheme(), (((i11 + this.f9246x) - this.Q) - (this.P / 2.0f)) - (w(calendar.getScheme()) / 2.0f), this.Q + this.W, this.L);
    }

    @Override // com.haibin.calendarview.WeekView
    protected boolean u(Canvas canvas, Calendar calendar, int i11, boolean z11) {
        this.f9238k.setStyle(Paint.Style.FILL);
        canvas.drawRect(i11 + r8, this.Q, (i11 + this.f9246x) - r8, this.f9245w - r8, this.f9238k);
        return true;
    }

    @Override // com.haibin.calendarview.WeekView
    protected void v(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12) {
        int i12 = i11 + (this.f9246x / 2);
        int i13 = (-this.f9245w) / 6;
        if (z12) {
            float f11 = i12;
            canvas.drawText(String.valueOf(calendar.getDay()), f11, this.f9247y + i13, this.f9240p);
            canvas.drawText(calendar.getLunar(), f11, this.f9247y + (this.f9245w / 10), this.f9234e);
        } else if (z11) {
            float f12 = i12;
            canvas.drawText(String.valueOf(calendar.getDay()), f12, this.f9247y + i13, calendar.isCurrentDay() ? this.f9241q : calendar.isCurrentMonth() ? this.f9239o : this.f9232c);
            canvas.drawText(calendar.getLunar(), f12, this.f9247y + (this.f9245w / 10), calendar.isCurrentDay() ? this.f9242r : this.f9236g);
        } else {
            float f13 = i12;
            canvas.drawText(String.valueOf(calendar.getDay()), f13, this.f9247y + i13, calendar.isCurrentDay() ? this.f9241q : calendar.isCurrentMonth() ? this.f9231b : this.f9232c);
            canvas.drawText(calendar.getLunar(), f13, this.f9247y + (this.f9245w / 10), calendar.isCurrentDay() ? this.f9242r : calendar.isCurrentMonth() ? this.f9233d : this.f9235f);
        }
    }
}
