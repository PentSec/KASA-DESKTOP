package com.tplink.libbaseui.base.widget.calendar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.tplink.libbaseui.base.core.AppContext;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import r00.b;
import rz.d;
import rz.k;

/* JADX INFO: loaded from: classes6.dex */
public class MonthDateView extends View {
    private DisplayMetrics A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private boolean M1;
    private boolean P;
    private boolean Q;
    private boolean V1;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64839b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f64840b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f64841b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f64842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f64843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64846g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64847i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f64848i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64849k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64850o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f64851p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f64852p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Calendar f64853p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f64855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f64856s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f64857v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f64858v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f64859w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f64860x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private b f64861x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<Integer> f64862y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private GestureDetector f64863y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<Integer> f64864z;

    public MonthDateView(Context context) {
        super(context);
        this.f64838a = "MonthDateView";
        this.f64839b = 7;
        this.f64842c = 6;
        this.f64856s = 0;
        this.M1 = false;
        this.V1 = true;
        this.f64841b2 = n00.a.d(AppContext.f64084c);
        f(context, null);
    }

    static /* synthetic */ r00.a a(MonthDateView monthDateView) {
        monthDateView.getClass();
        return null;
    }

    private int b(int i11, int i12) {
        int iD = d(this.f64857v, this.f64859w);
        int iC = c(this.f64857v, this.f64859w, 1);
        if (iC == 7) {
            iC = 0;
        }
        int i13 = i11 * 7;
        int i14 = ((i13 + i12) - iC) + 1;
        if (n00.a.d(getContext())) {
            i14 = (i13 + (7 - i12)) - iC;
        }
        if (i14 <= 0 || i14 >= iD + 1) {
            return -1;
        }
        return i14;
    }

    public static int c(int i11, int i12, int i13) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i11);
        calendar.set(2, i12 - 1);
        calendar.set(5, i13);
        int i14 = calendar.get(7);
        if (i14 == 1) {
            return 7;
        }
        return i14 - 1;
    }

    public static int d(int i11, int i12) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i11);
        calendar.set(2, i12 - 1);
        calendar.set(5, 1);
        calendar.roll(5, -1);
        return calendar.getActualMaximum(5);
    }

    private boolean e(int i11) {
        if (!this.f64858v1) {
            return true;
        }
        List<Integer> list = this.f64862y;
        return list != null && list.contains(Integer.valueOf(i11));
    }

    private void f(Context context, AttributeSet attributeSet) {
        this.f64843d = new Paint();
        this.A = getResources().getDisplayMetrics();
        g(context, attributeSet);
        l();
        h();
        j();
        i();
    }

    private void g(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            this.f64844e = ContextCompat.getColor(context, d.playback_calender_day);
            this.f64846g = ContextCompat.getColor(context, d.playback_calender_invalid_day);
            this.f64858v1 = false;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.MonthDateView);
            this.f64844e = typedArrayObtainStyledAttributes.getColor(k.MonthDateView_dayColor, ContextCompat.getColor(context, d.playback_calender_day));
            this.f64846g = typedArrayObtainStyledAttributes.getColor(k.MonthDateView_invalidDayColor, ContextCompat.getColor(context, d.playback_calender_invalid_day));
            this.f64858v1 = typedArrayObtainStyledAttributes.getBoolean(k.MonthDateView_onlyMarkClick, false);
            this.M1 = typedArrayObtainStyledAttributes.getBoolean(k.MonthDateView_interceptTouch, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void h() {
        Calendar calendar = this.f64853p1;
        if (calendar != null) {
            this.f64852p0 = calendar.get(1);
            this.f64840b1 = this.f64853p1.get(2);
            this.f64848i1 = this.f64853p1.get(5);
        } else {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            this.f64852p0 = calendar2.get(1);
            this.f64840b1 = calendar2.get(2);
            this.f64848i1 = calendar2.get(5);
        }
    }

    private void i() {
        this.f64863y1 = new GestureDetector(getContext(), new a());
    }

    private void j() {
        this.f64847i = getResources().getColor(d.pure_white);
        Resources resources = getResources();
        int i11 = d.playback_calender_mark_day;
        this.f64849k = resources.getColor(i11);
        this.f64850o = getResources().getColor(i11);
        this.f64845f = getResources().getColor(i11);
        this.B = 16;
        this.H = 1;
        this.I = 1;
        this.L = -1;
        this.M = -1;
        this.f64860x = 0;
        this.f64862y = new ArrayList();
        this.P = false;
        this.Q = false;
        this.W = 0;
        this.f64851p = 10;
        this.f64854q = 40;
        this.f64855r = 40;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void k(int r25, int r26, int r27, java.util.List<java.lang.Integer> r28, android.graphics.Paint r29, android.graphics.Canvas r30, boolean r31, int r32) {
        /*
            Method dump skipped, instruction units count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.calendar.MonthDateView.k(int, int, int, java.util.List, android.graphics.Paint, android.graphics.Canvas, boolean, int):void");
    }

    private void l() {
        Calendar calendar = Calendar.getInstance();
        this.f64857v = calendar.get(1);
        this.f64859w = calendar.get(2) + 1;
    }

    private boolean n(int i11, int i12, int i13) {
        if (this.V1) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(i11, i12 - 1, i13);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(this.f64852p0, this.f64840b1, this.f64848i1);
        return calendar.getTimeInMillis() <= calendar2.getTimeInMillis();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.M1) {
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof ViewPager) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getMonth() {
        return this.f64859w;
    }

    public int getYear() {
        return this.f64857v;
    }

    public void m(Calendar calendar) {
        this.f64852p0 = calendar.get(1);
        this.f64840b1 = calendar.get(2);
        this.f64848i1 = calendar.get(5);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int height = getHeight();
        this.H = ((getWidth() - this.f64854q) - this.f64855r) / 7;
        this.I = height / 6;
        this.f64843d.setStyle(Paint.Style.FILL);
        this.f64843d.setAntiAlias(true);
        this.f64843d.setTextSize(this.A.scaledDensity * this.B);
        this.f64843d.setColor(this.f64844e);
        if (this.W == 0) {
            k(this.f64857v, this.f64859w, this.f64860x, this.f64862y, this.f64843d, canvas, this.P, this.f64856s);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        double d11;
        double d12;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i12);
        View.MeasureSpec.getSize(i12);
        if (mode == Integer.MIN_VALUE) {
            d11 = (size / 7) * 6;
            d12 = 0.8d;
        } else {
            d11 = (size / 7) * 6;
            d12 = 0.75d;
        }
        setMeasuredDimension(size, (int) (d11 * d12));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f64863y1.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            int x11 = (int) motionEvent.getX();
            int y11 = ((int) motionEvent.getY()) / this.I;
            this.L = y11;
            int i11 = x11 / this.H;
            this.M = i11;
            if (i11 == 7) {
                this.M = 6;
            }
            this.W = 0;
            int iB = b(y11, this.M);
            if (iB != -1 && e(iB) && n(this.f64857v, this.f64859w, iB)) {
                this.f64860x = iB;
                invalidate();
                b bVar = this.f64861x1;
                if (bVar != null) {
                    bVar.Xd(this.f64857v, this.f64859w - 1, this.f64860x);
                }
            }
        }
        return true;
    }

    public void setDayColor(int i11) {
        this.f64844e = i11;
    }

    public void setEnableDays(List<Integer> list) {
        this.f64864z = list;
        invalidate();
    }

    public void setIgnoreLastDay(boolean z11) {
        this.V1 = z11;
    }

    public void setInterceptTouch(boolean z11) {
        this.M1 = z11;
    }

    public void setLastDay(Calendar calendar) {
        this.f64853p1 = calendar;
        h();
    }

    public void setMarkedDays(List<Integer> list) {
        this.f64862y = list;
        if (list != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                qb0.a.f("MonthDateView MONTH_DAY", String.valueOf(it.next()));
            }
        }
        invalidate();
    }

    public void setMonthDateClickListener(b bVar) {
        this.f64861x1 = bVar;
    }

    public void setNotSelected() {
        this.f64860x = 0;
        invalidate();
    }

    public void setOnlyMarkClick(boolean z11) {
        this.f64858v1 = z11;
    }

    public void setOutOfDateTextColor(int i11) {
        this.f64846g = i11;
    }

    public void setSelectedDayInfo(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        this.f64857v = aVar.f64880a;
        this.f64859w = aVar.f64881b;
        this.f64860x = aVar.f64882c;
        invalidate();
    }

    public void setSelectedMonth(int i11, int i12) {
        this.f64857v = i11;
        this.f64859w = i12;
        this.f64860x = 0;
        invalidate();
    }

    public void setSelectedDayInfo(int i11, int i12, int i13) {
        this.f64857v = i11;
        this.f64859w = i12;
        this.f64860x = i13;
        invalidate();
    }

    public MonthDateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64838a = "MonthDateView";
        this.f64839b = 7;
        this.f64842c = 6;
        this.f64856s = 0;
        this.M1 = false;
        this.V1 = true;
        this.f64841b2 = n00.a.d(AppContext.f64084c);
        f(context, attributeSet);
    }

    class a implements GestureDetector.OnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (motionEvent.getX() - motionEvent2.getX() > 50.0f) {
                qb0.a.k("MonthDateView", "left...");
                MonthDateView.a(MonthDateView.this);
                return true;
            }
            if (motionEvent2.getX() - motionEvent.getX() > 50.0f) {
                qb0.a.k("MonthDateView", "right...");
                MonthDateView.a(MonthDateView.this);
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }
    }

    public void setMonthDataFlingListener(r00.a aVar) {
    }

    public MonthDateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64838a = "MonthDateView";
        this.f64839b = 7;
        this.f64842c = 6;
        this.f64856s = 0;
        this.M1 = false;
        this.V1 = true;
        this.f64841b2 = n00.a.d(AppContext.f64084c);
        f(context, attributeSet);
    }
}
