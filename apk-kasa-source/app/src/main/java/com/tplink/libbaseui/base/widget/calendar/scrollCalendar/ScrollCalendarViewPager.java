package com.tplink.libbaseui.base.widget.calendar.scrollCalendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.booking.rtlviewpager.RtlViewPager;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollCalendarViewPager extends RtlViewPager {
    public ScrollCalendarViewPager(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13 = 0;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            childAt.measure(i11, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = childAt.getMeasuredHeight();
            if (measuredHeight > i13) {
                i13 = measuredHeight;
            }
        }
        if (i13 != 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        super.onMeasure(i11, i12);
    }

    public ScrollCalendarViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
