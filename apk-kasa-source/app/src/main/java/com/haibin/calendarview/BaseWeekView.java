package com.haibin.calendarview;

import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseWeekView extends BaseView {
    public BaseWeekView(Context context) {
        super(context);
    }

    private void m() {
        this.f9230a.getClass();
    }

    protected Calendar getIndex() {
        if (this.f9248z <= this.f9230a.f() || this.f9248z >= getWidth() - this.f9230a.g()) {
            m();
            return null;
        }
        int iF = ((int) (this.f9248z - this.f9230a.f())) / this.f9246x;
        if (iF >= 7) {
            iF = 6;
        }
        int i11 = ((((int) this.A) / this.f9245w) * 7) + iF;
        if (i11 < 0 || i11 >= this.f9244v.size()) {
            return null;
        }
        return this.f9244v.get(i11);
    }

    final int k(boolean z11) {
        for (int i11 = 0; i11 < this.f9244v.size(); i11++) {
            boolean zD = d(this.f9244v.get(i11));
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
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(this.f9230a.x(), this.f9230a.z() - 1, this.f9230a.y());
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f9245w, 1073741824));
    }

    final void p(Calendar calendar, boolean z11) {
        List<Calendar> list;
        if (this.f9243s == null || this.f9230a.f9388t0 == null || (list = this.f9244v) == null || list.size() == 0) {
            return;
        }
        int iX = b.x(calendar, this.f9230a.S());
        if (this.f9244v.contains(this.f9230a.j())) {
            iX = b.x(this.f9230a.j(), this.f9230a.S());
        }
        Calendar calendar2 = this.f9244v.get(iX);
        if (this.f9230a.J() != 0) {
            if (this.f9244v.contains(this.f9230a.f9390u0)) {
                calendar2 = this.f9230a.f9390u0;
            } else {
                this.H = -1;
            }
        }
        if (!d(calendar2)) {
            iX = k(l(calendar2));
            calendar2 = this.f9244v.get(iX);
        }
        calendar2.setCurrentDay(calendar2.equals(this.f9230a.j()));
        this.f9230a.f9388t0.a(calendar2, false);
        this.f9243s.A(b.v(calendar2, this.f9230a.S()));
        this.f9230a.getClass();
        this.f9243s.y();
        if (this.f9230a.J() == 0) {
            this.H = iX;
        }
        c cVar = this.f9230a;
        if (!cVar.f9350a0 && cVar.f9392v0 != null && calendar.getYear() != this.f9230a.f9392v0.getYear()) {
            this.f9230a.getClass();
        }
        this.f9230a.f9392v0 = calendar2;
        invalidate();
    }

    final void q() {
        invalidate();
    }

    final void r() {
        if (this.f9244v.contains(this.f9230a.f9390u0)) {
            return;
        }
        this.H = -1;
        invalidate();
    }

    final void s() {
        Calendar calendarF = b.f(this.f9230a.x(), this.f9230a.z(), this.f9230a.y(), ((Integer) getTag()).intValue() + 1, this.f9230a.S());
        setSelectedCalendar(this.f9230a.f9390u0);
        setup(calendarF);
    }

    final void setSelectedCalendar(Calendar calendar) {
        if (this.f9230a.J() != 1 || calendar.equals(this.f9230a.f9390u0)) {
            this.H = this.f9244v.indexOf(calendar);
        }
    }

    final void setup(Calendar calendar) {
        c cVar = this.f9230a;
        this.f9244v = b.A(calendar, cVar, cVar.S());
        a();
        invalidate();
    }

    @Override // com.haibin.calendarview.BaseView
    protected void f() {
    }

    protected void o() {
    }

    protected void n(int i11) {
    }
}
