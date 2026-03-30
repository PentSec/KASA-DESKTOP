package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class YearView extends View {
    protected float A;
    protected float B;
    protected int H;
    protected int I;
    protected int L;
    protected int M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f9319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Paint f9320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f9321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f9322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f9323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Paint f9324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Paint f9325g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Paint f9326i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Paint f9327k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Paint f9328o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Paint f9329p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Paint f9330q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Paint f9331r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Paint f9332s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Paint f9333v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    List<Calendar> f9334w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f9335x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f9336y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected float f9337z;

    public YearView(Context context) {
        this(context, null);
    }

    private void a() {
        Map<String, Calendar> map = this.f9319a.f9386s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f9334w) {
            if (this.f9319a.f9386s0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f9319a.f9386s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f9319a.F() : calendar2.getScheme());
                    calendar.setSchemeColor(calendar2.getSchemeColor());
                    calendar.setSchemes(calendar2.getSchemes());
                }
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                calendar.setSchemes(null);
            }
        }
    }

    private void b(Canvas canvas, Calendar calendar, int i11, int i12, int i13) {
        int iE0 = (i12 * this.f9336y) + this.f9319a.e0();
        int monthViewTop = (i11 * this.f9335x) + getMonthViewTop();
        boolean zEquals = calendar.equals(this.f9319a.f9390u0);
        boolean zHasScheme = calendar.hasScheme();
        if (zHasScheme) {
            if ((zEquals ? j(canvas, calendar, iE0, monthViewTop, true) : false) || !zEquals) {
                this.f9326i.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9319a.H());
                i(canvas, calendar, iE0, monthViewTop);
            }
        } else if (zEquals) {
            j(canvas, calendar, iE0, monthViewTop, false);
        }
        k(canvas, calendar, iE0, monthViewTop, zHasScheme, zEquals);
    }

    private void d() {
        this.f9320b.setAntiAlias(true);
        this.f9320b.setTextAlign(Paint.Align.CENTER);
        this.f9320b.setColor(-15658735);
        this.f9320b.setFakeBoldText(true);
        this.f9321c.setAntiAlias(true);
        this.f9321c.setTextAlign(Paint.Align.CENTER);
        this.f9321c.setColor(-1973791);
        this.f9321c.setFakeBoldText(true);
        this.f9322d.setAntiAlias(true);
        this.f9322d.setTextAlign(Paint.Align.CENTER);
        this.f9323e.setAntiAlias(true);
        this.f9323e.setTextAlign(Paint.Align.CENTER);
        this.f9324f.setAntiAlias(true);
        this.f9324f.setTextAlign(Paint.Align.CENTER);
        this.f9332s.setAntiAlias(true);
        this.f9332s.setFakeBoldText(true);
        this.f9333v.setAntiAlias(true);
        this.f9333v.setFakeBoldText(true);
        this.f9333v.setTextAlign(Paint.Align.CENTER);
        this.f9325g.setAntiAlias(true);
        this.f9325g.setTextAlign(Paint.Align.CENTER);
        this.f9328o.setAntiAlias(true);
        this.f9328o.setStyle(Paint.Style.FILL);
        this.f9328o.setTextAlign(Paint.Align.CENTER);
        this.f9328o.setColor(-1223853);
        this.f9328o.setFakeBoldText(true);
        this.f9329p.setAntiAlias(true);
        this.f9329p.setStyle(Paint.Style.FILL);
        this.f9329p.setTextAlign(Paint.Align.CENTER);
        this.f9329p.setColor(-1223853);
        this.f9329p.setFakeBoldText(true);
        this.f9326i.setAntiAlias(true);
        this.f9326i.setStyle(Paint.Style.FILL);
        this.f9326i.setStrokeWidth(2.0f);
        this.f9326i.setColor(-1052689);
        this.f9330q.setAntiAlias(true);
        this.f9330q.setTextAlign(Paint.Align.CENTER);
        this.f9330q.setColor(SupportMenu.CATEGORY_MASK);
        this.f9330q.setFakeBoldText(true);
        this.f9331r.setAntiAlias(true);
        this.f9331r.setTextAlign(Paint.Align.CENTER);
        this.f9331r.setColor(SupportMenu.CATEGORY_MASK);
        this.f9331r.setFakeBoldText(true);
        this.f9327k.setAntiAlias(true);
        this.f9327k.setStyle(Paint.Style.FILL);
        this.f9327k.setStrokeWidth(2.0f);
    }

    private void f(Canvas canvas) {
        g(canvas, this.H, this.I, this.f9319a.e0(), this.f9319a.g0(), getWidth() - (this.f9319a.f0() * 2), this.f9319a.c0() + this.f9319a.g0());
    }

    private int getMonthViewTop() {
        return this.f9319a.g0() + this.f9319a.c0() + this.f9319a.d0() + this.f9319a.n0();
    }

    private void h(Canvas canvas) {
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.M) {
            int i13 = i11;
            for (int i14 = 0; i14 < 7; i14++) {
                Calendar calendar = this.f9334w.get(i13);
                if (i13 > this.f9334w.size() - this.L) {
                    return;
                }
                if (calendar.isCurrentMonth()) {
                    b(canvas, calendar, i12, i14, i13);
                }
                i13++;
            }
            i12++;
            i11 = i13;
        }
    }

    private void l(Canvas canvas) {
        if (this.f9319a.n0() <= 0) {
            return;
        }
        int iS = this.f9319a.S();
        if (iS > 0) {
            iS--;
        }
        int width = ((getWidth() - this.f9319a.e0()) - this.f9319a.f0()) / 7;
        for (int i11 = 0; i11 < 7; i11++) {
            m(canvas, iS, this.f9319a.e0() + (i11 * width), this.f9319a.c0() + this.f9319a.g0() + this.f9319a.d0(), width, this.f9319a.n0());
            iS++;
            if (iS >= 7) {
                iS = 0;
            }
        }
    }

    final void c(int i11, int i12) {
        this.H = i11;
        this.I = i12;
        this.L = b.h(i11, i12, this.f9319a.S());
        b.m(this.H, this.I, this.f9319a.S());
        this.f9334w = b.z(this.H, this.I, this.f9319a.j(), this.f9319a.S());
        this.M = 6;
        a();
    }

    final void e(int i11, int i12) {
        Rect rect = new Rect();
        this.f9320b.getTextBounds("1", 0, 1, rect);
        int iHeight = (rect.height() * 12) + getMonthViewTop();
        if (i12 < iHeight) {
            i12 = iHeight;
        }
        getLayoutParams().width = i11;
        getLayoutParams().height = i12;
        this.f9335x = (i12 - getMonthViewTop()) / 6;
        Paint.FontMetrics fontMetrics = this.f9320b.getFontMetrics();
        this.f9337z = ((this.f9335x / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
        Paint.FontMetrics fontMetrics2 = this.f9332s.getFontMetrics();
        this.A = ((this.f9319a.c0() / 2) - fontMetrics2.descent) + ((fontMetrics2.bottom - fontMetrics2.top) / 2.0f);
        Paint.FontMetrics fontMetrics3 = this.f9333v.getFontMetrics();
        this.B = ((this.f9319a.n0() / 2) - fontMetrics3.descent) + ((fontMetrics3.bottom - fontMetrics3.top) / 2.0f);
        invalidate();
    }

    protected abstract void g(Canvas canvas, int i11, int i12, int i13, int i14, int i15, int i16);

    protected abstract void i(Canvas canvas, Calendar calendar, int i11, int i12);

    protected abstract boolean j(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11);

    protected abstract void k(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12);

    protected abstract void m(Canvas canvas, int i11, int i12, int i13, int i14, int i15);

    final void o() {
        if (this.f9319a == null) {
            return;
        }
        this.f9320b.setTextSize(r0.b0());
        this.f9328o.setTextSize(this.f9319a.b0());
        this.f9321c.setTextSize(this.f9319a.b0());
        this.f9330q.setTextSize(this.f9319a.b0());
        this.f9329p.setTextSize(this.f9319a.b0());
        this.f9328o.setColor(this.f9319a.l0());
        this.f9320b.setColor(this.f9319a.a0());
        this.f9321c.setColor(this.f9319a.a0());
        this.f9330q.setColor(this.f9319a.Z());
        this.f9329p.setColor(this.f9319a.m0());
        this.f9332s.setTextSize(this.f9319a.i0());
        this.f9332s.setColor(this.f9319a.h0());
        this.f9333v.setColor(this.f9319a.o0());
        this.f9333v.setTextSize(this.f9319a.p0());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f9336y = ((getWidth() - this.f9319a.e0()) - this.f9319a.f0()) / 7;
        n();
        f(canvas);
        l(canvas);
        h(canvas);
    }

    final void setup(c cVar) {
        this.f9319a = cVar;
        o();
    }

    public YearView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9320b = new Paint();
        this.f9321c = new Paint();
        this.f9322d = new Paint();
        this.f9323e = new Paint();
        this.f9324f = new Paint();
        this.f9325g = new Paint();
        this.f9326i = new Paint();
        this.f9327k = new Paint();
        this.f9328o = new Paint();
        this.f9329p = new Paint();
        this.f9330q = new Paint();
        this.f9331r = new Paint();
        this.f9332s = new Paint();
        this.f9333v = new Paint();
        d();
    }

    protected void n() {
    }
}
