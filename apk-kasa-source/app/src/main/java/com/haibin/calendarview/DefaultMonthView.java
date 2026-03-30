package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultMonthView extends MonthView {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Paint f9290b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Paint f9291i1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f9292p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f9293v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private float f9294x1;

    public DefaultMonthView(Context context) {
        super(context);
        this.f9290b1 = new Paint();
        this.f9291i1 = new Paint();
        this.f9290b1.setTextSize(b.c(context, 8.0f));
        this.f9290b1.setColor(-1);
        this.f9290b1.setAntiAlias(true);
        this.f9290b1.setFakeBoldText(true);
        this.f9291i1.setAntiAlias(true);
        this.f9291i1.setStyle(Paint.Style.FILL);
        this.f9291i1.setTextAlign(Paint.Align.CENTER);
        this.f9291i1.setColor(-1223853);
        this.f9291i1.setFakeBoldText(true);
        this.f9292p1 = b.c(getContext(), 7.0f);
        this.f9293v1 = b.c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.f9291i1.getFontMetrics();
        this.f9294x1 = (this.f9292p1 - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + b.c(getContext(), 1.0f);
    }

    private float w(String str) {
        return this.f9290b1.measureText(str);
    }

    @Override // com.haibin.calendarview.MonthView
    protected void t(Canvas canvas, Calendar calendar, int i11, int i12) {
        this.f9291i1.setColor(calendar.getSchemeColor());
        int i13 = this.f9246x + i11;
        int i14 = this.f9293v1;
        float f11 = this.f9292p1;
        canvas.drawCircle((i13 - i14) - (f11 / 2.0f), i14 + i12 + f11, f11, this.f9291i1);
        canvas.drawText(calendar.getScheme(), (((i11 + this.f9246x) - this.f9293v1) - (this.f9292p1 / 2.0f)) - (w(calendar.getScheme()) / 2.0f), i12 + this.f9293v1 + this.f9294x1, this.f9290b1);
    }

    @Override // com.haibin.calendarview.MonthView
    protected boolean u(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11) {
        this.f9238k.setStyle(Paint.Style.FILL);
        int i13 = this.f9293v1;
        canvas.drawRect(i11 + i13, i12 + i13, (i11 + this.f9246x) - i13, (i12 + this.f9245w) - i13, this.f9238k);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    protected void v(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12) {
        int i13 = i11 + (this.f9246x / 2);
        int i14 = i12 - (this.f9245w / 6);
        if (z12) {
            float f11 = i13;
            canvas.drawText(String.valueOf(calendar.getDay()), f11, this.f9247y + i14, this.f9240p);
            canvas.drawText(calendar.getLunar(), f11, this.f9247y + i12 + (this.f9245w / 10), this.f9234e);
        } else if (z11) {
            float f12 = i13;
            canvas.drawText(String.valueOf(calendar.getDay()), f12, this.f9247y + i14, calendar.isCurrentDay() ? this.f9241q : calendar.isCurrentMonth() ? this.f9239o : this.f9232c);
            canvas.drawText(calendar.getLunar(), f12, this.f9247y + i12 + (this.f9245w / 10), calendar.isCurrentDay() ? this.f9242r : this.f9236g);
        } else {
            float f13 = i13;
            canvas.drawText(String.valueOf(calendar.getDay()), f13, this.f9247y + i14, calendar.isCurrentDay() ? this.f9241q : calendar.isCurrentMonth() ? this.f9231b : this.f9232c);
            canvas.drawText(calendar.getLunar(), f13, this.f9247y + i12 + (this.f9245w / 10), calendar.isCurrentDay() ? this.f9242r : calendar.isCurrentMonth() ? this.f9233d : this.f9235f);
        }
    }
}
