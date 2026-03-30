package com.handmark.pulltorefresh.library;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.handmark.pulltorefresh.library.internal.FlipLoadingLayout;
import com.handmark.pulltorefresh.library.internal.LoadingLayout;
import com.handmark.pulltorefresh.library.internal.RotateLoadingLayout;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PullToRefreshBase<T extends View> extends LinearLayout {
    private Interpolator A;
    private AnimationStyle B;
    private LoadingLayout H;
    private LoadingLayout I;
    private e<T> L;
    private PullToRefreshBase<T>.g M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f9459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f9461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9463g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9464i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private State f9465k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Mode f9466o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Mode f9467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    T f9468q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FrameLayout f9469r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9470s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9471v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f9472w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f9473x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f9474y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f9475z;

    public enum AnimationStyle {
        ROTATE,
        FLIP;

        static AnimationStyle getDefault() {
            return ROTATE;
        }

        static AnimationStyle mapIntToValue(int i11) {
            return i11 != 1 ? ROTATE : FLIP;
        }

        LoadingLayout createLoadingLayout(Context context, Mode mode, Orientation orientation, TypedArray typedArray) {
            return a.f9479d[ordinal()] != 2 ? new RotateLoadingLayout(context, mode, orientation, typedArray) : new FlipLoadingLayout(context, mode, orientation, typedArray);
        }
    }

    public enum Mode {
        DISABLED(0),
        PULL_FROM_START(1),
        PULL_FROM_END(2),
        BOTH(3),
        MANUAL_REFRESH_ONLY(4);

        public static Mode PULL_DOWN_TO_REFRESH;
        public static Mode PULL_UP_TO_REFRESH;
        private int mIntValue;

        static {
            Mode mode = PULL_FROM_START;
            Mode mode2 = PULL_FROM_END;
            PULL_DOWN_TO_REFRESH = mode;
            PULL_UP_TO_REFRESH = mode2;
        }

        Mode(int i11) {
            this.mIntValue = i11;
        }

        static Mode getDefault() {
            return PULL_FROM_START;
        }

        static Mode mapIntToValue(int i11) {
            for (Mode mode : values()) {
                if (i11 == mode.getIntValue()) {
                    return mode;
                }
            }
            return getDefault();
        }

        int getIntValue() {
            return this.mIntValue;
        }

        boolean permitsPullToRefresh() {
            return (this == DISABLED || this == MANUAL_REFRESH_ONLY) ? false : true;
        }

        public boolean showFooterLoadingLayout() {
            return this == PULL_FROM_END || this == BOTH || this == MANUAL_REFRESH_ONLY;
        }

        public boolean showHeaderLoadingLayout() {
            return this == PULL_FROM_START || this == BOTH;
        }
    }

    public enum Orientation {
        VERTICAL,
        HORIZONTAL
    }

    public enum State {
        RESET(0),
        PULL_TO_REFRESH(1),
        RELEASE_TO_REFRESH(2),
        REFRESHING(8),
        MANUAL_REFRESHING(9),
        OVERSCROLLING(16);

        private int mIntValue;

        State(int i11) {
            this.mIntValue = i11;
        }

        static State mapIntToValue(int i11) {
            for (State state : values()) {
                if (i11 == state.getIntValue()) {
                    return state;
                }
            }
            return RESET;
        }

        int getIntValue() {
            return this.mIntValue;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f9478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f9479d;

        static {
            int[] iArr = new int[AnimationStyle.values().length];
            f9479d = iArr;
            try {
                iArr[AnimationStyle.ROTATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9479d[AnimationStyle.FLIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            f9478c = iArr2;
            try {
                iArr2[Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9478c[Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9478c[Mode.MANUAL_REFRESH_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9478c[Mode.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[State.values().length];
            f9477b = iArr3;
            try {
                iArr3[State.RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9477b[State.PULL_TO_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9477b[State.RELEASE_TO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9477b[State.REFRESHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9477b[State.MANUAL_REFRESHING.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9477b[State.OVERSCROLLING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[Orientation.values().length];
            f9476a = iArr4;
            try {
                iArr4[Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9476a[Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public interface b {
    }

    public interface c<V extends View> {
    }

    public interface d<V extends View> {
    }

    public interface e<V extends View> {
        void a(PullToRefreshBase<V> pullToRefreshBase);
    }

    interface f {
        void a();
    }

    final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Interpolator f9480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f9483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f f9484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f9485f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f9486g = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9487i = -1;

        public g(int i11, int i12, long j11, f fVar) {
            this.f9482c = i11;
            this.f9481b = i12;
            this.f9480a = PullToRefreshBase.this.A;
            this.f9483d = j11;
            this.f9484e = fVar;
        }

        public void a() {
            this.f9485f = false;
            PullToRefreshBase.this.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9486g == -1) {
                this.f9486g = System.currentTimeMillis();
            } else {
                int iRound = this.f9482c - Math.round((this.f9482c - this.f9481b) * this.f9480a.getInterpolation(Math.max(Math.min(((System.currentTimeMillis() - this.f9486g) * 1000) / this.f9483d, 1000L), 0L) / 1000.0f));
                this.f9487i = iRound;
                PullToRefreshBase.this.setHeaderScroll(iRound);
            }
            if (this.f9485f && this.f9481b != this.f9487i) {
                com.handmark.pulltorefresh.library.internal.c.a(PullToRefreshBase.this, this);
                return;
            }
            f fVar = this.f9484e;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    public PullToRefreshBase(Context context) {
        super(context);
        this.f9462f = false;
        this.f9463g = false;
        this.f9464i = true;
        this.f9465k = State.RESET;
        this.f9466o = Mode.getDefault();
        this.f9470s = true;
        this.f9471v = false;
        this.f9472w = false;
        this.f9473x = true;
        this.f9474y = true;
        this.f9475z = true;
        this.B = AnimationStyle.getDefault();
        m(context, null);
    }

    private void A() {
        float f11;
        float f12;
        int iRound;
        int footerSize;
        if (a.f9476a[getPullToRefreshScrollDirection().ordinal()] != 1) {
            f11 = this.f9461e;
            f12 = this.f9459c;
        } else {
            f11 = this.f9460d;
            f12 = this.f9458b;
        }
        int[] iArr = a.f9478c;
        if (iArr[this.f9467p.ordinal()] != 1) {
            iRound = Math.round(Math.min(f11 - f12, 0.0f) / 2.0f);
            footerSize = getHeaderSize();
        } else {
            iRound = Math.round(Math.max(f11 - f12, 0.0f) / 2.0f);
            footerSize = getFooterSize();
        }
        setHeaderScroll(iRound);
        if (iRound == 0 || s()) {
            return;
        }
        float fAbs = Math.abs(iRound) / footerSize;
        if (iArr[this.f9467p.ordinal()] != 1) {
            this.H.c(fAbs);
        } else {
            this.I.c(fAbs);
        }
        State state = this.f9465k;
        State state2 = State.PULL_TO_REFRESH;
        if (state != state2 && footerSize >= Math.abs(iRound)) {
            D(state2, new boolean[0]);
        } else {
            if (this.f9465k != state2 || footerSize >= Math.abs(iRound)) {
                return;
            }
            D(State.RELEASE_TO_REFRESH, new boolean[0]);
        }
    }

    private void F(int i11, long j11) {
        G(i11, j11, 0L, null);
    }

    private void G(int i11, long j11, long j12, f fVar) {
        PullToRefreshBase<T>.g gVar = this.M;
        if (gVar != null) {
            gVar.a();
        }
        int scrollY = a.f9476a[getPullToRefreshScrollDirection().ordinal()] != 1 ? getScrollY() : getScrollX();
        if (scrollY != i11) {
            if (this.A == null) {
                this.A = new DecelerateInterpolator();
            }
            PullToRefreshBase<T>.g gVar2 = new g(scrollY, i11, j11, fVar);
            this.M = gVar2;
            if (j12 > 0) {
                postDelayed(gVar2, j12);
            } else {
                post(gVar2);
            }
        }
    }

    private void c(Context context, T t11) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.f9469r = frameLayout;
        frameLayout.addView(t11, -1, -1);
        e(this.f9469r, new LinearLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        e<T> eVar = this.L;
        if (eVar != null) {
            eVar.a(this);
        }
    }

    private LinearLayout.LayoutParams getLoadingLayoutLayoutParams() {
        return a.f9476a[getPullToRefreshScrollDirection().ordinal()] != 1 ? new LinearLayout.LayoutParams(-1, -2) : new LinearLayout.LayoutParams(-2, -1);
    }

    private int getMaximumPullScroll() {
        return a.f9476a[getPullToRefreshScrollDirection().ordinal()] != 1 ? Math.round(getHeight() / 2.0f) : Math.round(getWidth() / 2.0f);
    }

    private void m(Context context, AttributeSet attributeSet) {
        if (a.f9476a[getPullToRefreshScrollDirection().ordinal()] != 1) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
        setGravity(17);
        this.f9457a = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.PullToRefresh);
        int i11 = n.PullToRefresh_ptrMode;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f9466o = Mode.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(i11, 0));
        }
        int i12 = n.PullToRefresh_ptrAnimationStyle;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.B = AnimationStyle.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(i12, 0));
        }
        T t11 = (T) i(context, attributeSet);
        this.f9468q = t11;
        c(context, t11);
        this.H = g(context, Mode.PULL_FROM_START, typedArrayObtainStyledAttributes);
        this.I = g(context, Mode.PULL_FROM_END, typedArrayObtainStyledAttributes);
        int i13 = n.PullToRefresh_ptrRefreshableViewBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i13);
            if (drawable != null) {
                this.f9468q.setBackgroundDrawable(drawable);
            }
        } else {
            int i14 = n.PullToRefresh_ptrAdapterViewBackground;
            if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                com.handmark.pulltorefresh.library.internal.b.a("ptrAdapterViewBackground", "ptrRefreshableViewBackground");
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(i14);
                if (drawable2 != null) {
                    this.f9468q.setBackgroundDrawable(drawable2);
                }
            }
        }
        int i15 = n.PullToRefresh_ptrOverScroll;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.f9474y = typedArrayObtainStyledAttributes.getBoolean(i15, true);
        }
        int i16 = n.PullToRefresh_ptrScrollingWhileRefreshingEnabled;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            this.f9471v = typedArrayObtainStyledAttributes.getBoolean(i16, false);
        }
        int i17 = n.PullToRefresh_ptrInitRefreshing;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            this.f9463g = typedArrayObtainStyledAttributes.getBoolean(i17, false);
        }
        int i18 = n.PullToRefresh_ptrChildViewClickableWhileRefreshing;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            this.f9472w = typedArrayObtainStyledAttributes.getBoolean(i18, false);
        }
        l(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        I();
    }

    private boolean p() {
        int i11 = a.f9478c[this.f9466o.ordinal()];
        if (i11 == 1) {
            return q();
        }
        if (i11 == 2) {
            return r();
        }
        if (i11 != 4) {
            return false;
        }
        return q() || r();
    }

    protected final void B() {
        int maximumPullScroll = (int) (getMaximumPullScroll() * 1.2f);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i11 = a.f9476a[getPullToRefreshScrollDirection().ordinal()];
        if (i11 == 1) {
            if (this.f9466o.showHeaderLoadingLayout()) {
                this.H.setWidth(maximumPullScroll);
                paddingLeft = -maximumPullScroll;
            } else {
                paddingLeft = 0;
            }
            if (this.f9466o.showFooterLoadingLayout()) {
                this.I.setWidth(maximumPullScroll);
                paddingRight = -maximumPullScroll;
            } else {
                paddingRight = 0;
            }
        } else if (i11 == 2) {
            if (this.f9466o.showHeaderLoadingLayout()) {
                this.H.setHeight(maximumPullScroll);
                paddingTop = -maximumPullScroll;
            } else {
                paddingTop = 0;
            }
            if (this.f9466o.showFooterLoadingLayout()) {
                this.I.setHeight(maximumPullScroll);
                paddingBottom = -maximumPullScroll;
            } else {
                paddingBottom = 0;
            }
        }
        setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    protected final void C(int i11, int i12) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f9469r.getLayoutParams();
        int i13 = a.f9476a[getPullToRefreshScrollDirection().ordinal()];
        if (i13 == 1) {
            if (layoutParams.width != i11) {
                layoutParams.width = i11;
                this.f9469r.requestLayout();
                return;
            }
            return;
        }
        if (i13 == 2 && layoutParams.height != i12) {
            layoutParams.height = i12;
            this.f9469r.requestLayout();
        }
    }

    final void D(State state, boolean... zArr) {
        this.f9465k = state;
        int i11 = a.f9477b[state.ordinal()];
        if (i11 == 1) {
            z();
            return;
        }
        if (i11 == 2) {
            v();
            return;
        }
        if (i11 == 3) {
            y();
        } else if (i11 == 4 || i11 == 5) {
            x(zArr[0]);
        }
    }

    protected final void E(int i11) {
        F(i11, getPullToRefreshScrollDuration());
    }

    protected final void H(int i11, f fVar) {
        G(i11, getPullToRefreshScrollDuration(), 0L, fVar);
    }

    protected void I() {
        LinearLayout.LayoutParams loadingLayoutLayoutParams = getLoadingLayoutLayoutParams();
        if (this == this.H.getParent()) {
            removeView(this.H);
        }
        if (this.f9466o.showHeaderLoadingLayout()) {
            d(this.H, 0, loadingLayoutLayoutParams);
        }
        if (this == this.I.getParent()) {
            removeView(this.I);
        }
        if (this.f9466o.showFooterLoadingLayout()) {
            e(this.I, loadingLayoutLayoutParams);
        }
        B();
        Mode mode = this.f9466o;
        if (mode == Mode.BOTH) {
            mode = Mode.PULL_FROM_START;
        }
        this.f9467p = mode;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        View refreshableView = getRefreshableView();
        if (!(refreshableView instanceof ViewGroup)) {
            throw new UnsupportedOperationException("Refreshable View is not a ViewGroup so can't addView");
        }
        ((ViewGroup) refreshableView).addView(view, i11, layoutParams);
    }

    protected final void d(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
    }

    protected final void e(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, -1, layoutParams);
    }

    protected LoadingLayout g(Context context, Mode mode, TypedArray typedArray) {
        LoadingLayout loadingLayoutCreateLoadingLayout = this.B.createLoadingLayout(context, mode, getPullToRefreshScrollDirection(), typedArray);
        loadingLayoutCreateLoadingLayout.setVisibility(4);
        return loadingLayoutCreateLoadingLayout;
    }

    public final Mode getCurrentMode() {
        return this.f9467p;
    }

    public final boolean getFilterTouchEvents() {
        return this.f9473x;
    }

    protected final LoadingLayout getFooterLayout() {
        return this.I;
    }

    protected final int getFooterSize() {
        return this.I.getContentSize();
    }

    protected final LoadingLayout getHeaderLayout() {
        return this.H;
    }

    protected final int getHeaderSize() {
        return this.H.getContentSize();
    }

    public final com.handmark.pulltorefresh.library.a getLoadingLayoutProxy() {
        return k(true, true);
    }

    public final Mode getMode() {
        return this.f9466o;
    }

    public abstract Orientation getPullToRefreshScrollDirection();

    protected int getPullToRefreshScrollDuration() {
        return 200;
    }

    protected int getPullToRefreshScrollDurationLonger() {
        return 325;
    }

    public final T getRefreshableView() {
        return this.f9468q;
    }

    protected FrameLayout getRefreshableViewWrapper() {
        return this.f9469r;
    }

    public final boolean getShowViewWhileRefreshing() {
        return this.f9470s;
    }

    public final State getState() {
        return this.f9465k;
    }

    protected com.handmark.pulltorefresh.library.b h(boolean z11, boolean z12) {
        com.handmark.pulltorefresh.library.b bVar = new com.handmark.pulltorefresh.library.b();
        if (z11 && this.f9466o.showHeaderLoadingLayout()) {
            bVar.a(this.H);
        }
        if (z12 && this.f9466o.showFooterLoadingLayout()) {
            bVar.a(this.I);
        }
        return bVar;
    }

    protected abstract T i(Context context, AttributeSet attributeSet);

    protected final void j() {
        this.f9475z = false;
    }

    public final com.handmark.pulltorefresh.library.a k(boolean z11, boolean z12) {
        return h(z11, z12);
    }

    public final boolean n() {
        return this.f9466o.permitsPullToRefresh();
    }

    public final boolean o() {
        return this.f9474y && com.handmark.pulltorefresh.library.c.a(this.f9468q);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f11;
        float f12;
        if (!n()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f9462f = false;
            return false;
        }
        if (this.f9472w && s()) {
            return false;
        }
        if (action != 0 && this.f9462f) {
            return true;
        }
        if (action != 0) {
            if (action == 2) {
                if (!this.f9471v && s()) {
                    return true;
                }
                if (p()) {
                    float y11 = motionEvent.getY();
                    float x11 = motionEvent.getX();
                    if (a.f9476a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                        f11 = y11 - this.f9459c;
                        f12 = x11 - this.f9458b;
                    } else {
                        f11 = x11 - this.f9458b;
                        f12 = y11 - this.f9459c;
                    }
                    float fAbs = Math.abs(f11);
                    if (fAbs > this.f9457a && (!this.f9473x || fAbs > Math.abs(f12))) {
                        if (this.f9466o.showHeaderLoadingLayout() && f11 >= 1.0f && r()) {
                            this.f9459c = y11;
                            this.f9458b = x11;
                            this.f9462f = true;
                            if (this.f9466o == Mode.BOTH) {
                                this.f9467p = Mode.PULL_FROM_START;
                            }
                        } else if (this.f9466o.showFooterLoadingLayout() && f11 <= -1.0f && q()) {
                            this.f9459c = y11;
                            this.f9458b = x11;
                            this.f9462f = true;
                            if (this.f9466o == Mode.BOTH) {
                                this.f9467p = Mode.PULL_FROM_END;
                            }
                        }
                    }
                }
            }
        } else if (p()) {
            float y12 = motionEvent.getY();
            this.f9461e = y12;
            this.f9459c = y12;
            float x12 = motionEvent.getX();
            this.f9460d = x12;
            this.f9458b = x12;
            this.f9462f = false;
        }
        return this.f9462f;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f9464i && this.f9463g) {
            if (getHeaderSize() > 0 || getFooterSize() > 0) {
                D(State.REFRESHING, true);
                this.f9464i = false;
            }
        }
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        setMode(Mode.mapIntToValue(bundle.getInt("ptr_mode", 0)));
        this.f9467p = Mode.mapIntToValue(bundle.getInt("ptr_current_mode", 0));
        this.f9471v = bundle.getBoolean("ptr_disable_scrolling", false);
        this.f9470s = bundle.getBoolean("ptr_show_refreshing_view", true);
        super.onRestoreInstanceState(bundle.getParcelable("ptr_super"));
        State stateMapIntToValue = State.mapIntToValue(bundle.getInt("ptr_state", 0));
        if (stateMapIntToValue == State.REFRESHING || stateMapIntToValue == State.MANUAL_REFRESHING) {
            D(stateMapIntToValue, true);
        }
        t(bundle);
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        u(bundle);
        bundle.putInt("ptr_state", this.f9465k.getIntValue());
        bundle.putInt("ptr_mode", this.f9466o.getIntValue());
        bundle.putInt("ptr_current_mode", this.f9467p.getIntValue());
        bundle.putBoolean("ptr_disable_scrolling", this.f9471v);
        bundle.putBoolean("ptr_show_refreshing_view", this.f9470s);
        bundle.putParcelable("ptr_super", super.onSaveInstanceState());
        return bundle;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        B();
        C(i11, i12);
        post(new Runnable() { // from class: com.handmark.pulltorefresh.library.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f9508a.requestLayout();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.n()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r4.f9471v
            r2 = 1
            if (r0 != 0) goto L14
            boolean r0 = r4.s()
            if (r0 == 0) goto L14
            return r2
        L14:
            int r0 = r5.getAction()
            if (r0 != 0) goto L21
            int r0 = r5.getEdgeFlags()
            if (r0 == 0) goto L21
            return r1
        L21:
            int r0 = r5.getAction()
            if (r0 == 0) goto L71
            if (r0 == r2) goto L44
            r3 = 2
            if (r0 == r3) goto L30
            r5 = 3
            if (r0 == r5) goto L44
            goto L88
        L30:
            boolean r0 = r4.f9462f
            if (r0 == 0) goto L88
            float r0 = r5.getY()
            r4.f9459c = r0
            float r5 = r5.getX()
            r4.f9458b = r5
            r4.A()
            return r2
        L44:
            boolean r5 = r4.f9462f
            if (r5 == 0) goto L88
            r4.f9462f = r1
            com.handmark.pulltorefresh.library.PullToRefreshBase$State r5 = r4.f9465k
            com.handmark.pulltorefresh.library.PullToRefreshBase$State r0 = com.handmark.pulltorefresh.library.PullToRefreshBase.State.RELEASE_TO_REFRESH
            if (r5 != r0) goto L5f
            com.handmark.pulltorefresh.library.PullToRefreshBase$e<T extends android.view.View> r5 = r4.L
            if (r5 != 0) goto L55
            goto L5f
        L55:
            com.handmark.pulltorefresh.library.PullToRefreshBase$State r5 = com.handmark.pulltorefresh.library.PullToRefreshBase.State.REFRESHING
            boolean[] r0 = new boolean[r2]
            r0[r1] = r2
            r4.D(r5, r0)
            return r2
        L5f:
            boolean r5 = r4.s()
            if (r5 == 0) goto L69
            r4.E(r1)
            return r2
        L69:
            com.handmark.pulltorefresh.library.PullToRefreshBase$State r5 = com.handmark.pulltorefresh.library.PullToRefreshBase.State.RESET
            boolean[] r0 = new boolean[r1]
            r4.D(r5, r0)
            return r2
        L71:
            boolean r0 = r4.p()
            if (r0 == 0) goto L88
            float r0 = r5.getY()
            r4.f9461e = r0
            r4.f9459c = r0
            float r5 = r5.getX()
            r4.f9460d = r5
            r4.f9458b = r5
            return r2
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.handmark.pulltorefresh.library.PullToRefreshBase.onTouchEvent(android.view.MotionEvent):boolean");
    }

    protected abstract boolean q();

    protected abstract boolean r();

    public final boolean s() {
        State state = this.f9465k;
        return state == State.REFRESHING || state == State.MANUAL_REFRESHING;
    }

    public void setChildClickableWhileRefreshing(boolean z11) {
        this.f9472w = z11;
    }

    public void setDisableScrollingWhileRefreshing(boolean z11) {
        setScrollingWhileRefreshingEnabled(!z11);
    }

    public final void setFilterTouchEvents(boolean z11) {
        this.f9473x = z11;
    }

    protected final void setHeaderScroll(int i11) {
        int maximumPullScroll = getMaximumPullScroll();
        int iMin = Math.min(maximumPullScroll, Math.max(-maximumPullScroll, i11));
        if (this.f9475z) {
            if (iMin < 0) {
                this.H.setVisibility(0);
            } else if (iMin > 0) {
                this.I.setVisibility(0);
            } else {
                this.H.setVisibility(4);
                this.I.setVisibility(4);
            }
        }
        int i12 = a.f9476a[getPullToRefreshScrollDirection().ordinal()];
        if (i12 == 1) {
            scrollTo(iMin, 0);
        } else {
            if (i12 != 2) {
                return;
            }
            scrollTo(0, iMin);
        }
    }

    public void setInitRefresing(boolean z11) {
        this.f9463g = z11;
    }

    public void setLastUpdatedLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setLastUpdatedLabel(charSequence);
    }

    public void setLoadingDrawable(Drawable drawable) {
        getLoadingLayoutProxy().setLoadingDrawable(drawable);
    }

    @Override // android.view.View
    public void setLongClickable(boolean z11) {
        getRefreshableView().setLongClickable(z11);
    }

    public final void setMode(Mode mode) {
        if (mode != this.f9466o) {
            this.f9466o = mode;
            I();
        }
    }

    public final void setOnRefreshListener(e<T> eVar) {
        this.L = eVar;
    }

    public void setPullLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setPullLabel(charSequence);
    }

    public final void setPullToRefreshEnabled(boolean z11) {
        setMode(z11 ? Mode.getDefault() : Mode.DISABLED);
    }

    public final void setPullToRefreshOverScrollEnabled(boolean z11) {
        this.f9474y = z11;
    }

    public final void setRefreshing() {
        setRefreshing(true);
    }

    public void setRefreshingLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setRefreshingLabel(charSequence);
    }

    public void setReleaseLabel(CharSequence charSequence) {
        setReleaseLabel(charSequence, Mode.BOTH);
    }

    public void setScrollAnimationInterpolator(Interpolator interpolator) {
        this.A = interpolator;
    }

    public final void setScrollingWhileRefreshingEnabled(boolean z11) {
        this.f9471v = z11;
    }

    public final void setShowViewWhileRefreshing(boolean z11) {
        this.f9470s = z11;
    }

    protected void v() {
        int i11 = a.f9478c[this.f9467p.ordinal()];
        if (i11 == 1) {
            this.I.e();
        } else {
            if (i11 != 2) {
                return;
            }
            this.H.e();
        }
    }

    public final void w() {
        if (s()) {
            D(State.RESET, new boolean[0]);
        }
    }

    protected void x(boolean z11) {
        if (this.f9466o.showHeaderLoadingLayout()) {
            this.H.g();
        }
        if (this.f9466o.showFooterLoadingLayout()) {
            this.I.g();
        }
        if (!z11) {
            f();
            return;
        }
        if (!this.f9470s) {
            E(0);
            return;
        }
        f fVar = new f() { // from class: com.handmark.pulltorefresh.library.e
            @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.f
            public final void a() {
                this.f9509a.f();
            }
        };
        int i11 = a.f9478c[this.f9467p.ordinal()];
        if (i11 == 1 || i11 == 3) {
            H(getFooterSize(), fVar);
        } else {
            H(-getHeaderSize(), fVar);
        }
    }

    protected void y() {
        int i11 = a.f9478c[this.f9467p.ordinal()];
        if (i11 == 1) {
            this.I.i();
        } else {
            if (i11 != 2) {
                return;
            }
            this.H.i();
        }
    }

    protected void z() {
        this.f9462f = false;
        this.f9475z = true;
        this.H.k();
        this.I.k();
        E(0);
    }

    public void setLoadingDrawable(Drawable drawable, Mode mode) {
        k(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setLoadingDrawable(drawable);
    }

    public final void setOnRefreshListener(d<T> dVar) {
        this.L = null;
    }

    public void setPullLabel(CharSequence charSequence, Mode mode) {
        k(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setPullLabel(charSequence);
    }

    public final void setRefreshing(boolean z11) {
        if (s()) {
            return;
        }
        D(State.MANUAL_REFRESHING, z11);
    }

    public void setRefreshingLabel(CharSequence charSequence, Mode mode) {
        k(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setRefreshingLabel(charSequence);
    }

    public void setReleaseLabel(CharSequence charSequence, Mode mode) {
        k(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setReleaseLabel(charSequence);
    }

    public PullToRefreshBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9462f = false;
        this.f9463g = false;
        this.f9464i = true;
        this.f9465k = State.RESET;
        this.f9466o = Mode.getDefault();
        this.f9470s = true;
        this.f9471v = false;
        this.f9472w = false;
        this.f9473x = true;
        this.f9474y = true;
        this.f9475z = true;
        this.B = AnimationStyle.getDefault();
        m(context, attributeSet);
    }

    protected void l(TypedArray typedArray) {
    }

    public void setOnPullEventListener(c<T> cVar) {
    }

    protected void t(Bundle bundle) {
    }

    protected void u(Bundle bundle) {
    }
}
