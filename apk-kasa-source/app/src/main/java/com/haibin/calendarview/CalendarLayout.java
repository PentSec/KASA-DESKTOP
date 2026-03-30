package com.haibin.calendarview;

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

/* JADX INFO: loaded from: classes2.dex */
public class CalendarLayout extends LinearLayout {
    private int A;
    private int B;
    private com.haibin.calendarview.c H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    WeekBar f9252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MonthViewPager f9253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    CalendarView f9254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    WeekViewPager f9255g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    YearViewPager f9256i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ViewGroup f9257k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9258o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9259p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9260q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9261r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f9262s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f9263v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f9264w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f9265x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9266y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private VelocityTracker f9267z;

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
            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f9260q;
            CalendarLayout.this.f9253e.setTranslationY(r0.f9261r * fFloatValue);
            CalendarLayout.this.f9265x = true;
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.f9265x = false;
            if (CalendarLayout.this.f9258o == 2) {
                CalendarLayout.this.requestLayout();
            }
            CalendarLayout.this.l(true);
            CalendarLayout.this.H.getClass();
            CalendarLayout.this.f9251c = false;
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f9260q;
            CalendarLayout.this.f9253e.setTranslationY(r0.f9261r * fFloatValue);
            CalendarLayout.this.f9265x = true;
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.f9265x = false;
            CalendarLayout.this.t();
            CalendarLayout.this.f9251c = true;
        }
    }

    class h implements Runnable {

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f9260q;
                CalendarLayout.this.f9253e.setTranslationY(r0.f9261r * fFloatValue);
                CalendarLayout.this.f9265x = true;
            }
        }

        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.f9265x = false;
                CalendarLayout.this.f9251c = true;
                CalendarLayout.this.t();
                if (CalendarLayout.this.H != null) {
                    CalendarLayout.this.H.getClass();
                }
            }
        }

        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup viewGroup = CalendarLayout.this.f9257k;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -CalendarLayout.this.f9260q);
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
        this.f9261r = 0;
        this.f9265x = false;
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.haibin.calendarview.i.CalendarLayout);
        this.f9266y = typedArrayObtainStyledAttributes.getResourceId(com.haibin.calendarview.i.CalendarLayout_calendar_content_view_id, 0);
        this.f9250b = typedArrayObtainStyledAttributes.getInt(com.haibin.calendarview.i.CalendarLayout_default_status, 0);
        this.f9259p = typedArrayObtainStyledAttributes.getInt(com.haibin.calendarview.i.CalendarLayout_calendar_show_mode, 0);
        this.f9258o = typedArrayObtainStyledAttributes.getInt(com.haibin.calendarview.i.CalendarLayout_gesture_mode, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f9267z = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        this.A = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private int getCalendarViewHeight() {
        int iP;
        int iE;
        if (this.f9253e.getVisibility() == 0) {
            iP = this.H.P();
            iE = this.f9253e.getHeight();
        } else {
            iP = this.H.P();
            iE = this.H.e();
        }
        return iP + iE;
    }

    private int k(MotionEvent motionEvent, int i11) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i11);
        if (iFindPointerIndex == -1) {
            this.f9249a = -1;
        }
        return iFindPointerIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(boolean z11) {
        if (z11) {
            q();
        }
        this.f9255g.setVisibility(8);
        this.f9253e.setVisibility(0);
    }

    private void m(Calendar calendar) {
        z((com.haibin.calendarview.b.n(calendar, this.H.S()) + calendar.getDay()) - 1);
    }

    private void q() {
        com.haibin.calendarview.c cVar;
        if (this.f9253e.getVisibility() == 0 || (cVar = this.H) == null) {
            return;
        }
        cVar.getClass();
    }

    private void r() {
        com.haibin.calendarview.c cVar;
        if (this.f9255g.getVisibility() == 0 || (cVar = this.H) == null) {
            return;
        }
        cVar.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        r();
        WeekViewPager weekViewPager = this.f9255g;
        if (weekViewPager != null && weekViewPager.getAdapter() != null) {
            this.f9255g.getAdapter().notifyDataSetChanged();
            this.f9255g.setVisibility(0);
        }
        this.f9253e.setVisibility(4);
    }

    private void w() {
        this.f9253e.setTranslationY(this.f9261r * ((this.f9257k.getTranslationY() * 1.0f) / this.f9260q));
    }

    final void A(int i11) {
        this.f9261r = (i11 - 1) * this.B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.f9265x) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f9258o == 2) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f9256i == null || (calendarView = this.f9254f) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f9257k) == null || viewGroup.getVisibility() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int i11 = this.f9259p;
        if (i11 == 2 || i11 == 1) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.f9256i.getVisibility() == 0 || this.H.f9350a0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y11 = motionEvent.getY();
        if (action != 2 || y11 - this.f9263v <= 0.0f || this.f9257k.getTranslationY() != (-this.f9260q) || !p()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        requestDisallowInterceptTouchEvent(false);
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean i() {
        return j(240);
    }

    public boolean j(int i11) {
        if (this.f9265x || this.f9259p == 1 || this.f9257k == null) {
            return false;
        }
        if (this.f9253e.getVisibility() != 0) {
            this.f9255g.setVisibility(8);
            q();
            this.f9251c = false;
            this.f9253e.setVisibility(0);
        }
        ViewGroup viewGroup = this.f9257k;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(i11);
        objectAnimatorOfFloat.addUpdateListener(new d());
        objectAnimatorOfFloat.addListener(new e());
        objectAnimatorOfFloat.start();
        return true;
    }

    final void n() {
        if ((this.f9250b != 1 && this.f9259p != 1) || this.f9259p == 2) {
            this.H.getClass();
        } else if (this.f9257k != null) {
            post(new h());
        } else {
            this.f9255g.setVisibility(0);
            this.f9253e.setVisibility(8);
        }
    }

    public final boolean o() {
        return this.f9253e.getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f9253e = (MonthViewPager) findViewById(com.haibin.calendarview.g.vp_month);
        this.f9255g = (WeekViewPager) findViewById(com.haibin.calendarview.g.vp_week);
        if (getChildCount() > 0) {
            this.f9254f = (CalendarView) getChildAt(0);
        }
        this.f9257k = (ViewGroup) findViewById(this.f9266y);
        this.f9256i = (YearViewPager) findViewById(com.haibin.calendarview.g.selectLayout);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.f9265x) {
            return true;
        }
        if (this.f9258o == 2) {
            return false;
        }
        if (this.f9256i == null || (calendarView = this.f9254f) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f9257k) == null || viewGroup.getVisibility() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i11 = this.f9259p;
        if (i11 == 2 || i11 == 1) {
            return false;
        }
        if (this.f9256i.getVisibility() == 0 || this.H.f9350a0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y11 = motionEvent.getY();
        float x11 = motionEvent.getX();
        if (action == 0) {
            this.f9249a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f9262s = y11;
            this.f9263v = y11;
            this.f9264w = x11;
        } else if (action == 2) {
            float f11 = y11 - this.f9263v;
            float f12 = x11 - this.f9264w;
            if (f11 < 0.0f && this.f9257k.getTranslationY() == (-this.f9260q)) {
                return false;
            }
            if (f11 > 0.0f && this.f9257k.getTranslationY() == (-this.f9260q) && y11 >= this.H.e() + this.H.P() && !p()) {
                return false;
            }
            if (f11 > 0.0f && this.f9257k.getTranslationY() == 0.0f && y11 >= com.haibin.calendarview.b.c(getContext(), 98.0f)) {
                return false;
            }
            if (Math.abs(f11) > Math.abs(f12) && ((f11 > 0.0f && this.f9257k.getTranslationY() <= 0.0f) || (f11 < 0.0f && this.f9257k.getTranslationY() >= (-this.f9260q)))) {
                this.f9263v = y11;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f9257k == null || this.f9254f == null) {
            super.onMeasure(i11, i12);
            return;
        }
        int year = this.H.f9392v0.getYear();
        int month = this.H.f9392v0.getMonth();
        int iC = com.haibin.calendarview.b.c(getContext(), 1.0f) + this.H.P();
        int iK = com.haibin.calendarview.b.k(year, month, this.H.e(), this.H.S(), this.H.B()) + iC;
        int size = View.MeasureSpec.getSize(i12);
        if (this.H.r0()) {
            super.onMeasure(i11, i12);
            this.f9257k.measure(i11, View.MeasureSpec.makeMeasureSpec((size - iC) - this.H.e(), 1073741824));
            ViewGroup viewGroup = this.f9257k;
            viewGroup.layout(viewGroup.getLeft(), this.f9257k.getTop(), this.f9257k.getRight(), this.f9257k.getBottom());
            return;
        }
        if (iK >= size && this.f9253e.getHeight() > 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(iK + iC + this.H.P(), 1073741824);
            size = iK;
        } else if (iK < size && this.f9253e.getHeight() > 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        if (this.f9259p == 2 || this.f9254f.getVisibility() == 8) {
            iK = this.f9254f.getVisibility() == 8 ? 0 : this.f9254f.getHeight();
        } else if (this.f9258o != 2 || this.f9265x || !o()) {
            size -= iC;
            iK = this.B;
        }
        super.onMeasure(i11, i12);
        this.f9257k.measure(i11, View.MeasureSpec.makeMeasureSpec(size - iK, 1073741824));
        ViewGroup viewGroup2 = this.f9257k;
        viewGroup2.layout(viewGroup2.getLeft(), this.f9257k.getTop(), this.f9257k.getRight(), this.f9257k.getBottom());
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
        throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.CalendarLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean p() {
        ViewGroup viewGroup = this.f9257k;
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
        ViewGroup viewGroup = this.f9257k;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(getHeight() - this.f9253e.getHeight());
        this.f9257k.setVisibility(0);
        this.f9257k.animate().translationY(0.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new a());
    }

    public void setModeBothMonthWeekView() {
        this.f9259p = 0;
        requestLayout();
    }

    public void setModeOnlyMonthView() {
        this.f9259p = 2;
        requestLayout();
    }

    public void setModeOnlyWeekView() {
        this.f9259p = 1;
        requestLayout();
    }

    final void setup(com.haibin.calendarview.c cVar) {
        this.H = cVar;
        this.B = cVar.e();
        m(cVar.f9390u0.isAvailable() ? cVar.f9390u0 : cVar.d());
        y();
    }

    public boolean u() {
        return v(240);
    }

    public boolean v(int i11) {
        ViewGroup viewGroup;
        if (this.f9258o == 2) {
            requestLayout();
        }
        if (this.f9265x || (viewGroup = this.f9257k) == null) {
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -this.f9260q);
        objectAnimatorOfFloat.setDuration(i11);
        objectAnimatorOfFloat.addUpdateListener(new f());
        objectAnimatorOfFloat.addListener(new g());
        objectAnimatorOfFloat.start();
        return true;
    }

    final void x() {
        this.B = this.H.e();
        if (this.f9257k == null) {
            return;
        }
        com.haibin.calendarview.c cVar = this.H;
        Calendar calendar = cVar.f9392v0;
        A(com.haibin.calendarview.b.v(calendar, cVar.S()));
        if (this.H.B() == 0) {
            this.f9260q = this.B * 5;
        } else {
            this.f9260q = com.haibin.calendarview.b.j(calendar.getYear(), calendar.getMonth(), this.B, this.H.S()) - this.B;
        }
        w();
        if (this.f9255g.getVisibility() == 0) {
            this.f9257k.setTranslationY(-this.f9260q);
        }
    }

    void y() {
        ViewGroup viewGroup;
        com.haibin.calendarview.c cVar = this.H;
        Calendar calendar = cVar.f9392v0;
        if (cVar.B() == 0) {
            this.f9260q = this.B * 5;
        } else {
            this.f9260q = com.haibin.calendarview.b.j(calendar.getYear(), calendar.getMonth(), this.B, this.H.S()) - this.B;
        }
        if (this.f9255g.getVisibility() != 0 || (viewGroup = this.f9257k) == null) {
            return;
        }
        viewGroup.setTranslationY(-this.f9260q);
    }

    final void z(int i11) {
        this.f9261r = (((i11 + 7) / 7) - 1) * this.B;
    }
}
