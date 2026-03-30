package com.tplink.iot.widget.calendarView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.tplink.iot.widget.calendarView.CalendarView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMonthView extends BaseView {
    MonthViewPager M;
    protected int P;
    protected int Q;
    protected int W;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected int f62908b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f62909p0;

    public BaseMonthView(Context context) {
        super(context);
    }

    @SuppressLint({"WrongConstant"})
    private void l() {
        c cVar;
        CalendarView.i iVar;
        this.f62908b1 = b.i(this.P, this.Q, this.f62910a.R(), this.f62911b);
        int iM = b.m(this.P, this.Q, this.f62910a.R(), this.f62911b);
        int iG = b.g(this.P, this.Q);
        List<Calendar> listW = b.w(this.P, this.Q, this.f62910a.j(), this.f62910a.R(), this.f62911b);
        this.f62925w = listW;
        if (listW.contains(this.f62910a.j())) {
            this.I = this.f62925w.indexOf(this.f62910a.j());
        } else {
            this.I = this.f62925w.indexOf(this.f62910a.f63087x0);
        }
        if (this.I > 0 && (iVar = (cVar = this.f62910a).f63079t0) != null && iVar.b(cVar.f63087x0)) {
            this.I = -1;
        }
        if (this.f62910a.B() == 0) {
            this.W = 6;
        } else {
            this.W = ((iM + iG) + this.f62908b1) / 7;
        }
        a();
        invalidate();
    }

    private void n() {
        this.f62910a.getClass();
    }

    protected Calendar getIndex() {
        if (this.f62927y != 0 && this.f62926x != 0) {
            if (this.A > this.f62910a.f() && this.A < getWidth() - this.f62910a.g()) {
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
            n();
        }
        return null;
    }

    @Override // com.tplink.iot.widget.calendarView.BaseView
    void i() {
        super.i();
        this.f62909p0 = b.j(this.P, this.Q, this.f62926x, this.f62910a.R(), this.f62910a.B(), this.f62911b);
    }

    protected final int k(Calendar calendar) {
        return this.f62925w.indexOf(calendar);
    }

    final void m(int i11, int i12) {
        this.P = i11;
        this.Q = i12;
        l();
        this.f62909p0 = b.j(i11, i12, this.f62926x, this.f62910a.R(), this.f62910a.B(), this.f62911b);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.W != 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(this.f62909p0, 1073741824);
        }
        super.onMeasure(i11, i12);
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
        this.W = b.l(this.P, this.Q, this.f62910a.R(), this.f62910a.B(), this.f62911b);
        this.f62909p0 = b.j(this.P, this.Q, this.f62926x, this.f62910a.R(), this.f62910a.B(), this.f62911b);
        invalidate();
    }

    final void s() {
        l();
        this.f62909p0 = b.j(this.P, this.Q, this.f62926x, this.f62910a.R(), this.f62910a.B(), this.f62911b);
    }

    final void setSelectedCalendar(Calendar calendar) {
        this.I = this.f62925w.indexOf(calendar);
    }

    @Override // com.tplink.iot.widget.calendarView.BaseView
    protected void f() {
    }

    protected void p() {
    }

    protected void o(int i11, int i12) {
    }
}
