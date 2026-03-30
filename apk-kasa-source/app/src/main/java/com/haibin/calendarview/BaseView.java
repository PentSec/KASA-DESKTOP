package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {
    protected float A;
    boolean B;
    int H;
    int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f9230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Paint f9231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f9232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f9233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f9234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Paint f9235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Paint f9236g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Paint f9237i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Paint f9238k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Paint f9239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Paint f9240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Paint f9241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Paint f9242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    CalendarLayout f9243s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected List<Calendar> f9244v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f9245w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f9246x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected float f9247y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected float f9248z;

    public BaseView(Context context) {
        this(context, null);
    }

    private void c(Context context) {
        this.f9231b.setAntiAlias(true);
        this.f9231b.setTextAlign(Paint.Align.CENTER);
        this.f9231b.setColor(-15658735);
        this.f9231b.setFakeBoldText(true);
        this.f9231b.setTextSize(b.c(context, 14.0f));
        this.f9232c.setAntiAlias(true);
        this.f9232c.setTextAlign(Paint.Align.CENTER);
        this.f9232c.setColor(-1973791);
        this.f9232c.setFakeBoldText(true);
        this.f9232c.setTextSize(b.c(context, 14.0f));
        this.f9233d.setAntiAlias(true);
        this.f9233d.setTextAlign(Paint.Align.CENTER);
        this.f9234e.setAntiAlias(true);
        this.f9234e.setTextAlign(Paint.Align.CENTER);
        this.f9235f.setAntiAlias(true);
        this.f9235f.setTextAlign(Paint.Align.CENTER);
        this.f9236g.setAntiAlias(true);
        this.f9236g.setTextAlign(Paint.Align.CENTER);
        this.f9239o.setAntiAlias(true);
        this.f9239o.setStyle(Paint.Style.FILL);
        this.f9239o.setTextAlign(Paint.Align.CENTER);
        this.f9239o.setColor(-1223853);
        this.f9239o.setFakeBoldText(true);
        this.f9239o.setTextSize(b.c(context, 14.0f));
        this.f9240p.setAntiAlias(true);
        this.f9240p.setStyle(Paint.Style.FILL);
        this.f9240p.setTextAlign(Paint.Align.CENTER);
        this.f9240p.setColor(-1223853);
        this.f9240p.setFakeBoldText(true);
        this.f9240p.setTextSize(b.c(context, 14.0f));
        this.f9237i.setAntiAlias(true);
        this.f9237i.setStyle(Paint.Style.FILL);
        this.f9237i.setStrokeWidth(2.0f);
        this.f9237i.setColor(-1052689);
        this.f9241q.setAntiAlias(true);
        this.f9241q.setTextAlign(Paint.Align.CENTER);
        this.f9241q.setColor(SupportMenu.CATEGORY_MASK);
        this.f9241q.setFakeBoldText(true);
        this.f9241q.setTextSize(b.c(context, 14.0f));
        this.f9242r.setAntiAlias(true);
        this.f9242r.setTextAlign(Paint.Align.CENTER);
        this.f9242r.setColor(SupportMenu.CATEGORY_MASK);
        this.f9242r.setFakeBoldText(true);
        this.f9242r.setTextSize(b.c(context, 14.0f));
        this.f9238k.setAntiAlias(true);
        this.f9238k.setStyle(Paint.Style.FILL);
        this.f9238k.setStrokeWidth(2.0f);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    final void a() {
        Map<String, Calendar> map = this.f9230a.f9386s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f9244v) {
            if (this.f9230a.f9386s0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f9230a.f9386s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f9230a.F() : calendar2.getScheme());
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

    protected final boolean d(Calendar calendar) {
        c cVar = this.f9230a;
        return cVar != null && b.C(calendar, cVar);
    }

    protected final boolean e(Calendar calendar) {
        this.f9230a.getClass();
        return false;
    }

    protected abstract void f();

    final void g() {
        for (Calendar calendar : this.f9244v) {
            calendar.setScheme("");
            calendar.setSchemeColor(0);
            calendar.setSchemes(null);
        }
    }

    protected int getCalendarPaddingLeft() {
        c cVar = this.f9230a;
        if (cVar != null) {
            return cVar.f();
        }
        return 0;
    }

    protected int getCalendarPaddingRight() {
        c cVar = this.f9230a;
        if (cVar != null) {
            return cVar.g();
        }
        return 0;
    }

    protected int getWeekStartWith() {
        c cVar = this.f9230a;
        if (cVar != null) {
            return cVar.S();
        }
        return 1;
    }

    final void h() {
        Map<String, Calendar> map = this.f9230a.f9386s0;
        if (map == null || map.size() == 0) {
            g();
            invalidate();
        } else {
            a();
            invalidate();
        }
    }

    void i() {
        this.f9245w = this.f9230a.e();
        Paint.FontMetrics fontMetrics = this.f9231b.getFontMetrics();
        this.f9247y = ((this.f9245w / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
    }

    final void j() {
        c cVar = this.f9230a;
        if (cVar == null) {
            return;
        }
        this.f9241q.setColor(cVar.i());
        this.f9242r.setColor(this.f9230a.h());
        this.f9231b.setColor(this.f9230a.l());
        this.f9232c.setColor(this.f9230a.D());
        this.f9233d.setColor(this.f9230a.k());
        this.f9234e.setColor(this.f9230a.K());
        this.f9240p.setColor(this.f9230a.L());
        this.f9235f.setColor(this.f9230a.C());
        this.f9236g.setColor(this.f9230a.E());
        this.f9237i.setColor(this.f9230a.H());
        this.f9239o.setColor(this.f9230a.G());
        this.f9231b.setTextSize(this.f9230a.m());
        this.f9232c.setTextSize(this.f9230a.m());
        this.f9241q.setTextSize(this.f9230a.m());
        this.f9239o.setTextSize(this.f9230a.m());
        this.f9240p.setTextSize(this.f9230a.m());
        this.f9233d.setTextSize(this.f9230a.o());
        this.f9234e.setTextSize(this.f9230a.o());
        this.f9242r.setTextSize(this.f9230a.o());
        this.f9235f.setTextSize(this.f9230a.o());
        this.f9236g.setTextSize(this.f9230a.o());
        this.f9238k.setStyle(Paint.Style.FILL);
        this.f9238k.setColor(this.f9230a.M());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9248z = motionEvent.getX();
            this.A = motionEvent.getY();
            this.B = true;
        } else if (action == 1) {
            this.f9248z = motionEvent.getX();
            this.A = motionEvent.getY();
        } else if (action == 2 && this.B) {
            this.B = Math.abs(motionEvent.getY() - this.A) <= 50.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    final void setup(c cVar) {
        this.f9230a = cVar;
        this.I = cVar.S();
        j();
        i();
        b();
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9231b = new Paint();
        this.f9232c = new Paint();
        this.f9233d = new Paint();
        this.f9234e = new Paint();
        this.f9235f = new Paint();
        this.f9236g = new Paint();
        this.f9237i = new Paint();
        this.f9238k = new Paint();
        this.f9239o = new Paint();
        this.f9240p = new Paint();
        this.f9241q = new Paint();
        this.f9242r = new Paint();
        this.B = true;
        this.H = -1;
        c(context);
    }

    protected void b() {
    }
}
