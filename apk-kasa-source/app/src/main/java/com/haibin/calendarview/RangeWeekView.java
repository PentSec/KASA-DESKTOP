package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RangeWeekView extends BaseWeekView {
    public RangeWeekView(Context context) {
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
            c cVar = this.f9230a;
            Calendar calendar = cVar.f9398y0;
            if (calendar != null && cVar.f9400z0 == null) {
                int iB = b.b(index, calendar);
                if (iB >= 0 && this.f9230a.w() != -1 && this.f9230a.w() > iB + 1) {
                    this.f9230a.getClass();
                    return;
                } else if (this.f9230a.r() != -1 && this.f9230a.r() < b.b(index, this.f9230a.f9398y0) + 1) {
                    this.f9230a.getClass();
                    return;
                }
            }
            c cVar2 = this.f9230a;
            Calendar calendar2 = cVar2.f9398y0;
            if (calendar2 == null || cVar2.f9400z0 != null) {
                cVar2.f9398y0 = index;
                cVar2.f9400z0 = null;
            } else {
                int iCompareTo = index.compareTo(calendar2);
                if (this.f9230a.w() == -1 && iCompareTo <= 0) {
                    c cVar3 = this.f9230a;
                    cVar3.f9398y0 = index;
                    cVar3.f9400z0 = null;
                } else if (iCompareTo < 0) {
                    c cVar4 = this.f9230a;
                    cVar4.f9398y0 = index;
                    cVar4.f9400z0 = null;
                } else if (iCompareTo != 0 || this.f9230a.w() == 1) {
                    this.f9230a.f9400z0 = index;
                } else {
                    this.f9230a.f9400z0 = index;
                }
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
        for (int i11 = 0; i11 < 7; i11++) {
            int iF = (this.f9246x * i11) + this.f9230a.f();
            n(iF);
            Calendar calendar = this.f9244v.get(i11);
            boolean zT = t(calendar);
            boolean zV = v(calendar, i11);
            boolean zU = u(calendar, i11);
            boolean zHasScheme = calendar.hasScheme();
            if (zHasScheme) {
                if ((zT ? x(canvas, calendar, iF, true, zV, zU) : false) || !zT) {
                    this.f9237i.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9230a.H());
                    w(canvas, calendar, iF, zT);
                }
            } else if (zT) {
                x(canvas, calendar, iF, false, zV, zU);
            }
            y(canvas, calendar, iF, zHasScheme, zT);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    protected boolean t(Calendar calendar) {
        if (this.f9230a.f9398y0 == null || e(calendar)) {
            return false;
        }
        c cVar = this.f9230a;
        return cVar.f9400z0 == null ? calendar.compareTo(cVar.f9398y0) == 0 : calendar.compareTo(cVar.f9398y0) >= 0 && calendar.compareTo(this.f9230a.f9400z0) <= 0;
    }

    protected final boolean u(Calendar calendar, int i11) {
        Calendar calendarO;
        if (i11 == this.f9244v.size() - 1) {
            calendarO = b.o(calendar);
            this.f9230a.T0(calendarO);
        } else {
            calendarO = this.f9244v.get(i11 + 1);
        }
        return this.f9230a.f9398y0 != null && t(calendarO);
    }

    protected final boolean v(Calendar calendar, int i11) {
        Calendar calendarP;
        if (i11 == 0) {
            calendarP = b.p(calendar);
            this.f9230a.T0(calendarP);
        } else {
            calendarP = this.f9244v.get(i11 - 1);
        }
        return this.f9230a.f9398y0 != null && t(calendarP);
    }

    protected abstract void w(Canvas canvas, Calendar calendar, int i11, boolean z11);

    protected abstract boolean x(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12, boolean z13);

    protected abstract void y(Canvas canvas, Calendar calendar, int i11, boolean z11, boolean z12);
}
