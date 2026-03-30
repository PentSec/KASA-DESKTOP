package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WeekView extends BaseWeekView {
    public WeekView(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        if (this.B && (index = getIndex()) != null) {
            if (e(index)) {
                this.f9230a.getClass();
                throw null;
            }
            if (!d(index)) {
                this.f9230a.getClass();
                return;
            }
            this.H = this.f9244v.indexOf(index);
            CalendarView.l lVar = this.f9230a.f9388t0;
            if (lVar != null) {
                lVar.a(index, true);
            }
            if (this.f9243s != null) {
                this.f9243s.A(b.v(index, this.f9230a.S()));
            }
            this.f9230a.getClass();
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f9244v.size() == 0) {
            return;
        }
        this.f9246x = ((getWidth() - this.f9230a.f()) - this.f9230a.g()) / 7;
        o();
        int i11 = 0;
        while (i11 < this.f9244v.size()) {
            int iF = (this.f9246x * i11) + this.f9230a.f();
            n(iF);
            Calendar calendar = this.f9244v.get(i11);
            boolean z11 = i11 == this.H;
            boolean zHasScheme = calendar.hasScheme();
            if (zHasScheme) {
                if ((z11 ? u(canvas, calendar, iF, true) : false) || !z11) {
                    this.f9237i.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9230a.H());
                    t(canvas, calendar, iF);
                }
            } else if (z11) {
                u(canvas, calendar, iF, false);
            }
            v(canvas, calendar, iF, zHasScheme, z11);
            i11++;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f9230a.getClass();
        return false;
    }

    protected abstract void t(Canvas canvas, Calendar calendar, int i11);

    protected abstract boolean u(Canvas canvas, Calendar calendar, int i11, boolean z11);

    protected abstract void v(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12);
}
