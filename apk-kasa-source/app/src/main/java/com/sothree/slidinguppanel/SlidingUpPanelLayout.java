package com.sothree.slidinguppanel;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.sothree.slidinguppanel.a;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingUpPanelLayout extends ViewGroup {
    private static PanelState M1 = PanelState.COLLAPSED;
    private static final int[] V1 = {R.attr.gravity};

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f10458y1 = "SlidingUpPanelLayout";
    private float A;
    private int B;
    private float H;
    private boolean I;
    private boolean L;
    private float M;
    private float P;
    private float Q;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10460b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final List<d> f10461b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f10462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Drawable f10463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10466g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10467i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private View.OnClickListener f10468i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10469k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f10471p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f10472p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final com.sothree.slidinguppanel.a f10473p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f10475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10476s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private e7.a f10477v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f10478v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f10479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f10480x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final Rect f10481x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PanelState f10482y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PanelState f10483z;

    public enum PanelState {
        EXPANDED,
        COLLAPSED,
        ANCHORED,
        HIDDEN,
        DRAGGING
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SlidingUpPanelLayout.this.isEnabled() && SlidingUpPanelLayout.this.v()) {
                PanelState panelState = SlidingUpPanelLayout.this.f10482y;
                PanelState panelState2 = PanelState.EXPANDED;
                if (panelState != panelState2) {
                    PanelState panelState3 = SlidingUpPanelLayout.this.f10482y;
                    PanelState panelState4 = PanelState.ANCHORED;
                    if (panelState3 != panelState4) {
                        if (SlidingUpPanelLayout.this.H < 1.0f) {
                            SlidingUpPanelLayout.this.setPanelState(panelState4);
                            return;
                        } else {
                            SlidingUpPanelLayout.this.setPanelState(panelState2);
                            return;
                        }
                    }
                }
                SlidingUpPanelLayout.this.setPanelState(PanelState.COLLAPSED);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10487a;

        static {
            int[] iArr = new int[PanelState.values().length];
            f10487a = iArr;
            try {
                iArr[PanelState.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10487a[PanelState.ANCHORED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10487a[PanelState.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10487a[PanelState.COLLAPSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private class c extends a.c {
        private c() {
        }

        @Override // com.sothree.slidinguppanel.a.c
        public int b(View view, int i11, int i12) {
            int iQ = SlidingUpPanelLayout.this.q(0.0f);
            int iQ2 = SlidingUpPanelLayout.this.q(1.0f);
            return SlidingUpPanelLayout.this.f10467i ? Math.min(Math.max(i11, iQ2), iQ) : Math.min(Math.max(i11, iQ), iQ2);
        }

        @Override // com.sothree.slidinguppanel.a.c
        public int e(View view) {
            return SlidingUpPanelLayout.this.B;
        }

        @Override // com.sothree.slidinguppanel.a.c
        public void i(View view, int i11) {
            SlidingUpPanelLayout.this.y();
        }

        @Override // com.sothree.slidinguppanel.a.c
        public void j(int i11) {
            if (SlidingUpPanelLayout.this.f10473p1 == null || SlidingUpPanelLayout.this.f10473p1.w() != 0) {
                return;
            }
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            slidingUpPanelLayout.A = slidingUpPanelLayout.r(slidingUpPanelLayout.f10479w.getTop());
            SlidingUpPanelLayout.this.p();
            if (SlidingUpPanelLayout.this.A == 1.0f) {
                SlidingUpPanelLayout.this.B();
                SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.EXPANDED);
            } else if (SlidingUpPanelLayout.this.A == 0.0f) {
                SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.COLLAPSED);
            } else if (SlidingUpPanelLayout.this.A < 0.0f) {
                SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.HIDDEN);
                SlidingUpPanelLayout.this.f10479w.setVisibility(4);
            } else {
                SlidingUpPanelLayout.this.B();
                SlidingUpPanelLayout.this.setPanelStateInternal(PanelState.ANCHORED);
            }
        }

        @Override // com.sothree.slidinguppanel.a.c
        public void k(View view, int i11, int i12, int i13, int i14) {
            SlidingUpPanelLayout.this.x(i12);
            SlidingUpPanelLayout.this.invalidate();
        }

        @Override // com.sothree.slidinguppanel.a.c
        public void l(View view, float f11, float f12) {
            int iQ;
            if (SlidingUpPanelLayout.this.f10467i) {
                f12 = -f12;
            }
            if (f12 > 0.0f && SlidingUpPanelLayout.this.A <= SlidingUpPanelLayout.this.H) {
                SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
                iQ = slidingUpPanelLayout.q(slidingUpPanelLayout.H);
            } else if (f12 > 0.0f && SlidingUpPanelLayout.this.A > SlidingUpPanelLayout.this.H) {
                iQ = SlidingUpPanelLayout.this.q(1.0f);
            } else if (f12 < 0.0f && SlidingUpPanelLayout.this.A >= SlidingUpPanelLayout.this.H) {
                SlidingUpPanelLayout slidingUpPanelLayout2 = SlidingUpPanelLayout.this;
                iQ = slidingUpPanelLayout2.q(slidingUpPanelLayout2.H);
            } else if (f12 < 0.0f && SlidingUpPanelLayout.this.A < SlidingUpPanelLayout.this.H) {
                iQ = SlidingUpPanelLayout.this.q(0.0f);
            } else if (SlidingUpPanelLayout.this.A >= (SlidingUpPanelLayout.this.H + 1.0f) / 2.0f) {
                iQ = SlidingUpPanelLayout.this.q(1.0f);
            } else if (SlidingUpPanelLayout.this.A >= SlidingUpPanelLayout.this.H / 2.0f) {
                SlidingUpPanelLayout slidingUpPanelLayout3 = SlidingUpPanelLayout.this;
                iQ = slidingUpPanelLayout3.q(slidingUpPanelLayout3.H);
            } else {
                iQ = SlidingUpPanelLayout.this.q(0.0f);
            }
            if (SlidingUpPanelLayout.this.f10473p1 != null) {
                SlidingUpPanelLayout.this.f10473p1.H(view.getLeft(), iQ);
            }
            SlidingUpPanelLayout.this.invalidate();
        }

        @Override // com.sothree.slidinguppanel.a.c
        public boolean m(View view, int i11) {
            return !SlidingUpPanelLayout.this.I && view == SlidingUpPanelLayout.this.f10479w;
        }

        /* synthetic */ c(SlidingUpPanelLayout slidingUpPanelLayout, a aVar) {
            this();
        }
    }

    public interface d {
        void a(View view, PanelState panelState, PanelState panelState2);

        void onPanelSlide(View view, float f11);
    }

    public SlidingUpPanelLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void p() {
        if (this.f10466g > 0) {
            ViewCompat.setTranslationY(this.f10480x, getCurrentParallaxOffset());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q(float f11) {
        View view = this.f10479w;
        int i11 = (int) (f11 * this.B);
        return this.f10467i ? ((getMeasuredHeight() - getPaddingBottom()) - this.f10464e) - i11 : (getPaddingTop() - (view != null ? view.getMeasuredHeight() : 0)) + this.f10464e + i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float r(int i11) {
        int iQ = q(0.0f);
        return (this.f10467i ? iQ - i11 : i11 - iQ) / this.B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPanelStateInternal(PanelState panelState) {
        PanelState panelState2 = this.f10482y;
        if (panelState2 == panelState) {
            return;
        }
        this.f10482y = panelState;
        t(this, panelState2, panelState);
    }

    private static boolean u(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean w(View view, int i11, int i12) {
        int i13;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i14 = iArr2[0] + i11;
        int i15 = iArr2[1] + i12;
        int i16 = iArr[0];
        return i14 >= i16 && i14 < i16 + view.getWidth() && i15 >= (i13 = iArr[1]) && i15 < i13 + view.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i11) {
        PanelState panelState = this.f10482y;
        PanelState panelState2 = PanelState.DRAGGING;
        if (panelState != panelState2) {
            this.f10483z = panelState;
        }
        setPanelStateInternal(panelState2);
        this.A = r(i11);
        p();
        s(this.f10479w);
        LayoutParams layoutParams = (LayoutParams) this.f10480x.getLayoutParams();
        int height = ((getHeight() - getPaddingBottom()) - getPaddingTop()) - this.f10464e;
        if (this.A > 0.0f || this.f10469k) {
            if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1 || this.f10469k) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
            this.f10480x.requestLayout();
            return;
        }
        int paddingBottom = this.f10467i ? i11 - getPaddingBottom() : ((getHeight() - getPaddingBottom()) - this.f10479w.getMeasuredHeight()) - i11;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = paddingBottom;
        if (paddingBottom == height) {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        }
        this.f10480x.requestLayout();
    }

    protected void A() {
        z(0.0f, 0);
    }

    void B() {
        int left;
        int right;
        int top;
        int bottom;
        if (getChildCount() == 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        View view = this.f10479w;
        int i11 = 0;
        if (view == null || !u(view)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = this.f10479w.getLeft();
            right = this.f10479w.getRight();
            top = this.f10479w.getTop();
            bottom = this.f10479w.getBottom();
        }
        View childAt = getChildAt(0);
        int iMax = Math.max(paddingLeft, childAt.getLeft());
        int iMax2 = Math.max(paddingTop, childAt.getTop());
        int iMin = Math.min(width, childAt.getRight());
        int iMin2 = Math.min(height, childAt.getBottom());
        if (iMax >= left && iMax2 >= top && iMin <= right && iMin2 <= bottom) {
            i11 = 4;
        }
        childAt.setVisibility(i11);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        com.sothree.slidinguppanel.a aVar = this.f10473p1;
        if (aVar == null || !aVar.l(true)) {
            return;
        }
        if (isEnabled()) {
            ViewCompat.postInvalidateOnAnimation(this);
        } else {
            this.f10473p1.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (!isEnabled() || !v() || (this.I && actionMasked != 0)) {
            this.f10473p1.a();
            return super.dispatchTouchEvent(motionEvent);
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f10472p0 = false;
            this.M = x11;
            this.P = y11;
        } else if (actionMasked == 2) {
            float f11 = x11 - this.M;
            float f12 = y11 - this.P;
            this.M = x11;
            this.P = y11;
            if (Math.abs(f11) > Math.abs(f12)) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (!w(this.f10475r, (int) this.Q, (int) this.W)) {
                return super.dispatchTouchEvent(motionEvent);
            }
            boolean z11 = this.f10467i;
            if ((z11 ? 1 : -1) * f12 > 0.0f) {
                if (this.f10477v.a(this.f10475r, z11) > 0) {
                    this.f10472p0 = true;
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (this.f10472p0) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.dispatchTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    motionEvent.setAction(0);
                }
                this.f10472p0 = false;
                return onTouchEvent(motionEvent);
            }
            if (f12 * (z11 ? 1 : -1) < 0.0f) {
                if (this.A < 1.0f) {
                    this.f10472p0 = false;
                    return onTouchEvent(motionEvent);
                }
                if (!this.f10472p0 && this.f10473p1.y()) {
                    this.f10473p1.b();
                    motionEvent.setAction(0);
                }
                this.f10472p0 = true;
                return super.dispatchTouchEvent(motionEvent);
            }
        } else if (actionMasked == 1 && this.f10472p0) {
            this.f10473p1.F(0);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        View view;
        int bottom;
        int bottom2;
        super.draw(canvas);
        if (this.f10463d == null || (view = this.f10479w) == null) {
            return;
        }
        int right = view.getRight();
        if (this.f10467i) {
            bottom = this.f10479w.getTop() - this.f10465f;
            bottom2 = this.f10479w.getTop();
        } else {
            bottom = this.f10479w.getBottom();
            bottom2 = this.f10479w.getBottom() + this.f10465f;
        }
        this.f10463d.setBounds(this.f10479w.getLeft(), bottom, right, bottom2);
        this.f10463d.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j11) {
        boolean zDrawChild;
        int iSave = canvas.save(2);
        View view2 = this.f10479w;
        if (view2 == null || view2 == view) {
            zDrawChild = super.drawChild(canvas, view, j11);
        } else {
            canvas.getClipBounds(this.f10481x1);
            if (!this.f10469k) {
                if (this.f10467i) {
                    Rect rect = this.f10481x1;
                    rect.bottom = Math.min(rect.bottom, this.f10479w.getTop());
                } else {
                    Rect rect2 = this.f10481x1;
                    rect2.top = Math.max(rect2.top, this.f10479w.getBottom());
                }
            }
            if (this.f10470o) {
                canvas.clipRect(this.f10481x1);
            }
            zDrawChild = super.drawChild(canvas, view, j11);
            int i11 = this.f10460b;
            if (i11 != 0) {
                float f11 = this.A;
                if (f11 > 0.0f) {
                    this.f10462c.setColor((i11 & 16777215) | (((int) ((((-16777216) & i11) >>> 24) * f11)) << 24));
                    canvas.drawRect(this.f10481x1, this.f10462c);
                }
            }
        }
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getAnchorPoint() {
        return this.H;
    }

    public int getCoveredFadeColor() {
        return this.f10460b;
    }

    public int getCurrentParallaxOffset() {
        int iMax = (int) (this.f10466g * Math.max(this.A, 0.0f));
        return this.f10467i ? -iMax : iMax;
    }

    public int getMinFlingVelocity() {
        return this.f10459a;
    }

    public int getPanelHeight() {
        return this.f10464e;
    }

    public PanelState getPanelState() {
        return this.f10482y;
    }

    public int getShadowHeight() {
        return this.f10465f;
    }

    public void o(d dVar) {
        synchronized (this.f10461b1) {
            this.f10461b1.add(dVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10478v1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10478v1 = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i11 = this.f10474q;
        if (i11 != -1) {
            setDragView(findViewById(i11));
        }
        int i12 = this.f10476s;
        if (i12 != -1) {
            setScrollableView(findViewById(i12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            boolean r0 = r8.f10472p0
            r1 = 0
            if (r0 != 0) goto La4
            boolean r0 = r8.v()
            if (r0 != 0) goto Ld
            goto La4
        Ld:
            int r0 = androidx.core.view.MotionEventCompat.getActionMasked(r9)
            float r2 = r9.getX()
            float r3 = r9.getY()
            float r4 = r8.Q
            float r4 = r2 - r4
            float r4 = java.lang.Math.abs(r4)
            float r5 = r8.W
            float r5 = r3 - r5
            float r5 = java.lang.Math.abs(r5)
            com.sothree.slidinguppanel.a r6 = r8.f10473p1
            int r6 = r6.v()
            r7 = 1
            if (r0 == 0) goto L85
            if (r0 == r7) goto L4c
            r2 = 2
            if (r0 == r2) goto L3b
            r2 = 3
            if (r0 == r2) goto L4c
            goto L9d
        L3b:
            float r0 = (float) r6
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9d
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 <= 0) goto L9d
            com.sothree.slidinguppanel.a r9 = r8.f10473p1
            r9.b()
            r8.I = r7
            return r1
        L4c:
            com.sothree.slidinguppanel.a r0 = r8.f10473p1
            boolean r0 = r0.y()
            if (r0 == 0) goto L5a
            com.sothree.slidinguppanel.a r0 = r8.f10473p1
            r0.A(r9)
            return r7
        L5a:
            float r0 = (float) r6
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 > 0) goto L9d
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L9d
            float r0 = r8.A
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L9d
            android.view.View r0 = r8.f10479w
            float r2 = r8.Q
            int r2 = (int) r2
            float r3 = r8.W
            int r3 = (int) r3
            boolean r0 = r8.w(r0, r2, r3)
            if (r0 != 0) goto L9d
            android.view.View$OnClickListener r0 = r8.f10468i1
            if (r0 == 0) goto L9d
            r8.playSoundEffect(r1)
            android.view.View$OnClickListener r9 = r8.f10468i1
            r9.onClick(r8)
            return r7
        L85:
            r8.I = r1
            r8.Q = r2
            r8.W = r3
            android.view.View r0 = r8.f10471p
            int r2 = (int) r2
            int r3 = (int) r3
            boolean r0 = r8.w(r0, r2, r3)
            if (r0 != 0) goto L9d
            com.sothree.slidinguppanel.a r9 = r8.f10473p1
            r9.b()
            r8.I = r7
            return r1
        L9d:
            com.sothree.slidinguppanel.a r0 = r8.f10473p1
            boolean r9 = r0.I(r9)
            return r9
        La4:
            com.sothree.slidinguppanel.a r9 = r8.f10473p1
            r9.a()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sothree.slidinguppanel.SlidingUpPanelLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f10478v1) {
            int i15 = b.f10487a[this.f10482y.ordinal()];
            if (i15 == 1) {
                this.A = 1.0f;
            } else if (i15 == 2) {
                this.A = this.H;
            } else if (i15 != 3) {
                this.A = 0.0f;
            } else {
                this.A = r(q(0.0f) + (this.f10467i ? this.f10464e : -this.f10464e));
            }
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8 || (i16 != 0 && !this.f10478v1)) {
                int measuredHeight = childAt.getMeasuredHeight();
                int iQ = childAt == this.f10479w ? q(this.A) : paddingTop;
                if (!this.f10467i && childAt == this.f10480x && !this.f10469k) {
                    iQ = q(this.A) + this.f10479w.getMeasuredHeight();
                }
                int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                childAt.layout(i17, iQ, childAt.getMeasuredWidth() + i17, measuredHeight + iQ);
            }
        }
        if (this.f10478v1) {
            B();
        }
        p();
        this.f10478v1 = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        int iMakeMeasureSpec;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
        }
        if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
            throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
        }
        int childCount = getChildCount();
        if (childCount != 2) {
            throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
        }
        this.f10480x = getChildAt(0);
        View childAt = getChildAt(1);
        this.f10479w = childAt;
        if (this.f10471p == null) {
            setDragView(childAt);
        }
        if (this.f10479w.getVisibility() != 0) {
            this.f10482y = PanelState.HIDDEN;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (childAt2.getVisibility() != 8 || i15 != 0) {
                if (childAt2 == this.f10480x) {
                    i13 = (this.f10469k || this.f10482y == PanelState.HIDDEN) ? paddingTop : paddingTop - this.f10464e;
                    i14 = paddingLeft - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                } else {
                    i13 = childAt2 == this.f10479w ? paddingTop - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : paddingTop;
                    i14 = paddingLeft;
                }
                int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                int iMakeMeasureSpec2 = i16 == -2 ? View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE) : i16 == -1 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                if (i17 == -2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
                } else {
                    float f11 = layoutParams.f10485a;
                    if (f11 > 0.0f && f11 < 1.0f) {
                        i13 = (int) (i13 * f11);
                    } else if (i17 != -1) {
                        i13 = i17;
                    }
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                }
                childAt2.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
                View view = this.f10479w;
                if (childAt2 == view) {
                    this.B = view.getMeasuredHeight() - this.f10464e;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            PanelState panelState = (PanelState) bundle.getSerializable("sliding_state");
            this.f10482y = panelState;
            if (panelState == null) {
                panelState = M1;
            }
            this.f10482y = panelState;
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        PanelState panelState = this.f10482y;
        if (panelState == PanelState.DRAGGING) {
            panelState = this.f10483z;
        }
        bundle.putSerializable("sliding_state", panelState);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i12 != i14) {
            this.f10478v1 = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !v()) {
            return super.onTouchEvent(motionEvent);
        }
        try {
            this.f10473p1.A(motionEvent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    void s(View view) {
        synchronized (this.f10461b1) {
            Iterator<d> it = this.f10461b1.iterator();
            while (it.hasNext()) {
                it.next().onPanelSlide(view, this.A);
            }
        }
    }

    public void setAnchorPoint(float f11) {
        if (f11 <= 0.0f || f11 > 1.0f) {
            return;
        }
        this.H = f11;
        this.f10478v1 = true;
        requestLayout();
    }

    public void setClipPanel(boolean z11) {
        this.f10470o = z11;
    }

    public void setCoveredFadeColor(int i11) {
        this.f10460b = i11;
        requestLayout();
    }

    public void setDragView(View view) {
        View view2 = this.f10471p;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.f10471p = view;
        if (view != null) {
            view.setClickable(true);
            this.f10471p.setFocusable(false);
            this.f10471p.setFocusableInTouchMode(false);
            this.f10471p.setOnClickListener(new a());
        }
    }

    public void setFadeOnClickListener(View.OnClickListener onClickListener) {
        this.f10468i1 = onClickListener;
    }

    public void setGravity(int i11) {
        if (i11 != 48 && i11 != 80) {
            throw new IllegalArgumentException("gravity must be set to either top or bottom");
        }
        this.f10467i = i11 == 80;
        if (this.f10478v1) {
            return;
        }
        requestLayout();
    }

    public void setMinFlingVelocity(int i11) {
        this.f10459a = i11;
    }

    public void setOverlayed(boolean z11) {
        this.f10469k = z11;
    }

    public void setPanelHeight(int i11) {
        if (getPanelHeight() == i11) {
            return;
        }
        this.f10464e = i11;
        if (!this.f10478v1) {
            requestLayout();
        }
        if (getPanelState() == PanelState.COLLAPSED) {
            A();
            invalidate();
        }
    }

    public void setPanelState(PanelState panelState) {
        PanelState panelState2;
        PanelState panelState3;
        if (this.f10473p1.w() == 2) {
            Log.d(f10458y1, "View is settling. Aborting animation.");
            this.f10473p1.a();
        }
        if (panelState == null || panelState == (panelState2 = PanelState.DRAGGING)) {
            throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
        }
        if (isEnabled()) {
            boolean z11 = this.f10478v1;
            if ((!z11 && this.f10479w == null) || panelState == (panelState3 = this.f10482y) || panelState3 == panelState2) {
                return;
            }
            if (z11) {
                setPanelStateInternal(panelState);
                return;
            }
            if (panelState3 == PanelState.HIDDEN) {
                this.f10479w.setVisibility(0);
                requestLayout();
            }
            int i11 = b.f10487a[panelState.ordinal()];
            if (i11 == 1) {
                z(1.0f, 0);
                return;
            }
            if (i11 == 2) {
                z(this.H, 0);
            } else if (i11 == 3) {
                z(r(q(0.0f) + (this.f10467i ? this.f10464e : -this.f10464e)), 0);
            } else {
                if (i11 != 4) {
                    return;
                }
                z(0.0f, 0);
            }
        }
    }

    public void setParallaxOffset(int i11) {
        this.f10466g = i11;
        if (this.f10478v1) {
            return;
        }
        requestLayout();
    }

    public void setScrollableView(View view) {
        this.f10475r = view;
    }

    public void setScrollableViewHelper(e7.a aVar) {
        this.f10477v = aVar;
    }

    public void setShadowHeight(int i11) {
        this.f10465f = i11;
        if (this.f10478v1) {
            return;
        }
        invalidate();
    }

    public void setTouchEnabled(boolean z11) {
        this.L = z11;
    }

    void t(View view, PanelState panelState, PanelState panelState2) {
        synchronized (this.f10461b1) {
            Iterator<d> it = this.f10461b1.iterator();
            while (it.hasNext()) {
                it.next().a(view, panelState, panelState2);
            }
        }
        sendAccessibilityEvent(32);
    }

    public boolean v() {
        return (!this.L || this.f10479w == null || this.f10482y == PanelState.HIDDEN) ? false : true;
    }

    void y() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    boolean z(float f11, int i11) {
        if (isEnabled() && this.f10479w != null) {
            int iQ = q(f11);
            com.sothree.slidinguppanel.a aVar = this.f10473p1;
            View view = this.f10479w;
            if (aVar.J(view, view.getLeft(), iQ)) {
                y();
                ViewCompat.postInvalidateOnAnimation(this);
                return true;
            }
        }
        return false;
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[] f10484b = {R.attr.layout_weight};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f10485a;

        public LayoutParams() {
            super(-1, -1);
            this.f10485a = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f10485a = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f10485a = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10485a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f10484b);
            if (typedArrayObtainStyledAttributes != null) {
                this.f10485a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public SlidingUpPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SlidingUpPanelLayout(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sothree.slidinguppanel.SlidingUpPanelLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setDragView(int i11) {
        this.f10474q = i11;
        setDragView(findViewById(i11));
    }
}
