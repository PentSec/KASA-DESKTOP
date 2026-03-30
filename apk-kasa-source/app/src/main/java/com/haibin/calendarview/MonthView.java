package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MonthView extends BaseMonthView {
    public MonthView(Context context) {
        super(context);
    }

    private void s(Canvas canvas, Calendar calendar, int i11, int i12, int i13) {
        int iF = (i12 * this.f9246x) + this.f9230a.f();
        int i14 = i11 * this.f9245w;
        o(iF, i14);
        boolean z11 = i13 == this.H;
        boolean zHasScheme = calendar.hasScheme();
        if (zHasScheme) {
            if ((z11 ? u(canvas, calendar, iF, i14, true) : false) || !z11) {
                this.f9237i.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9230a.H());
                t(canvas, calendar, iF, i14);
            }
        } else if (z11) {
            u(canvas, calendar, iF, i14, false);
        }
        v(canvas, calendar, iF, i14, zHasScheme, z11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        MonthViewPager monthViewPager;
        if (this.B && (index = getIndex()) != null) {
            if (this.f9230a.B() != 1 || index.isCurrentMonth()) {
                if (e(index)) {
                    this.f9230a.getClass();
                    throw null;
                }
                if (!d(index)) {
                    this.f9230a.getClass();
                    return;
                }
                this.H = this.f9244v.indexOf(index);
                if (!index.isCurrentMonth() && (monthViewPager = this.L) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.L.setCurrentItem(this.H < 7 ? currentItem - 1 : currentItem + 1);
                }
                CalendarView.l lVar = this.f9230a.f9388t0;
                if (lVar != null) {
                    lVar.b(index, true);
                }
                if (this.f9243s != null) {
                    if (index.isCurrentMonth()) {
                        this.f9243s.z(this.f9244v.indexOf(index));
                    } else {
                        this.f9243s.A(b.v(index, this.f9230a.S()));
                    }
                }
                this.f9230a.getClass();
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.Q == 0) {
            return;
        }
        this.f9246x = ((getWidth() - this.f9230a.f()) - this.f9230a.g()) / 7;
        p();
        int i11 = this.Q * 7;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.Q) {
            int i14 = i12;
            for (int i15 = 0; i15 < 7; i15++) {
                Calendar calendar = this.f9244v.get(i14);
                if (this.f9230a.B() == 1) {
                    if (i14 > this.f9244v.size() - this.f9229p0) {
                        return;
                    }
                    if (!calendar.isCurrentMonth()) {
                    }
                    i14++;
                } else if (this.f9230a.B() == 2 && i14 >= i11) {
                    return;
                }
                s(canvas, calendar, i13, i15, i14);
                i14++;
            }
            i13++;
            i12 = i14;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f9230a.getClass();
        return false;
    }

    protected abstract void t(Canvas canvas, Calendar calendar, int i11, int i12);

    protected abstract boolean u(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11);

    protected abstract void v(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12);
}
