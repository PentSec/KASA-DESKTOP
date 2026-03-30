package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.tplink.iot.widget.calendarView.CalendarView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WeekView extends BaseWeekView {
    public WeekView(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        if (this.H && (index = getIndex()) != null) {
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
            CalendarView.o oVar = this.f62910a.f63083v0;
            if (oVar != null) {
                oVar.a(index, true);
            }
            if (this.f62924v != null) {
                this.f62924v.A(b.s(index, this.f62910a.R(), this.f62911b));
            }
            CalendarView.m mVar2 = this.f62910a.f63081u0;
            if (mVar2 != null) {
                mVar2.b(index, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f62925w.size() == 0) {
            return;
        }
        this.f62927y = ((getWidth() - this.f62910a.f()) - this.f62910a.g()) / 7;
        o();
        int i11 = 0;
        while (i11 < this.f62925w.size()) {
            int iF = (this.f62927y * i11) + this.f62910a.f();
            n(iF);
            Calendar calendar = this.f62925w.get(i11);
            boolean z11 = i11 == this.I;
            boolean zHasScheme = calendar.hasScheme();
            if (zHasScheme) {
                if ((z11 ? v(canvas, calendar, iF, true) : false) || !z11) {
                    this.f62918k.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f62910a.H());
                    u(canvas, calendar, iF);
                }
            } else if (z11) {
                v(canvas, calendar, iF, false);
            }
            w(canvas, calendar, iF, zHasScheme, z11);
            i11++;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f62910a.getClass();
        return false;
    }

    protected abstract void u(Canvas canvas, Calendar calendar, int i11);

    protected abstract boolean v(Canvas canvas, Calendar calendar, int i11, boolean z11);

    protected abstract void w(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12);
}
