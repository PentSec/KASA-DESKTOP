package com.yinglan.scrolllayout;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.yinglan.scrolllayout.content.ContentScrollView;

/* JADX INFO: loaded from: classes7.dex */
public class ScrollLayout extends FrameLayout {
    private int A;
    private f B;
    private ContentScrollView H;
    private ContentScrollView.a I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GestureDetector.OnGestureListener f73987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbsListView.OnScrollListener f73988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.OnScrollListener f73989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f73990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f73991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f73992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f73993g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Status f73994i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Scroller f73995k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GestureDetector f73996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f73997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f73998q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f73999r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f74000s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f74001v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f74002w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private InnerStatus f74003x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f74004y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f74005z;

    private enum InnerStatus {
        EXIT,
        OPENED,
        CLOSED,
        MOVING,
        SCROLLING
    }

    public enum Status {
        EXIT,
        OPENED,
        CLOSED
    }

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (f12 > 80.0f) {
                Status status = ScrollLayout.this.f73994i;
                Status status2 = Status.OPENED;
                if (!status.equals(status2) || (-ScrollLayout.this.getScrollY()) <= ScrollLayout.this.f74004y) {
                    ScrollLayout.this.o();
                    ScrollLayout.this.f73994i = status2;
                } else {
                    ScrollLayout.this.f73994i = Status.EXIT;
                    ScrollLayout.this.n();
                }
                return true;
            }
            if (f12 < 80.0f && ScrollLayout.this.getScrollY() <= (-ScrollLayout.this.f74004y)) {
                ScrollLayout.this.o();
                ScrollLayout.this.f73994i = Status.OPENED;
                return true;
            }
            if (f12 >= 80.0f || ScrollLayout.this.getScrollY() <= (-ScrollLayout.this.f74004y)) {
                return false;
            }
            ScrollLayout.this.m();
            ScrollLayout.this.f73994i = Status.CLOSED;
            return true;
        }
    }

    class b implements AbsListView.OnScrollListener {
        b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            ScrollLayout.this.p(absListView);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            ScrollLayout.this.p(absListView);
        }
    }

    class c extends RecyclerView.OnScrollListener {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            ScrollLayout.this.q(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            ScrollLayout.this.q(recyclerView);
        }
    }

    class d implements ContentScrollView.a {
        d() {
        }

        @Override // com.yinglan.scrolllayout.content.ContentScrollView.a
        public void onScrollChanged(int i11, int i12, int i13, int i14) {
            if (ScrollLayout.this.H == null) {
                return;
            }
            if (ScrollLayout.this.B != null) {
                ScrollLayout.this.B.c(i14);
            }
            if (ScrollLayout.this.H.getScrollY() == 0) {
                ScrollLayout.this.setDraggable(true);
            } else {
                ScrollLayout.this.setDraggable(false);
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74011a;

        static {
            int[] iArr = new int[InnerStatus.values().length];
            f74011a = iArr;
            try {
                iArr[InnerStatus.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74011a[InnerStatus.OPENED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74011a[InnerStatus.EXIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface f {
        void a(Status status);

        void b(float f11);

        void c(int i11);
    }

    public ScrollLayout(Context context) {
        super(context);
        a aVar = new a();
        this.f73987a = aVar;
        this.f73988b = new b();
        this.f73989c = new c();
        this.f73994i = Status.CLOSED;
        this.f73997p = true;
        this.f73998q = false;
        this.f73999r = true;
        this.f74000s = true;
        this.f74001v = true;
        this.f74002w = false;
        this.f74003x = InnerStatus.OPENED;
        this.f74004y = 0;
        this.f74005z = 0;
        this.A = 0;
        this.f73995k = new Scroller(getContext(), null, true);
        this.f73996o = new GestureDetector(getContext(), aVar);
        this.I = new d();
    }

    private void h() {
        float f11 = -((this.f74004y - this.f74005z) * 0.5f);
        if (getScrollY() > f11) {
            m();
            return;
        }
        if (!this.f73998q) {
            o();
            return;
        }
        int i11 = this.A;
        float f12 = -(((i11 - r2) * 0.8f) + this.f74004y);
        if (getScrollY() > f11 || getScrollY() <= f12) {
            n();
        } else {
            o();
        }
    }

    private boolean i(int i11) {
        if (this.f73998q) {
            if (i11 > 0 || getScrollY() < (-this.f74005z)) {
                return i11 >= 0 && getScrollY() <= (-this.A);
            }
            return true;
        }
        if (i11 > 0 || getScrollY() < (-this.f74005z)) {
            return i11 >= 0 && getScrollY() <= (-this.f74004y);
        }
        return true;
    }

    private void j(Context context, AttributeSet attributeSet) {
        int dimensionPixelOffset;
        int dimensionPixelOffset2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ue0.a.ScrollLayout);
        int i11 = ue0.a.ScrollLayout_maxOffset;
        if (typedArrayObtainStyledAttributes.hasValue(i11) && (dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i11, this.f74004y)) != getScreenHeight()) {
            this.f74004y = getScreenHeight() - dimensionPixelOffset2;
        }
        int i12 = ue0.a.ScrollLayout_minOffset;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f74005z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i12, this.f74005z);
        }
        int i13 = ue0.a.ScrollLayout_exitOffset;
        if (typedArrayObtainStyledAttributes.hasValue(i13) && (dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i13, getScreenHeight())) != getScreenHeight()) {
            this.A = getScreenHeight() - dimensionPixelOffset;
        }
        int i14 = ue0.a.ScrollLayout_allowHorizontalScroll;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.f73999r = typedArrayObtainStyledAttributes.getBoolean(i14, true);
        }
        int i15 = ue0.a.ScrollLayout_isSupportExit;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.f73998q = typedArrayObtainStyledAttributes.getBoolean(i15, true);
        }
        int i16 = ue0.a.ScrollLayout_mode;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            int integer = typedArrayObtainStyledAttributes.getInteger(i16, 0);
            if (integer == 0) {
                setToOpen();
            } else if (integer == 1 || integer != 2) {
                setToClosed();
            } else {
                setToExit();
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void k(Status status) {
        f fVar = this.B;
        if (fVar != null) {
            fVar.a(status);
        }
    }

    private void l(float f11) {
        f fVar = this.B;
        if (fVar != null) {
            fVar.b(f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(AbsListView absListView) {
        if (absListView.getChildCount() == 0) {
            setDraggable(true);
        } else if (absListView.getFirstVisiblePosition() == 0 && absListView.getChildAt(0).getTop() == absListView.getPaddingTop()) {
            setDraggable(true);
        } else {
            setDraggable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(RecyclerView recyclerView) {
        if (recyclerView.getChildCount() == 0) {
            setDraggable(true);
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int[] iArrFindFirstVisibleItemPositions = new int[1];
        if ((layoutManager instanceof LinearLayoutManager) || (layoutManager instanceof GridLayoutManager)) {
            iArrFindFirstVisibleItemPositions[0] = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            iArrFindFirstVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null);
        }
        if (iArrFindFirstVisibleItemPositions[0] == 0 && recyclerView.getChildAt(0).getTop() == recyclerView.getPaddingTop()) {
            setDraggable(true);
        } else {
            setDraggable(false);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f73995k.isFinished() || !this.f73995k.computeScrollOffset()) {
            return;
        }
        int currY = this.f73995k.getCurrY();
        scrollTo(0, currY);
        if (currY == (-this.f74005z) || currY == (-this.f74004y) || (this.f73998q && currY == (-this.A))) {
            this.f73995k.abortAnimation();
        } else {
            invalidate();
        }
    }

    public Status getCurrentStatus() {
        int i11 = e.f74011a[this.f74003x.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? Status.OPENED : Status.EXIT : Status.OPENED : Status.CLOSED;
    }

    public int getScreenHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int identifier = getContext().getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID);
        return displayMetrics.heightPixels - (identifier > 0 ? getContext().getResources().getDimensionPixelSize(identifier) : 0);
    }

    public void m() {
        if (this.f74003x == InnerStatus.CLOSED || this.f74004y == this.f74005z) {
            return;
        }
        int i11 = -getScrollY();
        int i12 = this.f74005z;
        int i13 = i11 - i12;
        if (i13 == 0) {
            return;
        }
        this.f74003x = InnerStatus.SCROLLING;
        this.f73995k.startScroll(0, getScrollY(), 0, i13, Math.abs((i13 * 300) / (this.f74004y - i12)) + 100);
        invalidate();
    }

    public void n() {
        if (!this.f73998q || this.f74003x == InnerStatus.EXIT || this.A == this.f74004y) {
            return;
        }
        int i11 = -getScrollY();
        int i12 = this.A;
        int i13 = i11 - i12;
        if (i13 == 0) {
            return;
        }
        this.f74003x = InnerStatus.SCROLLING;
        this.f73995k.startScroll(0, getScrollY(), 0, i13, Math.abs((i13 * 300) / (i12 - this.f74004y)) + 100);
        invalidate();
    }

    public void o() {
        if (this.f74003x == InnerStatus.OPENED || this.f74004y == this.f74005z) {
            return;
        }
        int i11 = -getScrollY();
        int i12 = this.f74004y;
        int i13 = i11 - i12;
        if (i13 == 0) {
            return;
        }
        this.f74003x = InnerStatus.SCROLLING;
        this.f73995k.startScroll(0, getScrollY(), 0, i13, Math.abs((i13 * 300) / (i12 - this.f74005z)) + 100);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f73997p) {
            return false;
        }
        if (!this.f74000s && this.f74003x == InnerStatus.CLOSED) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.f74001v) {
                        return false;
                    }
                    if (this.f74002w) {
                        return true;
                    }
                    int y11 = (int) (motionEvent.getY() - this.f73993g);
                    int x11 = (int) (motionEvent.getX() - this.f73992f);
                    if (Math.abs(y11) < 10) {
                        return false;
                    }
                    if (Math.abs(y11) < Math.abs(x11) && this.f73999r) {
                        this.f74001v = false;
                        this.f74002w = false;
                        return false;
                    }
                    InnerStatus innerStatus = this.f74003x;
                    if (innerStatus == InnerStatus.CLOSED) {
                        if (y11 < 0) {
                            return false;
                        }
                    } else if (innerStatus == InnerStatus.OPENED && !this.f73998q && y11 > 0) {
                        return false;
                    }
                    this.f74002w = true;
                    return true;
                }
                if (action != 3) {
                    return false;
                }
            }
            this.f74001v = true;
            this.f74002w = false;
            if (this.f74003x == InnerStatus.MOVING) {
                return true;
            }
        } else {
            this.f73990d = motionEvent.getX();
            float y12 = motionEvent.getY();
            this.f73991e = y12;
            this.f73992f = this.f73990d;
            this.f73993g = y12;
            this.f74001v = true;
            this.f74002w = false;
            if (!this.f73995k.isFinished()) {
                this.f73995k.forceFinished(true);
                this.f74003x = InnerStatus.MOVING;
                this.f74002w = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f74002w) {
            return false;
        }
        this.f73996o.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f73991e = motionEvent.getY();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                int y11 = (int) ((motionEvent.getY() - this.f73991e) * 1.2f);
                int iSignum = ((int) Math.signum(y11)) * Math.min(Math.abs(y11), 30);
                if (i(iSignum)) {
                    return true;
                }
                this.f74003x = InnerStatus.MOVING;
                int scrollY = getScrollY() - iSignum;
                int i11 = this.f74005z;
                if (scrollY >= (-i11)) {
                    scrollTo(0, -i11);
                } else {
                    int i12 = this.f74004y;
                    if (scrollY > (-i12) || this.f73998q) {
                        scrollTo(0, scrollY);
                    } else {
                        scrollTo(0, -i12);
                    }
                }
                this.f73991e = motionEvent.getY();
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (this.f74003x != InnerStatus.MOVING) {
            return false;
        }
        h();
        return true;
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        super.scrollTo(i11, i12);
        int i13 = this.f74004y;
        if (i13 == this.f74005z) {
            return;
        }
        if ((-i12) <= i13) {
            l((r1 - r0) / (i13 - r0));
        } else {
            l((r1 - i13) / (i13 - this.A));
        }
        if (i12 == (-this.f74005z)) {
            InnerStatus innerStatus = this.f74003x;
            InnerStatus innerStatus2 = InnerStatus.CLOSED;
            if (innerStatus != innerStatus2) {
                this.f74003x = innerStatus2;
                k(Status.CLOSED);
                return;
            }
            return;
        }
        if (i12 == (-this.f74004y)) {
            InnerStatus innerStatus3 = this.f74003x;
            InnerStatus innerStatus4 = InnerStatus.OPENED;
            if (innerStatus3 != innerStatus4) {
                this.f74003x = innerStatus4;
                k(Status.OPENED);
                return;
            }
            return;
        }
        if (this.f73998q && i12 == (-this.A)) {
            InnerStatus innerStatus5 = this.f74003x;
            InnerStatus innerStatus6 = InnerStatus.EXIT;
            if (innerStatus5 != innerStatus6) {
                this.f74003x = innerStatus6;
                k(Status.EXIT);
            }
        }
    }

    public void setAllowHorizontalScroll(boolean z11) {
        this.f73999r = z11;
    }

    public void setAssociatedListView(AbsListView absListView) {
        absListView.setOnScrollListener(this.f73988b);
        p(absListView);
    }

    public void setAssociatedRecyclerView(RecyclerView recyclerView) {
        recyclerView.addOnScrollListener(this.f73989c);
        q(recyclerView);
    }

    public void setAssociatedScrollView(ContentScrollView contentScrollView) {
        this.H = contentScrollView;
        contentScrollView.setScrollbarFadingEnabled(false);
        this.H.setOnScrollChangeListener(this.I);
    }

    public void setDraggable(boolean z11) {
        this.f74000s = z11;
    }

    public void setEnable(boolean z11) {
        this.f73997p = z11;
    }

    public void setExitOffset(int i11) {
        this.A = getScreenHeight() - i11;
    }

    public void setIsSupportExit(boolean z11) {
        this.f73998q = z11;
    }

    public void setMaxOffset(int i11) {
        this.f74004y = getScreenHeight() - i11;
    }

    public void setMinOffset(int i11) {
        this.f74005z = i11;
    }

    public void setOnScrollChangedListener(f fVar) {
        this.B = fVar;
    }

    public void setToClosed() {
        scrollTo(0, -this.f74005z);
        this.f74003x = InnerStatus.CLOSED;
        this.f73994i = Status.CLOSED;
    }

    public void setToExit() {
        if (this.f73998q) {
            scrollTo(0, -this.A);
            this.f74003x = InnerStatus.EXIT;
        }
    }

    public void setToOpen() {
        scrollTo(0, -this.f74004y);
        this.f74003x = InnerStatus.OPENED;
        this.f73994i = Status.OPENED;
    }

    public ScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.f73987a = aVar;
        this.f73988b = new b();
        this.f73989c = new c();
        this.f73994i = Status.CLOSED;
        this.f73997p = true;
        this.f73998q = false;
        this.f73999r = true;
        this.f74000s = true;
        this.f74001v = true;
        this.f74002w = false;
        this.f74003x = InnerStatus.OPENED;
        this.f74004y = 0;
        this.f74005z = 0;
        this.A = 0;
        this.f73995k = new Scroller(getContext(), null, true);
        this.f73996o = new GestureDetector(getContext(), aVar);
        this.I = new d();
        j(context, attributeSet);
    }

    public ScrollLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a aVar = new a();
        this.f73987a = aVar;
        this.f73988b = new b();
        this.f73989c = new c();
        this.f73994i = Status.CLOSED;
        this.f73997p = true;
        this.f73998q = false;
        this.f73999r = true;
        this.f74000s = true;
        this.f74001v = true;
        this.f74002w = false;
        this.f74003x = InnerStatus.OPENED;
        this.f74004y = 0;
        this.f74005z = 0;
        this.A = 0;
        this.f73995k = new Scroller(getContext(), null, true);
        this.f73996o = new GestureDetector(getContext(), aVar);
        this.I = new d();
        j(context, attributeSet);
    }
}
