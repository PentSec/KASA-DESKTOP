package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.tplink.iot.widget.calendarView.CalendarView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MonthView extends BaseMonthView {
    public MonthView(Context context) {
        super(context);
    }

    private void t(Canvas canvas, Calendar calendar, int i11, int i12, int i13) {
        int iF = (i12 * this.f62927y) + this.f62910a.f();
        int i14 = i11 * this.f62926x;
        o(iF, i14);
        boolean z11 = i13 == this.I;
        boolean zHasScheme = calendar.hasScheme();
        if (zHasScheme) {
            if ((z11 ? v(canvas, calendar, iF, i14, true) : false) || !z11) {
                this.f62918k.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f62910a.H());
                u(canvas, calendar, iF, i14);
            }
        } else if (z11) {
            v(canvas, calendar, iF, i14, false);
        }
        w(canvas, calendar, iF, i14, zHasScheme, z11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        MonthViewPager monthViewPager;
        if (this.H && (index = getIndex()) != null) {
            if (this.f62910a.B() != 1 || index.isCurrentMonth()) {
                if (e(index)) {
                    this.f62910a.f63079t0.a(index, true);
                    return;
                }
                if (!d(index)) {
                    CalendarView.m mVar = this.f62910a.f63081u0;
                    if (mVar != null) {
                        mVar.a(index);
                        return;
                    }
                    return;
                }
                this.I = this.f62925w.indexOf(index);
                if (!index.isCurrentMonth() && (monthViewPager = this.M) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.M.setCurrentItem(this.I < 7 ? currentItem - 1 : currentItem + 1);
                }
                CalendarView.o oVar = this.f62910a.f63083v0;
                if (oVar != null) {
                    oVar.b(index, true);
                }
                if (this.f62924v != null) {
                    if (index.isCurrentMonth()) {
                        this.f62924v.z(this.f62925w.indexOf(index));
                    } else {
                        this.f62924v.A(b.s(index, this.f62910a.R(), this.f62911b));
                    }
                }
                CalendarView.m mVar2 = this.f62910a.f63081u0;
                if (mVar2 != null) {
                    mVar2.b(index, true);
                }
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.W == 0) {
            return;
        }
        this.f62927y = ((getWidth() - this.f62910a.f()) - this.f62910a.g()) / 7;
        p();
        int i11 = this.W * 7;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.W) {
            int i14 = i12;
            for (int i15 = 0; i15 < 7; i15++) {
                Calendar calendar = this.f62925w.get(i14);
                if (this.f62910a.B() == 1) {
                    if (i14 > this.f62925w.size() - this.f62908b1) {
                        return;
                    }
                    if (!calendar.isCurrentMonth()) {
                    }
                    i14++;
                } else if (this.f62910a.B() == 2 && i14 >= i11) {
                    return;
                }
                t(canvas, calendar, i13, i15, i14);
                i14++;
            }
            i13++;
            i12 = i14;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f62910a.getClass();
        return false;
    }

    protected abstract void u(Canvas canvas, Calendar calendar, int i11, int i12);

    protected abstract boolean v(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11);

    protected abstract void w(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12);
}
