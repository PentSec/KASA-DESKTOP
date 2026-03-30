package com.tplink.hellotp.ui.slidingmenu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.tplink.hellotp.ui.slidingmenu.SlidingMenu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CustomViewAbove extends ViewGroup {
    private static final Interpolator M = new a();
    private c A;
    private List<View> B;
    protected int H;
    private boolean I;
    private float L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f22770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Scroller f22772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22776g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22777i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22778k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f22779o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22780p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f22781q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected VelocityTracker f22782r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22783s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f22784v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22785w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CustomViewBehind f22786x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22787y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private c f22788z;

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    class b extends d {
        b() {
        }

        @Override // com.tplink.hellotp.ui.slidingmenu.CustomViewAbove.c
        public void onPageSelected(int i11) {
            if (CustomViewAbove.this.f22786x != null) {
                if (i11 != 0) {
                    if (i11 == 1) {
                        CustomViewAbove.this.f22786x.setChildrenEnabled(false);
                        return;
                    } else if (i11 != 2) {
                        return;
                    }
                }
                CustomViewAbove.this.f22786x.setChildrenEnabled(true);
            }
        }
    }

    public interface c {
        void onPageScrolled(int i11, float f11, int i12);

        void onPageSelected(int i11);
    }

    public CustomViewAbove(Context context) {
        this(context, null);
    }

    private void c() {
        if (this.f22774e) {
            setScrollingCacheEnabled(false);
            this.f22772c.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f22772c.getCurrX();
            int currY = this.f22772c.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            m();
        }
        this.f22774e = false;
    }

    private void d(MotionEvent motionEvent) {
        int i11 = this.f22781q;
        int iJ = j(motionEvent, i11);
        if (i11 == -1 || iJ == -1) {
            return;
        }
        float x11 = MotionEventCompat.getX(motionEvent, iJ);
        float f11 = x11 - this.f22779o;
        float fAbs = Math.abs(f11);
        float y11 = MotionEventCompat.getY(motionEvent, iJ);
        float fAbs2 = Math.abs(y11 - this.f22780p);
        if (fAbs <= (m() ? this.f22777i / 2 : this.f22777i) || fAbs <= fAbs2 || !x(f11)) {
            if (fAbs > this.f22777i) {
                this.f22776g = true;
            }
        } else {
            w();
            this.f22779o = x11;
            this.f22780p = y11;
            setScrollingCacheEnabled(true);
        }
    }

    private int e(float f11, int i11, int i12) {
        int i13 = this.f22771b;
        return (Math.abs(i12) <= this.f22785w || Math.abs(i11) <= this.f22783s) ? Math.round(this.f22771b + f11) : (i11 <= 0 || i12 <= 0) ? (i11 >= 0 || i12 >= 0) ? i13 : i13 + 1 : i13 - 1;
    }

    private void g() {
        this.I = false;
        this.f22775f = false;
        this.f22776g = false;
        this.f22781q = -1;
        VelocityTracker velocityTracker = this.f22782r;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f22782r = null;
        }
    }

    private int getLeftBound() {
        return this.f22786x.d(this.f22770a);
    }

    private int getRightBound() {
        return this.f22786x.e(this.f22770a);
    }

    private int j(MotionEvent motionEvent, int i11) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i11);
        if (iFindPointerIndex == -1) {
            this.f22781q = -1;
        }
        return iFindPointerIndex;
    }

    private boolean l(MotionEvent motionEvent) {
        Rect rect = new Rect();
        Iterator<View> it = this.B.iterator();
        while (it.hasNext()) {
            it.next().getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return false;
    }

    private void o(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.f22781q) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f22779o = MotionEventCompat.getX(motionEvent, i11);
            this.f22781q = MotionEventCompat.getPointerId(motionEvent, i11);
            VelocityTracker velocityTracker = this.f22782r;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void r(int i11) {
        int width = getWidth();
        int i12 = i11 / width;
        int i13 = i11 % width;
        n(i12, i13 / width, i13);
    }

    private void setScrollingCacheEnabled(boolean z11) {
        if (this.f22773d != z11) {
            this.f22773d = z11;
        }
    }

    private void w() {
        this.f22775f = true;
        this.I = false;
    }

    private boolean x(float f11) {
        return m() ? this.f22786x.j(f11) : this.f22786x.i(f11);
    }

    private boolean y(MotionEvent motionEvent) {
        int x11 = (int) (motionEvent.getX() + this.L);
        if (m()) {
            return this.f22786x.k(this.f22770a, this.f22771b, x11);
        }
        int i11 = this.H;
        if (i11 == 0) {
            return this.f22786x.h(this.f22770a, x11);
        }
        if (i11 != 1) {
            return false;
        }
        return !l(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            if (r0 != r4) goto L7
            r0 = 0
        L7:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto L36
            if (r1 == r0) goto L36
            if (r5 != r3) goto L1e
            boolean r0 = r1.requestFocus()
            goto L4d
        L1e:
            if (r5 != r2) goto L42
            if (r0 == 0) goto L31
            int r2 = r1.getLeft()
            int r0 = r0.getLeft()
            if (r2 > r0) goto L31
            boolean r0 = r4.q()
            goto L4d
        L31:
            boolean r0 = r1.requestFocus()
            goto L4d
        L36:
            if (r5 == r3) goto L49
            r0 = 1
            if (r5 != r0) goto L3c
            goto L49
        L3c:
            if (r5 == r2) goto L44
            r0 = 2
            if (r5 != r0) goto L42
            goto L44
        L42:
            r0 = 0
            goto L4d
        L44:
            boolean r0 = r4.q()
            goto L4d
        L49:
            boolean r0 = r4.p()
        L4d:
            if (r0 == 0) goto L56
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.slidingmenu.CustomViewAbove.b(int):boolean");
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f22772c.isFinished() || !this.f22772c.computeScrollOffset()) {
            c();
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f22772c.getCurrX();
        int currY = this.f22772c.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            r(currX);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f22786x.c(this.f22770a, canvas);
        this.f22786x.a(this.f22770a, canvas, getPercentOpen());
        this.f22786x.b(this.f22770a, canvas, getPercentOpen());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || h(keyEvent);
    }

    float f(float f11) {
        return (float) Math.sin((float) (((double) (f11 - 0.5f)) * 0.4712389167638204d));
    }

    public int getBehindWidth() {
        CustomViewBehind customViewBehind = this.f22786x;
        if (customViewBehind == null) {
            return 0;
        }
        return customViewBehind.getBehindWidth();
    }

    public View getContent() {
        return this.f22770a;
    }

    public int getContentLeft() {
        return this.f22770a.getLeft() + this.f22770a.getPaddingLeft();
    }

    public int getCurrentItem() {
        return this.f22771b;
    }

    protected float getPercentOpen() {
        return Math.abs(this.L - this.f22770a.getLeft()) / getBehindWidth();
    }

    public int getTouchMode() {
        return this.H;
    }

    public boolean h(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return b(17);
            }
            if (keyCode == 22) {
                return b(66);
            }
        }
        return false;
    }

    public int i(int i11) {
        if (i11 != 0) {
            if (i11 == 1) {
                return this.f22770a.getLeft();
            }
            if (i11 != 2) {
                return 0;
            }
        }
        return this.f22786x.f(this.f22770a, i11);
    }

    void k() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f22772c = new Scroller(context, M);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f22777i = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.f22783s = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f22784v = viewConfiguration.getScaledMaximumFlingVelocity();
        u(new b());
        this.f22785w = (int) (context.getResources().getDisplayMetrics().density * 25.0f);
    }

    public boolean m() {
        int i11 = this.f22771b;
        return i11 == 0 || i11 == 2;
    }

    protected void n(int i11, float f11, int i12) {
        c cVar = this.f22788z;
        if (cVar != null) {
            cVar.onPageScrolled(i11, f11, i12);
        }
        c cVar2 = this.A;
        if (cVar2 != null) {
            cVar2.onPageScrolled(i11, f11, i12);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f22787y) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1 || (action != 0 && this.f22776g)) {
            g();
            return false;
        }
        if (action == 0) {
            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
            int pointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            this.f22781q = pointerId;
            if (pointerId != -1) {
                float x11 = MotionEventCompat.getX(motionEvent, actionIndex);
                this.f22778k = x11;
                this.f22779o = x11;
                this.f22780p = MotionEventCompat.getY(motionEvent, actionIndex);
                if (y(motionEvent)) {
                    this.f22775f = false;
                    this.f22776g = false;
                    if (m() && this.f22786x.l(this.f22770a, this.f22771b, motionEvent.getX() + this.L)) {
                        this.I = true;
                    }
                } else {
                    this.f22776g = true;
                }
            }
        } else if (action == 2) {
            d(motionEvent);
        } else if (action == 6) {
            o(motionEvent);
        }
        if (!this.f22775f) {
            if (this.f22782r == null) {
                this.f22782r = VelocityTracker.obtain();
            }
            this.f22782r.addMovement(motionEvent);
        }
        return this.f22775f || this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        this.f22770a.layout(0, 0, i13 - i11, i14 - i12);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int defaultSize = View.getDefaultSize(0, i11);
        int defaultSize2 = View.getDefaultSize(0, i12);
        setMeasuredDimension(defaultSize, defaultSize2);
        this.f22770a.measure(ViewGroup.getChildMeasureSpec(i11, 0, defaultSize), ViewGroup.getChildMeasureSpec(i12, 0, defaultSize2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 != i13) {
            c();
            scrollTo(i(this.f22771b), getScrollY());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f22787y) {
            return false;
        }
        if (!this.f22775f && !y(motionEvent)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (this.f22782r == null) {
            this.f22782r = VelocityTracker.obtain();
        }
        this.f22782r.addMovement(motionEvent);
        int i11 = action & 255;
        if (i11 == 0) {
            c();
            this.f22781q = MotionEventCompat.getPointerId(motionEvent, MotionEventCompat.getActionIndex(motionEvent));
            float x11 = motionEvent.getX();
            this.f22778k = x11;
            this.f22779o = x11;
        } else if (i11 != 1) {
            if (i11 == 2) {
                if (!this.f22775f) {
                    d(motionEvent);
                    if (this.f22776g) {
                        return false;
                    }
                }
                if (this.f22775f) {
                    int iJ = j(motionEvent, this.f22781q);
                    if (this.f22781q != -1) {
                        float x12 = MotionEventCompat.getX(motionEvent, iJ);
                        float f11 = this.f22779o - x12;
                        this.f22779o = x12;
                        float scrollX = getScrollX() + f11;
                        float leftBound = getLeftBound();
                        float rightBound = getRightBound();
                        if (scrollX < leftBound) {
                            scrollX = leftBound;
                        } else if (scrollX > rightBound) {
                            scrollX = rightBound;
                        }
                        int i12 = (int) scrollX;
                        this.f22779o += scrollX - i12;
                        scrollTo(i12, getScrollY());
                        r(i12);
                    }
                }
            } else if (i11 != 3) {
                if (i11 == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                    this.f22779o = MotionEventCompat.getX(motionEvent, actionIndex);
                    this.f22781q = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                } else if (i11 == 6) {
                    o(motionEvent);
                    int iJ2 = j(motionEvent, this.f22781q);
                    if (this.f22781q != -1) {
                        this.f22779o = MotionEventCompat.getX(motionEvent, iJ2);
                    }
                }
            } else if (this.f22775f) {
                s(this.f22771b, true, true);
                this.f22781q = -1;
                g();
            }
        } else if (this.f22775f) {
            VelocityTracker velocityTracker = this.f22782r;
            velocityTracker.computeCurrentVelocity(1000, this.f22784v);
            int xVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.f22781q);
            float scrollX2 = (getScrollX() - i(this.f22771b)) / getBehindWidth();
            int iJ3 = j(motionEvent, this.f22781q);
            if (this.f22781q != -1) {
                t(e(scrollX2, xVelocity, (int) (MotionEventCompat.getX(motionEvent, iJ3) - this.f22778k)), true, true, xVelocity);
            } else {
                t(this.f22771b, true, true, xVelocity);
            }
            this.f22781q = -1;
            g();
        } else if (this.I && this.f22786x.l(this.f22770a, this.f22771b, motionEvent.getX() + this.L)) {
            setCurrentItem(1);
            g();
        }
        return true;
    }

    boolean p() {
        int i11 = this.f22771b;
        if (i11 <= 0) {
            return false;
        }
        setCurrentItem(i11 - 1, true);
        return true;
    }

    boolean q() {
        int i11 = this.f22771b;
        if (i11 >= 1) {
            return false;
        }
        setCurrentItem(i11 + 1, true);
        return true;
    }

    void s(int i11, boolean z11, boolean z12) {
        t(i11, z11, z12, 0);
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        super.scrollTo(i11, i12);
        this.L = i11;
        this.f22786x.m(this.f22770a, i11, i12);
        ((SlidingMenu) getParent()).e(getPercentOpen());
    }

    public void setAboveOffset(int i11) {
        View view = this.f22770a;
        view.setPadding(i11, view.getPaddingTop(), this.f22770a.getPaddingRight(), this.f22770a.getPaddingBottom());
    }

    public void setContent(View view) {
        View view2 = this.f22770a;
        if (view2 != null) {
            removeView(view2);
        }
        this.f22770a = view;
        addView(view);
    }

    public void setCurrentItem(int i11) {
        s(i11, true, false);
    }

    public void setCustomViewBehind(CustomViewBehind customViewBehind) {
        this.f22786x = customViewBehind;
    }

    public void setOnPageChangeListener(c cVar) {
        this.f22788z = cVar;
    }

    public void setSlidingEnabled(boolean z11) {
        this.f22787y = z11;
    }

    public void setTouchMode(int i11) {
        this.H = i11;
    }

    void t(int i11, boolean z11, boolean z12, int i12) {
        c cVar;
        c cVar2;
        if (!z12 && this.f22771b == i11) {
            setScrollingCacheEnabled(false);
            return;
        }
        int iG = this.f22786x.g(i11);
        boolean z13 = this.f22771b != iG;
        this.f22771b = iG;
        int i13 = i(iG);
        if (z13 && (cVar2 = this.f22788z) != null) {
            cVar2.onPageSelected(iG);
        }
        if (z13 && (cVar = this.A) != null) {
            cVar.onPageSelected(iG);
        }
        if (z11) {
            v(i13, 0, i12);
        } else {
            c();
            scrollTo(i13, 0);
        }
    }

    c u(c cVar) {
        c cVar2 = this.A;
        this.A = cVar;
        return cVar2;
    }

    void v(int i11, int i12, int i13) {
        int iRound;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i14 = i11 - scrollX;
        int i15 = i12 - scrollY;
        if (i14 == 0 && i15 == 0) {
            c();
            m();
            return;
        }
        setScrollingCacheEnabled(true);
        this.f22774e = true;
        int behindWidth = getBehindWidth();
        float f11 = behindWidth / 2;
        float f12 = f11 + (f(Math.min(1.0f, (Math.abs(i14) * 1.0f) / behindWidth)) * f11);
        int iAbs = Math.abs(i13);
        if (iAbs > 0) {
            iRound = Math.round(Math.abs(f12 / iAbs) * 1000.0f) * 4;
        } else {
            Math.abs(i14);
            iRound = 600;
        }
        this.f22772c.startScroll(scrollX, scrollY, i14, i15, Math.min(iRound, 600));
        invalidate();
    }

    public CustomViewAbove(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22781q = -1;
        this.f22787y = true;
        this.B = new ArrayList();
        this.H = 0;
        this.I = false;
        this.L = 0.0f;
        k();
    }

    public void setCurrentItem(int i11, boolean z11) {
        s(i11, z11, false);
    }

    public void setOnClosedListener(SlidingMenu.e eVar) {
    }

    public void setOnOpenedListener(SlidingMenu.g gVar) {
    }

    public static class d implements c {
        @Override // com.tplink.hellotp.ui.slidingmenu.CustomViewAbove.c
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
