package com.tplink.iot.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.tplink.iot.widget.calendarView.Calendar;
import com.tplink.iot.widget.calendarView.MonthView;
import com.tplink.libbaseui.base.core.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TPMonthView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014J,\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014J8\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0014R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/widget/TPMonthView;", "Lcom/tplink/iot/widget/calendarView/MonthView;", "Landroid/graphics/Canvas;", "canvas", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "", "x", "y", "", "hasScheme", "v", "Lpf0/j;", "u", "isSelected", "w", "", "i1", "F", "mPadding", "p1", "mRadio", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPMonthView extends MonthView {

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final float mPadding;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final float mRadio;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public Map<Integer, View> f62787v1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPMonthView(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62787v1 = new LinkedHashMap();
        this.mPadding = a30.d.a(8, context);
        this.mRadio = a30.d.a(22, context);
        this.f62922r.setTextAlign(Paint.Align.CENTER);
        this.f62912c.setTextAlign(Paint.Align.CENTER);
    }

    @Override // com.tplink.iot.widget.calendarView.MonthView
    protected boolean v(Canvas canvas, Calendar calendar, int x11, int y11, boolean hasScheme) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        kotlin.jvm.internal.j.h(calendar, "calendar");
        if (m.i()) {
            canvas.drawCircle(x11 + (this.f62927y / 2), y11 + (this.f62926x / 2), this.mRadio, this.f62919o);
            return true;
        }
        float f11 = this.mPadding;
        canvas.drawOval(new RectF(x11 + f11, y11 + f11, (x11 + this.f62927y) - f11, (y11 + this.f62926x) - f11), this.f62919o);
        return true;
    }

    @Override // com.tplink.iot.widget.calendarView.MonthView
    protected void w(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        kotlin.jvm.internal.j.h(calendar, "calendar");
        int i13 = i11 + (this.f62927y / 2);
        String strValueOf = String.valueOf(calendar.getDay());
        if (z12) {
            canvas.drawText(strValueOf, i13, i12 + this.f62928z, this.f62921q);
        } else {
            canvas.drawText(strValueOf, i13, i12 + this.f62928z, calendar.isCurrentDay() ? this.f62922r : d(calendar) ? this.f62912c : this.f62913d);
        }
    }

    @Override // com.tplink.iot.widget.calendarView.MonthView
    protected void u(Canvas canvas, Calendar calendar, int i11, int i12) {
    }
}
