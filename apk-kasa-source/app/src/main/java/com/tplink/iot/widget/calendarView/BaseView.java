package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.tplink.iot.widget.calendarView.CalendarView;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {
    protected float A;
    protected float B;
    boolean H;
    int I;
    int L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f62910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TimeZone f62911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f62912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f62913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f62914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Paint f62915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Paint f62916g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Paint f62917i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Paint f62918k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Paint f62919o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Paint f62920p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Paint f62921q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Paint f62922r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Paint f62923s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    CalendarLayout f62924v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected List<Calendar> f62925w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f62926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f62927y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected float f62928z;

    public BaseView(Context context) {
        this(context, null);
    }

    private void c(Context context) {
        this.f62912c.setAntiAlias(true);
        this.f62912c.setTextAlign(Paint.Align.CENTER);
        this.f62912c.setColor(-15658735);
        this.f62912c.setFakeBoldText(true);
        this.f62912c.setTextSize(b.c(context, 14.0f));
        this.f62913d.setAntiAlias(true);
        this.f62913d.setTextAlign(Paint.Align.CENTER);
        this.f62913d.setColor(-1973791);
        this.f62913d.setFakeBoldText(true);
        this.f62913d.setTextSize(b.c(context, 14.0f));
        this.f62914e.setAntiAlias(true);
        this.f62914e.setTextAlign(Paint.Align.CENTER);
        this.f62915f.setAntiAlias(true);
        this.f62915f.setTextAlign(Paint.Align.CENTER);
        this.f62916g.setAntiAlias(true);
        this.f62916g.setTextAlign(Paint.Align.CENTER);
        this.f62917i.setAntiAlias(true);
        this.f62917i.setTextAlign(Paint.Align.CENTER);
        this.f62920p.setAntiAlias(true);
        this.f62920p.setStyle(Paint.Style.FILL);
        this.f62920p.setTextAlign(Paint.Align.CENTER);
        this.f62920p.setColor(-1223853);
        this.f62920p.setFakeBoldText(true);
        this.f62920p.setTextSize(b.c(context, 14.0f));
        this.f62921q.setAntiAlias(true);
        this.f62921q.setStyle(Paint.Style.FILL);
        this.f62921q.setTextAlign(Paint.Align.CENTER);
        this.f62921q.setColor(-1223853);
        this.f62921q.setFakeBoldText(true);
        this.f62921q.setTextSize(b.c(context, 14.0f));
        this.f62918k.setAntiAlias(true);
        this.f62918k.setStyle(Paint.Style.FILL);
        this.f62918k.setStrokeWidth(2.0f);
        this.f62918k.setColor(-1052689);
        this.f62922r.setAntiAlias(true);
        this.f62922r.setTextAlign(Paint.Align.CENTER);
        this.f62922r.setColor(SupportMenu.CATEGORY_MASK);
        this.f62922r.setFakeBoldText(true);
        this.f62922r.setTextSize(b.c(context, 14.0f));
        this.f62923s.setAntiAlias(true);
        this.f62923s.setTextAlign(Paint.Align.CENTER);
        this.f62923s.setColor(SupportMenu.CATEGORY_MASK);
        this.f62923s.setFakeBoldText(true);
        this.f62923s.setTextSize(b.c(context, 14.0f));
        this.f62919o.setAntiAlias(true);
        this.f62919o.setStyle(Paint.Style.FILL);
        this.f62919o.setStrokeWidth(2.0f);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    final void a() {
        Map<String, Calendar> map = this.f62910a.f63077s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f62925w) {
            if (this.f62910a.f63077s0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f62910a.f63077s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f62910a.F() : calendar2.getScheme());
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
        c cVar = this.f62910a;
        return cVar != null && b.z(calendar, cVar, this.f62911b);
    }

    protected final boolean e(Calendar calendar) {
        CalendarView.i iVar = this.f62910a.f63079t0;
        return iVar != null && iVar.b(calendar);
    }

    protected abstract void f();

    final void g() {
        for (Calendar calendar : this.f62925w) {
            calendar.setScheme("");
            calendar.setSchemeColor(0);
            calendar.setSchemes(null);
        }
    }

    protected int getCalendarPaddingLeft() {
        c cVar = this.f62910a;
        if (cVar != null) {
            return cVar.f();
        }
        return 0;
    }

    protected int getCalendarPaddingRight() {
        c cVar = this.f62910a;
        if (cVar != null) {
            return cVar.g();
        }
        return 0;
    }

    protected int getWeekStartWith() {
        c cVar = this.f62910a;
        if (cVar != null) {
            return cVar.R();
        }
        return 1;
    }

    final void h() {
        Map<String, Calendar> map = this.f62910a.f63077s0;
        if (map == null || map.size() == 0) {
            g();
            invalidate();
        } else {
            a();
            invalidate();
        }
    }

    void i() {
        this.f62926x = this.f62910a.e();
        Paint.FontMetrics fontMetrics = this.f62912c.getFontMetrics();
        this.f62928z = ((this.f62926x / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
    }

    final void j() {
        c cVar = this.f62910a;
        if (cVar == null) {
            return;
        }
        this.f62922r.setColor(cVar.i());
        this.f62923s.setColor(this.f62910a.h());
        this.f62912c.setColor(this.f62910a.l());
        this.f62913d.setColor(this.f62910a.D());
        this.f62914e.setColor(this.f62910a.k());
        this.f62915f.setColor(this.f62910a.J());
        this.f62921q.setColor(this.f62910a.K());
        this.f62916g.setColor(this.f62910a.C());
        this.f62917i.setColor(this.f62910a.E());
        this.f62918k.setColor(this.f62910a.H());
        this.f62920p.setColor(this.f62910a.G());
        this.f62912c.setTextSize(this.f62910a.m());
        this.f62913d.setTextSize(this.f62910a.m());
        this.f62922r.setTextSize(this.f62910a.m());
        this.f62920p.setTextSize(this.f62910a.m());
        this.f62921q.setTextSize(this.f62910a.m());
        this.f62914e.setTextSize(this.f62910a.o());
        this.f62915f.setTextSize(this.f62910a.o());
        this.f62923s.setTextSize(this.f62910a.o());
        this.f62916g.setTextSize(this.f62910a.o());
        this.f62917i.setTextSize(this.f62910a.o());
        this.f62919o.setStyle(Paint.Style.FILL);
        this.f62919o.setColor(this.f62910a.L());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A = motionEvent.getX();
            this.B = motionEvent.getY();
            this.H = true;
        } else if (action == 1) {
            this.A = motionEvent.getX();
            this.B = motionEvent.getY();
        } else if (action == 2 && this.H) {
            this.H = Math.abs(motionEvent.getY() - this.B) <= 50.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f62911b = timeZone;
    }

    final void setup(c cVar) {
        this.f62910a = cVar;
        this.L = cVar.R();
        j();
        i();
        b();
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62911b = TimeZone.getDefault();
        this.f62912c = new Paint();
        this.f62913d = new Paint();
        this.f62914e = new Paint();
        this.f62915f = new Paint();
        this.f62916g = new Paint();
        this.f62917i = new Paint();
        this.f62918k = new Paint();
        this.f62919o = new Paint();
        this.f62920p = new Paint();
        this.f62921q = new Paint();
        this.f62922r = new Paint();
        this.f62923s = new Paint();
        this.H = true;
        this.I = -1;
        c(context);
    }

    protected void b() {
    }
}
