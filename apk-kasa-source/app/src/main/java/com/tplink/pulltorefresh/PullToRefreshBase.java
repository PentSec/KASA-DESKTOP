package com.tplink.pulltorefresh;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.tplink.pulltorefresh.internal.LoadingLayout;
import u7.r;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PullToRefreshBase<T extends View> extends LinearLayout {
    private Activity A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f71585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f71586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f71587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f71589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f71590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f71591g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f71592i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f71593k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f71594o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f71595p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f71596q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    T f71597r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f71598s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LoadingLayout f71599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LoadingLayout f71600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f71601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Handler f71602y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PullToRefreshBase<T>.c f71603z;

    public interface a {
    }

    public interface b {
    }

    final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f71605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f71606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f71607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f71608e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f71609f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f71610g = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Interpolator f71604a = new AccelerateDecelerateInterpolator();

        public c(Handler handler, int i11, int i12) {
            this.f71607d = handler;
            this.f71606c = i11;
            this.f71605b = i12;
        }

        public void a() {
            this.f71608e = false;
            this.f71607d.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f71609f == -1) {
                this.f71609f = System.currentTimeMillis();
            } else {
                int iRound = this.f71606c - Math.round((this.f71606c - this.f71605b) * this.f71604a.getInterpolation(Math.max(Math.min(((System.currentTimeMillis() - this.f71609f) * 1000) / 190, 1000L), 0L) / 1000.0f));
                this.f71610g = iRound;
                PullToRefreshBase.this.setHeaderScroll(iRound);
            }
            if (!this.f71608e || this.f71605b == this.f71610g) {
                return;
            }
            this.f71607d.postDelayed(this, 16L);
        }
    }

    public PullToRefreshBase(Context context) {
        super(context);
        this.f71592i = false;
        this.f71593k = 0;
        this.f71594o = 1;
        this.f71596q = true;
        this.f71598s = true;
        this.f71602y = new Handler();
        c(context, null);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setOrientation(1);
        this.f71588d = ViewConfiguration.getTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.PullToRefresh);
        int i11 = r.PullToRefresh_tp_mode;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f71594o = typedArrayObtainStyledAttributes.getInteger(i11, 1);
        }
        T t11 = (T) b(context, attributeSet);
        this.f71597r = t11;
        a(context, t11);
        this.f71585a = "Pull down to refresh";
        this.f71586b = "Loading";
        this.f71587c = "Release to refresh";
        int i12 = this.f71594o;
        if (i12 == 1 || i12 == 3) {
            LoadingLayout loadingLayout = new LoadingLayout(context, 1, this.f71587c, this.f71585a, this.f71586b);
            this.f71599v = loadingLayout;
            addView(loadingLayout, 0, new LinearLayout.LayoutParams(-1, -2));
            h(this.f71599v);
            this.f71601x = this.f71599v.getMeasuredHeight();
        }
        int i13 = this.f71594o;
        if (i13 == 2 || i13 == 3) {
            LoadingLayout loadingLayout2 = new LoadingLayout(context, 2, this.f71587c, this.f71585a, this.f71586b);
            this.f71600w = loadingLayout2;
            addView(loadingLayout2, new LinearLayout.LayoutParams(-1, -2));
            h(this.f71600w);
            this.f71601x = this.f71600w.getMeasuredHeight();
        }
        int i14 = r.PullToRefresh_headerTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            int color = typedArrayObtainStyledAttributes.getColor(i14, ViewCompat.MEASURED_STATE_MASK);
            LoadingLayout loadingLayout3 = this.f71599v;
            if (loadingLayout3 != null) {
                loadingLayout3.setTextColor(color);
            }
            LoadingLayout loadingLayout4 = this.f71600w;
            if (loadingLayout4 != null) {
                loadingLayout4.setTextColor(color);
            }
        }
        int i15 = r.PullToRefresh_tp_headerBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(i15, -1));
        }
        int i16 = r.PullToRefresh_adapterViewBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            this.f71597r.setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(i16, -1));
        }
        typedArrayObtainStyledAttributes.recycle();
        int i17 = this.f71594o;
        if (i17 == 2) {
            setPadding(0, 0, 0, -this.f71601x);
        } else if (i17 != 3) {
            setPadding(0, -this.f71601x, 0, 0);
        } else {
            int i18 = this.f71601x;
            setPadding(0, -i18, 0, -i18);
        }
        int i19 = this.f71594o;
        if (i19 != 3) {
            this.f71595p = i19;
        }
    }

    private boolean d() {
        int i11 = this.f71594o;
        if (i11 == 1) {
            return e();
        }
        if (i11 == 2) {
            return f();
        }
        if (i11 != 3) {
            return false;
        }
        return f() || e();
    }

    private void h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        view.measure(childMeasureSpec, i11 > 0 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    private boolean i() {
        int scrollY = getScrollY();
        int iRound = this.f71595p != 2 ? Math.round(Math.min(this.f71589e - this.f71591g, 0.0f) / 2.0f) : Math.round(Math.max(this.f71589e - this.f71591g, 0.0f) / 2.0f);
        setHeaderScroll(iRound);
        if (iRound != 0) {
            if (this.f71593k == 0 && this.f71601x < Math.abs(iRound)) {
                this.f71593k = 1;
                int i11 = this.f71595p;
                if (i11 == 1) {
                    this.f71599v.c();
                } else if (i11 == 2) {
                    this.f71600w.c();
                }
                return true;
            }
            if (this.f71593k == 1 && this.f71601x >= Math.abs(iRound)) {
                this.f71593k = 0;
                int i12 = this.f71595p;
                if (i12 == 1) {
                    this.f71599v.a();
                } else if (i12 == 2) {
                    this.f71600w.a();
                }
                return true;
            }
        }
        return scrollY != iRound;
    }

    protected void a(Context context, T t11) {
        addView(t11, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    protected abstract T b(Context context, AttributeSet attributeSet);

    protected abstract boolean e();

    protected abstract boolean f();

    public final boolean g() {
        int i11 = this.f71593k;
        return i11 == 2 || i11 == 3;
    }

    public final T getAdapterView() {
        return this.f71597r;
    }

    protected final int getCurrentMode() {
        return this.f71595p;
    }

    protected final LoadingLayout getFooterLayout() {
        return this.f71600w;
    }

    protected final int getHeaderHeight() {
        return this.f71601x;
    }

    protected final LoadingLayout getHeaderLayout() {
        return this.f71599v;
    }

    protected final int getMode() {
        return this.f71594o;
    }

    public final T getRefreshableView() {
        return this.f71597r;
    }

    protected final void j(int i11) {
        PullToRefreshBase<T>.c cVar = this.f71603z;
        if (cVar != null) {
            cVar.a();
        }
        if (getScrollY() != i11) {
            PullToRefreshBase<T>.c cVar2 = new c(this.f71602y, getScrollY(), i11);
            this.f71603z = cVar2;
            this.f71602y.post(cVar2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f71598s) {
            return false;
        }
        if (g() && this.f71596q) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f71592i = false;
            return false;
        }
        if (action != 0 && this.f71592i) {
            return true;
        }
        if (action != 0) {
            if (action == 2 && d()) {
                float y11 = motionEvent.getY();
                float f11 = y11 - this.f71591g;
                float fAbs = Math.abs(f11);
                float fAbs2 = Math.abs(motionEvent.getX() - this.f71590f);
                if (fAbs > this.f71588d && fAbs > fAbs2) {
                    int i11 = this.f71594o;
                    if ((i11 == 1 || i11 == 3) && f11 >= 1.0E-4f && e()) {
                        this.f71591g = y11;
                        this.f71592i = true;
                        if (this.f71594o == 3) {
                            this.f71595p = 1;
                        }
                    } else {
                        int i12 = this.f71594o;
                        if ((i12 == 2 || i12 == 3) && f11 <= 1.0E-4f && f()) {
                            this.f71591g = y11;
                            this.f71592i = true;
                            if (this.f71594o == 3) {
                                this.f71595p = 2;
                            }
                        }
                    }
                }
            }
        } else if (d()) {
            float y12 = motionEvent.getY();
            this.f71589e = y12;
            this.f71591g = y12;
            this.f71590f = motionEvent.getX();
            this.f71592i = false;
        }
        return this.f71592i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.f71598s
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r4.g()
            r2 = 1
            if (r0 == 0) goto L12
            boolean r0 = r4.f71596q
            if (r0 == 0) goto L12
            return r2
        L12:
            int r0 = r5.getAction()
            if (r0 != 0) goto L1f
            int r0 = r5.getEdgeFlags()
            if (r0 == 0) goto L1f
            return r1
        L1f:
            int r0 = r5.getAction()
            if (r0 == 0) goto L48
            if (r0 == r2) goto L3c
            r3 = 2
            if (r0 == r3) goto L2e
            r5 = 3
            if (r0 == r5) goto L3c
            goto L57
        L2e:
            boolean r0 = r4.f71592i
            if (r0 == 0) goto L57
            float r5 = r5.getY()
            r4.f71591g = r5
            r4.i()
            return r2
        L3c:
            boolean r5 = r4.f71592i
            if (r5 == 0) goto L57
            r4.f71592i = r1
            int r5 = r4.f71593k
            r4.j(r1)
            return r2
        L48:
            boolean r0 = r4.d()
            if (r0 == 0) goto L57
            float r5 = r5.getY()
            r4.f71589e = r5
            r4.f71591g = r5
            return r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.pulltorefresh.PullToRefreshBase.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setActivity(Activity activity) {
        this.A = activity;
    }

    public final void setDisableScrollingWhileRefreshing(boolean z11) {
        this.f71596q = z11;
    }

    protected final void setHeaderScroll(int i11) {
        scrollTo(0, i11);
    }

    @Override // android.view.View
    public void setLongClickable(boolean z11) {
        getRefreshableView().setLongClickable(z11);
    }

    public void setPullLabel(String str) {
        LoadingLayout loadingLayout = this.f71599v;
        if (loadingLayout != null) {
            loadingLayout.setPullLabel(str);
        }
        LoadingLayout loadingLayout2 = this.f71600w;
        if (loadingLayout2 != null) {
            loadingLayout2.setPullLabel(str);
        }
    }

    public final void setPullToRefreshEnabled(boolean z11) {
        this.f71598s = z11;
    }

    public final void setRefreshing() {
        setRefreshing(true);
    }

    protected void setRefreshingInternal(boolean z11) {
        this.f71593k = 2;
        LoadingLayout loadingLayout = this.f71599v;
        if (loadingLayout != null) {
            loadingLayout.b();
        }
        LoadingLayout loadingLayout2 = this.f71600w;
        if (loadingLayout2 != null) {
            loadingLayout2.b();
        }
        if (z11) {
            j(this.f71595p == 1 ? -this.f71601x : this.f71601x);
        }
    }

    public void setRefreshingLabel(String str) {
        LoadingLayout loadingLayout = this.f71599v;
        if (loadingLayout != null) {
            loadingLayout.setRefreshingLabel(str);
        }
        LoadingLayout loadingLayout2 = this.f71600w;
        if (loadingLayout2 != null) {
            loadingLayout2.setRefreshingLabel(str);
        }
    }

    public void setReleaseLabel(String str) {
        LoadingLayout loadingLayout = this.f71599v;
        if (loadingLayout != null) {
            loadingLayout.setReleaseLabel(str);
        }
        LoadingLayout loadingLayout2 = this.f71600w;
        if (loadingLayout2 != null) {
            loadingLayout2.setReleaseLabel(str);
        }
    }

    public final void setRefreshing(boolean z11) {
        if (g()) {
            return;
        }
        setRefreshingInternal(z11);
        this.f71593k = 3;
    }

    public PullToRefreshBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f71592i = false;
        this.f71593k = 0;
        this.f71594o = 1;
        this.f71596q = true;
        this.f71598s = true;
        this.f71602y = new Handler();
        c(context, attributeSet);
    }

    public final void setOnRefreshListener(b bVar) {
    }
}
