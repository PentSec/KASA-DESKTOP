package com.tplink.iot.widget.calendarView;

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
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public abstract class YearView extends View {
    protected float A;
    protected float B;
    protected float H;
    protected int I;
    protected int L;
    protected int M;
    protected int P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f63009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimeZone f63010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f63011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f63012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f63013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Paint f63014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Paint f63015g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Paint f63016i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Paint f63017k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Paint f63018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Paint f63019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Paint f63020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Paint f63021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Paint f63022s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Paint f63023v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected Paint f63024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    List<Calendar> f63025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f63026y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f63027z;

    public YearView(Context context) {
        this(context, null);
    }

    private void a() {
        Map<String, Calendar> map = this.f63009a.f63077s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f63025x) {
            if (this.f63009a.f63077s0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f63009a.f63077s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f63009a.F() : calendar2.getScheme());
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
        int iD0 = (i12 * this.f63027z) + this.f63009a.d0();
        int monthViewTop = (i11 * this.f63026y) + getMonthViewTop();
        boolean zEquals = calendar.equals(this.f63009a.f63087x0);
        boolean zHasScheme = calendar.hasScheme();
        if (zHasScheme) {
            if ((zEquals ? j(canvas, calendar, iD0, monthViewTop, true) : false) || !zEquals) {
                this.f63017k.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f63009a.H());
                i(canvas, calendar, iD0, monthViewTop);
            }
        } else if (zEquals) {
            j(canvas, calendar, iD0, monthViewTop, false);
        }
        k(canvas, calendar, iD0, monthViewTop, zHasScheme, zEquals);
    }

    private void d() {
        this.f63011c.setAntiAlias(true);
        this.f63011c.setTextAlign(Paint.Align.CENTER);
        this.f63011c.setColor(-15658735);
        this.f63011c.setFakeBoldText(true);
        this.f63012d.setAntiAlias(true);
        this.f63012d.setTextAlign(Paint.Align.CENTER);
        this.f63012d.setColor(-1973791);
        this.f63012d.setFakeBoldText(true);
        this.f63013e.setAntiAlias(true);
        this.f63013e.setTextAlign(Paint.Align.CENTER);
        this.f63014f.setAntiAlias(true);
        this.f63014f.setTextAlign(Paint.Align.CENTER);
        this.f63015g.setAntiAlias(true);
        this.f63015g.setTextAlign(Paint.Align.CENTER);
        this.f63023v.setAntiAlias(true);
        this.f63023v.setFakeBoldText(true);
        this.f63024w.setAntiAlias(true);
        this.f63024w.setFakeBoldText(true);
        this.f63024w.setTextAlign(Paint.Align.CENTER);
        this.f63016i.setAntiAlias(true);
        this.f63016i.setTextAlign(Paint.Align.CENTER);
        this.f63019p.setAntiAlias(true);
        this.f63019p.setStyle(Paint.Style.FILL);
        this.f63019p.setTextAlign(Paint.Align.CENTER);
        this.f63019p.setColor(-1223853);
        this.f63019p.setFakeBoldText(true);
        this.f63020q.setAntiAlias(true);
        this.f63020q.setStyle(Paint.Style.FILL);
        this.f63020q.setTextAlign(Paint.Align.CENTER);
        this.f63020q.setColor(-1223853);
        this.f63020q.setFakeBoldText(true);
        this.f63017k.setAntiAlias(true);
        this.f63017k.setStyle(Paint.Style.FILL);
        this.f63017k.setStrokeWidth(2.0f);
        this.f63017k.setColor(-1052689);
        this.f63021r.setAntiAlias(true);
        this.f63021r.setTextAlign(Paint.Align.CENTER);
        this.f63021r.setColor(SupportMenu.CATEGORY_MASK);
        this.f63021r.setFakeBoldText(true);
        this.f63022s.setAntiAlias(true);
        this.f63022s.setTextAlign(Paint.Align.CENTER);
        this.f63022s.setColor(SupportMenu.CATEGORY_MASK);
        this.f63022s.setFakeBoldText(true);
        this.f63018o.setAntiAlias(true);
        this.f63018o.setStyle(Paint.Style.FILL);
        this.f63018o.setStrokeWidth(2.0f);
    }

    private void f(Canvas canvas) {
        g(canvas, this.I, this.L, this.f63009a.d0(), this.f63009a.f0(), getWidth() - (this.f63009a.e0() * 2), this.f63009a.b0() + this.f63009a.f0());
    }

    private int getMonthViewTop() {
        return this.f63009a.f0() + this.f63009a.b0() + this.f63009a.c0() + this.f63009a.m0();
    }

    private void h(Canvas canvas) {
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.P) {
            int i13 = i11;
            for (int i14 = 0; i14 < 7; i14++) {
                Calendar calendar = this.f63025x.get(i13);
                if (i13 > this.f63025x.size() - this.M) {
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
        if (this.f63009a.m0() <= 0) {
            return;
        }
        int iR = this.f63009a.R();
        if (iR > 0) {
            iR--;
        }
        int width = ((getWidth() - this.f63009a.d0()) - this.f63009a.e0()) / 7;
        for (int i11 = 0; i11 < 7; i11++) {
            m(canvas, iR, this.f63009a.d0() + (i11 * width), this.f63009a.b0() + this.f63009a.f0() + this.f63009a.c0(), width, this.f63009a.m0());
            iR++;
            if (iR >= 7) {
                iR = 0;
            }
        }
    }

    final void c(int i11, int i12) {
        this.I = i11;
        this.L = i12;
        this.M = b.i(i11, i12, this.f63009a.R(), this.f63010b);
        b.m(this.I, this.L, this.f63009a.R(), this.f63010b);
        this.f63025x = b.w(this.I, this.L, this.f63009a.j(), this.f63009a.R(), this.f63010b);
        this.P = 6;
        a();
    }

    final void e(int i11, int i12) {
        Rect rect = new Rect();
        this.f63011c.getTextBounds("1", 0, 1, rect);
        int iHeight = (rect.height() * 12) + getMonthViewTop();
        if (i12 < iHeight) {
            i12 = iHeight;
        }
        getLayoutParams().width = i11;
        getLayoutParams().height = i12;
        this.f63026y = (i12 - getMonthViewTop()) / 6;
        Paint.FontMetrics fontMetrics = this.f63011c.getFontMetrics();
        this.A = ((this.f63026y / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
        Paint.FontMetrics fontMetrics2 = this.f63023v.getFontMetrics();
        this.B = ((this.f63009a.b0() / 2) - fontMetrics2.descent) + ((fontMetrics2.bottom - fontMetrics2.top) / 2.0f);
        Paint.FontMetrics fontMetrics3 = this.f63024w.getFontMetrics();
        this.H = ((this.f63009a.m0() / 2) - fontMetrics3.descent) + ((fontMetrics3.bottom - fontMetrics3.top) / 2.0f);
        invalidate();
    }

    protected abstract void g(Canvas canvas, int i11, int i12, int i13, int i14, int i15, int i16);

    protected abstract void i(Canvas canvas, Calendar calendar, int i11, int i12);

    protected abstract boolean j(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11);

    protected abstract void k(Canvas canvas, Calendar calendar, int i11, int i12, boolean z11, boolean z12);

    protected abstract void m(Canvas canvas, int i11, int i12, int i13, int i14, int i15);

    final void o() {
        if (this.f63009a == null) {
            return;
        }
        this.f63011c.setTextSize(r0.a0());
        this.f63019p.setTextSize(this.f63009a.a0());
        this.f63012d.setTextSize(this.f63009a.a0());
        this.f63021r.setTextSize(this.f63009a.a0());
        this.f63020q.setTextSize(this.f63009a.a0());
        this.f63019p.setColor(this.f63009a.k0());
        this.f63011c.setColor(this.f63009a.Z());
        this.f63012d.setColor(this.f63009a.Z());
        this.f63021r.setColor(this.f63009a.Y());
        this.f63020q.setColor(this.f63009a.l0());
        this.f63023v.setTextSize(this.f63009a.h0());
        this.f63023v.setColor(this.f63009a.g0());
        this.f63024w.setColor(this.f63009a.n0());
        this.f63024w.setTextSize(this.f63009a.o0());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f63027z = ((getWidth() - this.f63009a.d0()) - this.f63009a.e0()) / 7;
        n();
        f(canvas);
        l(canvas);
        h(canvas);
    }

    final void setup(c cVar) {
        this.f63009a = cVar;
        o();
    }

    public YearView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63010b = TimeZone.getDefault();
        this.f63011c = new Paint();
        this.f63012d = new Paint();
        this.f63013e = new Paint();
        this.f63014f = new Paint();
        this.f63015g = new Paint();
        this.f63016i = new Paint();
        this.f63017k = new Paint();
        this.f63018o = new Paint();
        this.f63019p = new Paint();
        this.f63020q = new Paint();
        this.f63021r = new Paint();
        this.f63022s = new Paint();
        this.f63023v = new Paint();
        this.f63024w = new Paint();
        d();
    }

    protected void n() {
    }
}
