package com.tplink.iot.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.widget.calendarView.Calendar;
import com.tplink.iot.widget.calendarView.WeekView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TPWeekView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010 \u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014J \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J0\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0014R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/iot/widget/TPWeekView;", "Lcom/tplink/iot/widget/calendarView/WeekView;", "Landroid/graphics/Canvas;", "canvas", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "", "x", "", "hasScheme", "v", "Lpf0/j;", "u", "isSelected", "w", "Landroid/content/Context;", "M", "Landroid/content/Context;", "mContext", "", "P", "F", "mPadding", "Landroid/graphics/Paint;", "Q", "Landroid/graphics/Paint;", "mMonthPaint", "", "", ExifInterface.LONGITUDE_WEST, "[Ljava/lang/String;", "months", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPWeekView extends WeekView {

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final float mPadding;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final Paint mMonthPaint;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final String[] months;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Map<Integer, View> f62789p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPWeekView(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62789p0 = new LinkedHashMap();
        this.mContext = context;
        this.mPadding = a30.d.a(8, context);
        Paint paint = new Paint();
        this.mMonthPaint = paint;
        this.months = new String[]{"JAN", "FEB", "MAR", "APR", "MAR", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(a30.d.a(12, context));
        paint.setColor(1714631475);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
    }

    @Override // com.tplink.iot.widget.calendarView.WeekView
    protected void u(Canvas canvas, Calendar calendar, int i11) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        kotlin.jvm.internal.j.h(calendar, "calendar");
    }

    @Override // com.tplink.iot.widget.calendarView.WeekView
    protected boolean v(Canvas canvas, Calendar calendar, int x11, boolean hasScheme) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        kotlin.jvm.internal.j.h(calendar, "calendar");
        float f11 = this.mPadding;
        canvas.drawOval(new RectF(x11 + f11, f11, (x11 + this.f62927y) - f11, this.f62926x - f11), this.f62919o);
        return true;
    }

    @Override // com.tplink.iot.widget.calendarView.WeekView
    protected void w(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        kotlin.jvm.internal.j.h(calendar, "calendar");
        int i12 = i11 + (this.f62927y / 2);
        if (z12) {
            canvas.drawText(String.valueOf(calendar.getDay()), i12, this.f62928z, this.f62921q);
        } else if (z11) {
            canvas.drawText(String.valueOf(calendar.getDay()), i12, this.f62928z, calendar.isCurrentDay() ? this.f62922r : calendar.isCurrentMonth() ? this.f62920p : this.f62913d);
        } else {
            canvas.drawText(String.valueOf(calendar.getDay()), i12, this.f62928z, calendar.isCurrentDay() ? this.f62922r : calendar.getTimeInMillis(this.f62911b) < System.currentTimeMillis() ? this.f62912c : this.f62913d);
        }
        if (calendar.getDay() != 1 || z12) {
            return;
        }
        canvas.drawText(this.months[calendar.getMonth() - 1], i12, this.f62928z - a30.d.a(18, this.mContext), this.mMonthPaint);
    }
}
