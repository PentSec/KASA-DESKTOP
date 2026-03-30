package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseWeekView extends BaseView {
    public BaseWeekView(Context context) {
        super(context);
    }

    private void m() {
        this.f62910a.getClass();
    }

    protected Calendar getIndex() {
        if (this.A <= this.f62910a.f() || this.A >= getWidth() - this.f62910a.g()) {
            m();
            return null;
        }
        int iF = ((int) (this.A - this.f62910a.f())) / this.f62927y;
        if (iF >= 7) {
            iF = 6;
        }
        int i11 = ((((int) this.B) / this.f62926x) * 7) + iF;
        if (i11 < 0 || i11 >= this.f62925w.size()) {
            return null;
        }
        return this.f62925w.get(i11);
    }

    final int k(boolean z11) {
        for (int i11 = 0; i11 < this.f62925w.size(); i11++) {
            boolean zD = d(this.f62925w.get(i11));
            if (z11 && zD) {
                return i11;
            }
            if (!z11 && !zD) {
                return i11 - 1;
            }
        }
        return z11 ? 6 : 0;
    }

    final boolean l(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(this.f62911b);
        calendar2.set(this.f62910a.x(), this.f62910a.z() - 1, this.f62910a.y());
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f62926x, 1073741824));
    }

    final void p(Calendar calendar, boolean z11) {
        List<Calendar> list;
        if (this.f62924v == null || this.f62910a.f63083v0 == null || (list = this.f62925w) == null || list.size() == 0) {
            return;
        }
        int iU = b.u(calendar, this.f62910a.R(), this.f62911b);
        if (this.f62925w.contains(this.f62910a.j())) {
            iU = b.u(this.f62910a.j(), this.f62910a.R(), this.f62911b);
        }
        Calendar calendar2 = this.f62925w.get(iU);
        if (this.f62910a.I() != 0) {
            if (this.f62925w.contains(this.f62910a.f63087x0)) {
                calendar2 = this.f62910a.f63087x0;
            } else {
                this.I = -1;
            }
        }
        if (!d(calendar2)) {
            iU = k(l(calendar2));
            calendar2 = this.f62925w.get(iU);
        }
        calendar2.setCurrentDay(calendar2.equals(this.f62910a.j()));
        this.f62910a.f63083v0.a(calendar2, false);
        this.f62924v.A(b.s(calendar2, this.f62910a.R(), this.f62911b));
        c cVar = this.f62910a;
        if (cVar.f63081u0 != null && z11 && cVar.I() == 0) {
            this.f62910a.f63081u0.b(calendar2, false);
        }
        this.f62924v.y();
        if (this.f62910a.I() == 0) {
            this.I = iU;
        }
        c cVar2 = this.f62910a;
        if (!cVar2.f63041a0 && cVar2.f63089y0 != null && calendar.getYear() != this.f62910a.f63089y0.getYear()) {
            this.f62910a.getClass();
        }
        this.f62910a.f63089y0 = calendar2;
        invalidate();
    }

    void q() {
        List<Calendar> list = this.f62925w;
        if (list == null) {
            return;
        }
        if (list.contains(this.f62910a.j())) {
            Iterator<Calendar> it = this.f62925w.iterator();
            while (it.hasNext()) {
                it.next().setCurrentDay(false);
            }
            this.f62925w.get(this.f62925w.indexOf(this.f62910a.j())).setCurrentDay(true);
        }
        invalidate();
    }

    final void r() {
        invalidate();
    }

    final void s() {
        if (this.f62925w.contains(this.f62910a.f63087x0)) {
            return;
        }
        this.I = -1;
        invalidate();
    }

    final void setSelectedCalendar(Calendar calendar) {
        if (this.f62910a.I() != 1 || calendar.equals(this.f62910a.f63087x0)) {
            this.I = this.f62925w.indexOf(calendar);
        }
    }

    final void setup(Calendar calendar) {
        c cVar = this.f62910a;
        this.f62925w = b.x(calendar, cVar, cVar.R(), this.f62911b);
        a();
        invalidate();
    }

    final void t() {
        Calendar calendarF = b.f(this.f62910a.x(), this.f62910a.z(), this.f62910a.y(), ((Integer) getTag()).intValue() + 1, this.f62910a.R(), this.f62911b);
        setSelectedCalendar(this.f62910a.f63087x0);
        setup(calendarF);
    }

    protected void n(int i11) {
    }

    @Override // com.tplink.iot.widget.calendarView.BaseView
    protected void f() {
    }

    protected void o() {
    }
}
