package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes7.dex */
public class SimpleMonthView extends MonthView {
    public SimpleMonthView(Context context, AttributeSet attributeSet, a aVar) {
        super(context, attributeSet, aVar);
    }

    @Override // com.wdullaer.materialdatetimepicker.date.MonthView
    public void b(Canvas canvas, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        if (this.f73874s == i13) {
            canvas.drawCircle(i14, i15 - (MonthView.f73857p0 / 3), MonthView.f73858p1, this.f73864d);
        }
        if (!j(i11, i12, i13) || this.f73874s == i13) {
            this.f73862b.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        } else {
            canvas.drawCircle(i14, (i15 + MonthView.f73857p0) - MonthView.f73860x1, MonthView.f73859v1, this.f73864d);
            this.f73862b.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        }
        throw null;
    }
}
