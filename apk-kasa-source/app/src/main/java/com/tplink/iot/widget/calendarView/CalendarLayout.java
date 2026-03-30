package com.tplink.iot.widget.calendarView;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class CalendarLayout extends LinearLayout {
    private VelocityTracker A;
    private int B;
    private int H;
    private com.tplink.iot.widget.calendarView.c I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimeZone f62930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    WeekBar f62933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    MonthViewPager f62934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CalendarView f62935g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    WeekViewPager f62936i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    YearViewPager f62937k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ViewGroup f62938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f62942s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f62943v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f62944w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f62945x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f62946y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f62947z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.j(0);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.v(0);
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f62941r;
            CalendarLayout.this.f62934f.setTranslationY(r0.f62942s * fFloatValue);
            CalendarLayout.this.f62946y = true;
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.f62946y = false;
            if (CalendarLayout.this.f62939p == 2) {
                CalendarLayout.this.requestLayout();
            }
            CalendarLayout.this.l(true);
            CalendarLayout.this.I.getClass();
            CalendarLayout.this.f62932d = false;
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f62941r;
            CalendarLayout.this.f62934f.setTranslationY(r0.f62942s * fFloatValue);
            CalendarLayout.this.f62946y = true;
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.f62946y = false;
            CalendarLayout.this.t();
            CalendarLayout.this.f62932d = true;
        }
    }

    class h implements Runnable {

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f62941r;
                CalendarLayout.this.f62934f.setTranslationY(r0.f62942s * fFloatValue);
                CalendarLayout.this.f62946y = true;
            }
        }

        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.f62946y = false;
                CalendarLayout.this.f62932d = true;
                CalendarLayout.this.t();
                if (CalendarLayout.this.I != null) {
                    CalendarLayout.this.I.getClass();
                }
            }
        }

        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup viewGroup = CalendarLayout.this.f62938o;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -CalendarLayout.this.f62941r);
            objectAnimatorOfFloat.setDuration(0L);
            objectAnimatorOfFloat.addUpdateListener(new a());
            objectAnimatorOfFloat.addListener(new b());
            objectAnimatorOfFloat.start();
        }
    }

    public interface i {
        boolean a();
    }

    public CalendarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62930b = TimeZone.getDefault();
        this.f62942s = 0;
        this.f62946y = false;
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.CalendarLayout);
        this.f62947z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f62931c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f62940q = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f62939p = typedArrayObtainStyledAttributes.getInt(3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.A = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        this.B = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private int getCalendarViewHeight() {
        int iO;
        int iE;
        if (this.f62934f.getVisibility() == 0) {
            iO = this.I.O();
            iE = this.f62934f.getHeight();
        } else {
            iO = this.I.O();
            iE = this.I.e();
        }
        return iO + iE;
    }

    private int k(MotionEvent motionEvent, int i11) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i11);
        if (iFindPointerIndex == -1) {
            this.f62929a = -1;
        }
        return iFindPointerIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(boolean z11) {
        if (z11) {
            q();
        }
        this.f62936i.setVisibility(8);
        this.f62934f.setVisibility(0);
    }

    private void m(Calendar calendar) {
        z((com.tplink.iot.widget.calendarView.b.n(calendar, this.I.R(), this.f62930b) + calendar.getDay()) - 1);
    }

    private void q() {
        com.tplink.iot.widget.calendarView.c cVar;
        if (this.f62934f.getVisibility() == 0 || (cVar = this.I) == null) {
            return;
        }
        cVar.getClass();
    }

    private void r() {
        com.tplink.iot.widget.calendarView.c cVar;
        if (this.f62936i.getVisibility() == 0 || (cVar = this.I) == null) {
            return;
        }
        cVar.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        r();
        WeekViewPager weekViewPager = this.f62936i;
        if (weekViewPager != null && weekViewPager.getAdapter() != null) {
            this.f62936i.getAdapter().notifyDataSetChanged();
            this.f62936i.setVisibility(0);
        }
        this.f62934f.setVisibility(4);
    }

    private void w() {
        this.f62934f.setTranslationY(this.f62942s * ((this.f62938o.getTranslationY() * 1.0f) / this.f62941r));
    }

    final void A(int i11) {
        this.f62942s = (i11 - 1) * this.H;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.f62946y) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f62939p == 2) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f62937k == null || (calendarView = this.f62935g) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f62938o) == null || viewGroup.getVisibility() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int i11 = this.f62940q;
        if (i11 == 2 || i11 == 1) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f62937k.getVisibility() == 0 || this.I.f63041a0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y11 = motionEvent.getY();
        if (action != 2 || y11 - this.f62944w <= 0.0f || this.f62938o.getTranslationY() != (-this.f62941r) || !p()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        requestDisallowInterceptTouchEvent(false);
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean i() {
        return j(240);
    }

    public boolean j(int i11) {
        if (this.f62946y || this.f62940q == 1 || this.f62938o == null) {
            return false;
        }
        if (this.f62934f.getVisibility() != 0) {
            this.f62936i.setVisibility(8);
            q();
            this.f62932d = false;
            this.f62934f.setVisibility(0);
        }
        ViewGroup viewGroup = this.f62938o;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(i11);
        objectAnimatorOfFloat.addUpdateListener(new d());
        objectAnimatorOfFloat.addListener(new e());
        objectAnimatorOfFloat.start();
        return true;
    }

    final void n() {
        if ((this.f62931c != 1 && this.f62940q != 1) || this.f62940q == 2) {
            this.I.getClass();
        } else if (this.f62938o != null) {
            post(new h());
        } else {
            this.f62936i.setVisibility(0);
            this.f62934f.setVisibility(8);
        }
    }

    public final boolean o() {
        return this.f62934f.getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f62934f = (MonthViewPager) findViewById(R.id.vp_month);
        this.f62936i = (WeekViewPager) findViewById(R.id.vp_week);
        if (getChildCount() > 0) {
            this.f62935g = (CalendarView) getChildAt(0);
        }
        this.f62938o = (ViewGroup) findViewById(this.f62947z);
        this.f62937k = (YearViewPager) findViewById(R.id.selectLayout);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.f62946y) {
            return true;
        }
        if (this.f62939p == 2) {
            return false;
        }
        if (this.f62937k == null || (calendarView = this.f62935g) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f62938o) == null || viewGroup.getVisibility() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i11 = this.f62940q;
        if (i11 == 2 || i11 == 1) {
            return false;
        }
        if (this.f62937k.getVisibility() == 0 || this.I.f63041a0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y11 = motionEvent.getY();
        float x11 = motionEvent.getX();
        if (action == 0) {
            this.f62929a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f62943v = y11;
            this.f62944w = y11;
            this.f62945x = x11;
        } else if (action == 2) {
            float f11 = y11 - this.f62944w;
            float f12 = x11 - this.f62945x;
            if (f11 < 0.0f && this.f62938o.getTranslationY() == (-this.f62941r)) {
                return false;
            }
            if (f11 > 0.0f && this.f62938o.getTranslationY() == (-this.f62941r) && y11 >= this.I.e() + this.I.O() && !p()) {
                return false;
            }
            if (f11 > 0.0f && this.f62938o.getTranslationY() == 0.0f && y11 >= com.tplink.iot.widget.calendarView.b.c(getContext(), 98.0f)) {
                return false;
            }
            if (Math.abs(f11) > Math.abs(f12) && ((f11 > 0.0f && this.f62938o.getTranslationY() <= 0.0f) || (f11 < 0.0f && this.f62938o.getTranslationY() >= (-this.f62941r)))) {
                this.f62944w = y11;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        int height;
        int i13;
        if (this.f62938o == null || this.f62935g == null) {
            super.onMeasure(i11, i12);
            return;
        }
        int year = this.I.f63089y0.getYear();
        int month = this.I.f63089y0.getMonth();
        int iC = com.tplink.iot.widget.calendarView.b.c(getContext(), 1.0f) + this.I.O();
        int iJ = com.tplink.iot.widget.calendarView.b.j(year, month, this.I.e(), this.I.R(), this.I.B(), this.f62930b) + iC;
        int size = View.MeasureSpec.getSize(i12);
        if (this.I.q0()) {
            super.onMeasure(i11, i12);
            this.f62938o.measure(i11, View.MeasureSpec.makeMeasureSpec((size - iC) - this.I.e(), 1073741824));
            ViewGroup viewGroup = this.f62938o;
            viewGroup.layout(viewGroup.getLeft(), this.f62938o.getTop(), this.f62938o.getRight(), this.f62938o.getBottom());
            return;
        }
        if (iJ >= size && this.f62934f.getHeight() > 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(iJ + iC + this.I.O(), 1073741824);
            size = iJ;
        } else if (iJ < size && this.f62934f.getHeight() > 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        if (this.f62940q == 2 || this.f62935g.getVisibility() == 8) {
            height = this.f62935g.getVisibility() == 8 ? 0 : this.f62935g.getHeight();
        } else {
            if (this.f62939p == 2 && !this.f62946y && o()) {
                i13 = size - iJ;
                super.onMeasure(i11, i12);
                this.f62938o.measure(i11, View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                ViewGroup viewGroup2 = this.f62938o;
                viewGroup2.layout(viewGroup2.getLeft(), this.f62938o.getTop(), this.f62938o.getRight(), this.f62938o.getBottom());
            }
            size -= iC;
            height = this.H;
        }
        i13 = size - height;
        super.onMeasure(i11, i12);
        this.f62938o.measure(i11, View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
        ViewGroup viewGroup22 = this.f62938o;
        viewGroup22.layout(viewGroup22.getLeft(), this.f62938o.getTop(), this.f62938o.getRight(), this.f62938o.getBottom());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        if (bundle.getBoolean("isExpand")) {
            post(new b());
        } else {
            post(new c());
        }
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putBoolean("isExpand", o());
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.calendarView.CalendarLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean p() {
        ViewGroup viewGroup = this.f62938o;
        if (viewGroup instanceof i) {
            return ((i) viewGroup).a();
        }
        if (viewGroup instanceof RecyclerView) {
            return ((RecyclerView) viewGroup).computeVerticalScrollOffset() == 0;
        }
        if (!(viewGroup instanceof AbsListView)) {
            return viewGroup.getScrollY() == 0;
        }
        AbsListView absListView = (AbsListView) viewGroup;
        if (absListView.getFirstVisiblePosition() == 0) {
            return absListView.getChildAt(0).getTop() == 0;
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    final void s() {
        ViewGroup viewGroup = this.f62938o;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(getHeight() - this.f62934f.getHeight());
        this.f62938o.setVisibility(0);
        this.f62938o.animate().translationY(0.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new a());
    }

    public void setModeBothMonthWeekView() {
        this.f62940q = 0;
        requestLayout();
    }

    public void setModeOnlyMonthView() {
        this.f62940q = 2;
        requestLayout();
    }

    public void setModeOnlyWeekView() {
        this.f62940q = 1;
        requestLayout();
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f62930b = timeZone;
    }

    final void setup(com.tplink.iot.widget.calendarView.c cVar) {
        this.I = cVar;
        this.H = cVar.e();
        m(cVar.f63087x0.isAvailable() ? cVar.f63087x0 : cVar.d());
        y();
    }

    public boolean u() {
        return v(240);
    }

    public boolean v(int i11) {
        ViewGroup viewGroup;
        if (this.f62939p == 2) {
            requestLayout();
        }
        if (this.f62946y || (viewGroup = this.f62938o) == null) {
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -this.f62941r);
        objectAnimatorOfFloat.setDuration(i11);
        objectAnimatorOfFloat.addUpdateListener(new f());
        objectAnimatorOfFloat.addListener(new g());
        objectAnimatorOfFloat.start();
        return true;
    }

    final void x() {
        this.H = this.I.e();
        if (this.f62938o == null) {
            return;
        }
        com.tplink.iot.widget.calendarView.c cVar = this.I;
        Calendar calendar = cVar.f63089y0;
        A(com.tplink.iot.widget.calendarView.b.s(calendar, cVar.R(), this.f62930b));
        if (this.I.B() == 0) {
            this.f62941r = this.H * 5;
        } else {
            this.f62941r = com.tplink.iot.widget.calendarView.b.k(calendar.getYear(), calendar.getMonth(), this.H, this.I.R(), this.f62930b) - this.H;
        }
        w();
        if (this.f62936i.getVisibility() == 0) {
            this.f62938o.setTranslationY(-this.f62941r);
        }
    }

    void y() {
        ViewGroup viewGroup;
        com.tplink.iot.widget.calendarView.c cVar = this.I;
        Calendar calendar = cVar.f63089y0;
        if (cVar.B() == 0) {
            this.f62941r = this.H * 5;
        } else {
            this.f62941r = com.tplink.iot.widget.calendarView.b.k(calendar.getYear(), calendar.getMonth(), this.H, this.I.R(), this.f62930b) - this.H;
        }
        if (this.f62936i.getVisibility() != 0 || (viewGroup = this.f62938o) == null) {
            return;
        }
        viewGroup.setTranslationY(-this.f62941r);
    }

    final void z(int i11) {
        this.f62942s = (((i11 + 7) / 7) - 1) * this.H;
    }
}
