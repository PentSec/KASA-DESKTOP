package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMonthView extends BaseView {
    MonthViewPager L;
    protected int M;
    protected int P;
    protected int Q;
    protected int W;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f9229p0;

    public BaseMonthView(Context context) {
        super(context);
    }

    @SuppressLint({"WrongConstant"})
    private void l() {
        this.f9229p0 = b.h(this.M, this.P, this.f9230a.S());
        int iM = b.m(this.M, this.P, this.f9230a.S());
        int iG = b.g(this.M, this.P);
        List<Calendar> listZ = b.z(this.M, this.P, this.f9230a.j(), this.f9230a.S());
        this.f9244v = listZ;
        if (listZ.contains(this.f9230a.j())) {
            this.H = this.f9244v.indexOf(this.f9230a.j());
        } else {
            this.H = this.f9244v.indexOf(this.f9230a.f9390u0);
        }
        if (this.H > 0) {
            this.f9230a.getClass();
        }
        if (this.f9230a.B() == 0) {
            this.Q = 6;
        } else {
            this.Q = ((iM + iG) + this.f9229p0) / 7;
        }
        a();
        invalidate();
    }

    private void n() {
        this.f9230a.getClass();
    }

    protected Calendar getIndex() {
        if (this.f9246x != 0 && this.f9245w != 0) {
            if (this.f9248z > this.f9230a.f() && this.f9248z < getWidth() - this.f9230a.g()) {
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
            n();
        }
        return null;
    }

    @Override // com.haibin.calendarview.BaseView
    void i() {
        super.i();
        this.W = b.k(this.M, this.P, this.f9245w, this.f9230a.S(), this.f9230a.B());
    }

    protected final int k(Calendar calendar) {
        return this.f9244v.indexOf(calendar);
    }

    final void m(int i11, int i12) {
        this.M = i11;
        this.P = i12;
        l();
        this.W = b.k(i11, i12, this.f9245w, this.f9230a.S(), this.f9230a.B());
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.Q != 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(this.W, 1073741824);
        }
        super.onMeasure(i11, i12);
    }

    final void q() {
        this.Q = b.l(this.M, this.P, this.f9230a.S(), this.f9230a.B());
        this.W = b.k(this.M, this.P, this.f9245w, this.f9230a.S(), this.f9230a.B());
        invalidate();
    }

    final void r() {
        l();
        this.W = b.k(this.M, this.P, this.f9245w, this.f9230a.S(), this.f9230a.B());
    }

    final void setSelectedCalendar(Calendar calendar) {
        this.H = this.f9244v.indexOf(calendar);
    }

    @Override // com.haibin.calendarview.BaseView
    protected void f() {
    }

    protected void p() {
    }

    protected void o(int i11, int i12) {
    }
}
