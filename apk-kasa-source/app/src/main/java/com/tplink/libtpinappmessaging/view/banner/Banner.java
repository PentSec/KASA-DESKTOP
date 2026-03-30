package com.tplink.libtpinappmessaging.view.banner;

import a70.e;
import a70.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.libtpinappmessaging.view.banner.adapter.BannerAdapter;
import com.tplink.libtpinappmessaging.view.banner.utils.BannerLifecycleObserver;
import com.tplink.libtpinappmessaging.view.banner.utils.ScrollSpeedManger;
import java.lang.ref.WeakReference;
import o70.b;

/* JADX INFO: loaded from: classes6.dex */
public class Banner<T, BA extends BannerAdapter> extends FrameLayout implements BannerLifecycleObserver {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f69768y1 = "Banner";
    private int A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int P;
    private int Q;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager2 f69769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f69770b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f69771b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q70.c f69772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BA f69773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.libtpinappmessaging.view.banner.indicator.a f69774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CompositePageTransformer f69775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Banner<T, BA>.c f69776g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f69777i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f69778i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f69779k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f69780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f69781p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f69782p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Paint f69783p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f69784q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f69785r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f69786s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f69787v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Paint f69788v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f69789w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69790x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final RecyclerView.AdapterDataObserver f69791x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f69792y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f69793z;

    class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            if (Banner.this.getItemCount() <= 1) {
                Banner.this.O();
            } else {
                Banner.this.N();
            }
            Banner.this.D();
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<Banner> f69795a;

        b(Banner banner) {
            this.f69795a = new WeakReference<>(banner);
        }

        @Override // java.lang.Runnable
        public void run() {
            int itemCount;
            Banner banner = this.f69795a.get();
            if (banner == null || !banner.f69779k || (itemCount = banner.getItemCount()) == 0) {
                return;
            }
            banner.t((banner.getCurrentItem() + 1) % itemCount);
            banner.postDelayed(banner.f69770b, banner.f69780o);
        }
    }

    class c extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f69796a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f69797b;

        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i11) {
            if (i11 == 1 || i11 == 2) {
                this.f69797b = true;
            } else if (i11 == 0) {
                this.f69797b = false;
                if (this.f69796a != -1 && Banner.this.f69777i) {
                    int i12 = this.f69796a;
                    if (i12 == 0) {
                        Banner banner = Banner.this;
                        banner.u(banner.getRealCount(), false);
                    } else if (i12 == Banner.this.getItemCount() - 1) {
                        Banner.this.u(1, false);
                    }
                }
            }
            if (Banner.this.f69772c != null) {
                Banner.this.f69772c.onPageScrollStateChanged(i11);
            }
            if (Banner.this.f69774e != null) {
                Banner.this.f69774e.onPageScrollStateChanged(i11);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i11, float f11, int i12) {
            int iB = r70.a.b(Banner.this.q(), i11, Banner.this.getRealCount());
            if (Banner.this.f69772c != null) {
                Banner.this.f69772c.onPageScrolled(iB, f11, i12);
            }
            if (Banner.this.f69774e != null) {
                Banner.this.f69774e.onPageScrolled(iB, f11, i12);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            if (this.f69797b) {
                this.f69796a = i11;
                int iB = r70.a.b(Banner.this.q(), i11, Banner.this.getRealCount());
                if (Banner.this.f69772c != null) {
                    Banner.this.f69772c.onPageSelected(iB);
                }
                if (Banner.this.f69774e != null) {
                    Banner.this.f69774e.onPageSelected(iB);
                }
            }
        }
    }

    public Banner(Context context) {
        this(context, null);
    }

    private void I() {
        if (!q()) {
            p(false);
        }
        M(q() ? 1 : 0);
    }

    private void L(int i11, int i12) {
        RecyclerView recyclerView = (RecyclerView) getViewPager2().getChildAt(0);
        if (getViewPager2().getOrientation() == 1) {
            recyclerView.setPadding(0, i11, 0, i12);
        } else {
            recyclerView.setPadding(i11, 0, i12, 0);
        }
        recyclerView.setClipToPadding(false);
    }

    private void h(Canvas canvas) {
        int height = getHeight();
        Path path = new Path();
        float f11 = height;
        path.moveTo(0.0f, f11 - this.f69785r);
        path.lineTo(0.0f, f11);
        path.lineTo(this.f69785r, f11);
        float f12 = this.f69785r;
        path.arcTo(new RectF(0.0f, f11 - (f12 * 2.0f), f12 * 2.0f, f11), 90.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.f69783p1);
    }

    private void i(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        Path path = new Path();
        float f11 = width;
        float f12 = height;
        path.moveTo(f11 - this.f69785r, f12);
        path.lineTo(f11, f12);
        path.lineTo(f11, f12 - this.f69785r);
        float f13 = this.f69785r;
        path.arcTo(new RectF(f11 - (f13 * 2.0f), f12 - (f13 * 2.0f), f11, f12), 0.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.f69783p1);
    }

    private void j(Canvas canvas) {
        Path path = new Path();
        path.moveTo(0.0f, this.f69785r);
        path.lineTo(0.0f, 0.0f);
        path.lineTo(this.f69785r, 0.0f);
        float f11 = this.f69785r;
        path.arcTo(new RectF(0.0f, 0.0f, f11 * 2.0f, f11 * 2.0f), -90.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.f69783p1);
    }

    private void k(Canvas canvas) {
        int width = getWidth();
        Path path = new Path();
        float f11 = width;
        path.moveTo(f11 - this.f69785r, 0.0f);
        path.lineTo(f11, 0.0f);
        path.lineTo(f11, this.f69785r);
        float f12 = this.f69785r;
        path.arcTo(new RectF(f11 - (f12 * 2.0f), 0.0f, f11, f12 * 2.0f), 0.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.f69783p1);
    }

    private void l(Context context) {
        this.Q = ViewConfiguration.get(context).getScaledTouchSlop() / 2;
        this.f69775f = new CompositePageTransformer();
        this.f69776g = new c();
        this.f69770b = new b(this);
        ViewPager2 viewPager2 = new ViewPager2(context);
        this.f69769a = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f69769a.setOffscreenPageLimit(1);
        this.f69769a.registerOnPageChangeCallback(this.f69776g);
        this.f69769a.setPageTransformer(this.f69775f);
        ScrollSpeedManger.l(this);
        addView(this.f69769a);
        Paint paint = new Paint();
        this.f69783p1 = paint;
        paint.setColor(-1);
        this.f69783p1.setAntiAlias(true);
        this.f69783p1.setStyle(Paint.Style.FILL);
        this.f69783p1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.f69788v1 = paint2;
        paint2.setXfermode(null);
    }

    private void m() {
        if (this.f69774e == null || getAdapter() == null) {
            return;
        }
        if (this.f69774e.getIndicatorConfig().j()) {
            r();
            addView(this.f69774e.getIndicatorView());
        }
        n();
        D();
    }

    private void n() {
        int i11 = this.A;
        if (i11 != 0) {
            A(new b.a(i11));
        } else {
            int i12 = this.B;
            if (i12 != 0 || this.H != 0 || this.I != 0 || this.L != 0) {
                A(new b.a(i12, this.H, this.I, this.L));
            }
        }
        int i13 = this.f69793z;
        if (i13 > 0) {
            H(i13);
        }
        int i14 = this.f69792y;
        if (i14 != 1) {
            y(i14);
        }
        int i15 = this.f69786s;
        if (i15 > 0) {
            C(i15);
        }
        int i16 = this.f69787v;
        if (i16 > 0) {
            G(i16);
        }
        int i17 = this.M;
        if (i17 > 0) {
            z(i17);
        }
        int i18 = this.P;
        if (i18 > 0) {
            E(i18);
        }
        B(this.f69789w);
        F(this.f69790x);
    }

    private void o(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.Banner);
        this.f69785r = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_radius, 0);
        this.f69780o = typedArrayObtainStyledAttributes.getInt(g.Banner_banner_loop_time, 3000);
        this.f69779k = typedArrayObtainStyledAttributes.getBoolean(g.Banner_banner_auto_loop, true);
        this.f69777i = typedArrayObtainStyledAttributes.getBoolean(g.Banner_banner_infinite_loop, true);
        this.f69786s = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_normal_width, o70.a.f83961a);
        this.f69787v = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_selected_width, o70.a.f83962b);
        this.f69789w = typedArrayObtainStyledAttributes.getColor(g.Banner_banner_indicator_normal_color, -1996488705);
        this.f69790x = typedArrayObtainStyledAttributes.getColor(g.Banner_banner_indicator_selected_color, -2013265920);
        this.f69792y = typedArrayObtainStyledAttributes.getInt(g.Banner_banner_indicator_gravity, 1);
        this.f69793z = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_space, 0);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_margin, 0);
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_marginLeft, 0);
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_marginTop, 0);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_marginRight, 0);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_marginBottom, 0);
        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_height, o70.a.f83965e);
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Banner_banner_indicator_radius, o70.a.f83966f);
        K(typedArrayObtainStyledAttributes.getInt(g.Banner_banner_orientation, 0));
        I();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setRecyclerViewPadding(int i11) {
        L(i11, i11);
    }

    public Banner A(b.a aVar) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar2 = this.f69774e;
        if (aVar2 != null && aVar2.getIndicatorConfig().j()) {
            this.f69774e.getIndicatorConfig().q(aVar);
            this.f69774e.getIndicatorView().requestLayout();
        }
        return this;
    }

    public Banner B(@ColorInt int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().r(i11);
        }
        return this;
    }

    public Banner C(int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().s(i11);
        }
        return this;
    }

    public Banner D() {
        if (this.f69774e != null) {
            this.f69774e.a(getRealCount(), r70.a.b(q(), getCurrentItem(), getRealCount()));
        }
        return this;
    }

    public Banner<T, BA> E(int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().t(i11);
        }
        return this;
    }

    public Banner F(@ColorInt int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().u(i11);
        }
        return this;
    }

    public Banner G(int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().v(i11);
        }
        return this;
    }

    public Banner H(int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().p(i11);
        }
        return this;
    }

    public Banner J(long j11) {
        this.f69780o = j11;
        return this;
    }

    public Banner K(int i11) {
        getViewPager2().setOrientation(i11);
        return this;
    }

    public Banner M(int i11) {
        this.f69784q = i11;
        return this;
    }

    public Banner N() {
        if (this.f69779k) {
            O();
            postDelayed(this.f69770b, this.f69780o);
        }
        return this;
    }

    public Banner O() {
        if (this.f69779k) {
            removeCallbacks(this.f69770b);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f69785r <= 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), this.f69788v1, 31);
        super.dispatchDraw(canvas);
        j(canvas);
        k(canvas);
        h(canvas);
        i(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!getViewPager2().isUserInputEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4) {
            N();
        } else if (actionMasked == 0) {
            O();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void g() {
        if (getViewPager2() != null && this.f69776g != null) {
            getViewPager2().unregisterOnPageChangeCallback(this.f69776g);
            this.f69776g = null;
        }
        O();
    }

    public BA getAdapter() {
        if (this.f69773d == null) {
            Log.e(f69768y1, getContext().getString(e.banner_adapter_use_error));
        }
        return this.f69773d;
    }

    public int getCurrentItem() {
        return getViewPager2().getCurrentItem();
    }

    public com.tplink.libtpinappmessaging.view.banner.indicator.a getIndicator() {
        if (this.f69774e == null) {
            Log.e(f69768y1, getContext().getString(e.indicator_null_error));
        }
        return this.f69774e;
    }

    public o70.b getIndicatorConfig() {
        if (getIndicator() != null) {
            return getIndicator().getIndicatorConfig();
        }
        return null;
    }

    public int getItemCount() {
        if (getAdapter() == null) {
            return 0;
        }
        return getAdapter().getItemCount();
    }

    public int getRealCount() {
        return getAdapter().n();
    }

    public int getScrollTime() {
        return this.f69781p;
    }

    public ViewPager2 getViewPager2() {
        return this.f69769a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        N();
    }

    @Override // com.tplink.libtpinappmessaging.view.banner.utils.BannerLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        O();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r5.getViewPager2()
            boolean r0 = r0.isUserInputEnabled()
            if (r0 == 0) goto L8a
            boolean r0 = r5.f69778i1
            if (r0 != 0) goto L10
            goto L8a
        L10:
            int r0 = r6.getAction()
            r1 = 1
            if (r0 == 0) goto L72
            r2 = 0
            if (r0 == r1) goto L6a
            r3 = 2
            if (r0 == r3) goto L21
            r1 = 3
            if (r0 == r1) goto L6a
            goto L85
        L21:
            float r0 = r6.getX()
            float r3 = r6.getY()
            float r4 = r5.W
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)
            float r4 = r5.f69782p0
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            androidx.viewpager2.widget.ViewPager2 r4 = r5.getViewPager2()
            int r4 = r4.getOrientation()
            if (r4 != 0) goto L51
            int r4 = r5.Q
            float r4 = (float) r4
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L4d
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L4d
            goto L4e
        L4d:
            r1 = r2
        L4e:
            r5.f69771b1 = r1
            goto L60
        L51:
            int r4 = r5.Q
            float r4 = (float) r4
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L5d
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5d
            goto L5e
        L5d:
            r1 = r2
        L5e:
            r5.f69771b1 = r1
        L60:
            android.view.ViewParent r0 = r5.getParent()
            boolean r1 = r5.f69771b1
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L85
        L6a:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L85
        L72:
            float r0 = r6.getX()
            r5.W = r0
            float r0 = r6.getY()
            r5.f69782p0 = r0
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L85:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L8a:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.banner.Banner.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tplink.libtpinappmessaging.view.banner.utils.BannerLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        N();
    }

    @Override // com.tplink.libtpinappmessaging.view.banner.utils.BannerLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        O();
    }

    public Banner p(boolean z11) {
        this.f69779k = z11;
        return this;
    }

    public boolean q() {
        return this.f69777i;
    }

    public Banner r() {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            removeView(aVar.getIndicatorView());
        }
        return this;
    }

    public Banner s(BA ba2) {
        if (ba2 == null) {
            throw new NullPointerException(getContext().getString(e.banner_adapter_null_error));
        }
        this.f69773d = ba2;
        if (!q()) {
            this.f69773d.r(0);
        }
        this.f69773d.registerAdapterDataObserver(this.f69791x1);
        this.f69769a.setAdapter(ba2);
        u(this.f69784q, false);
        m();
        return this;
    }

    public Banner t(int i11) {
        return u(i11, true);
    }

    public Banner u(int i11, boolean z11) {
        getViewPager2().setCurrentItem(i11, z11);
        return this;
    }

    public Banner v(com.tplink.libtpinappmessaging.view.banner.indicator.a aVar) {
        return w(aVar, true);
    }

    public Banner w(com.tplink.libtpinappmessaging.view.banner.indicator.a aVar, boolean z11) {
        r();
        aVar.getIndicatorConfig().k(z11);
        this.f69774e = aVar;
        m();
        return this;
    }

    public Banner y(int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null && aVar.getIndicatorConfig().j()) {
            this.f69774e.getIndicatorConfig().m(i11);
            this.f69774e.getIndicatorView().postInvalidate();
        }
        return this;
    }

    public Banner<T, BA> z(int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f69774e;
        if (aVar != null) {
            aVar.getIndicatorConfig().n(i11);
        }
        return this;
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69777i = true;
        this.f69779k = true;
        this.f69780o = 3000L;
        this.f69781p = 600;
        this.f69784q = 1;
        this.f69785r = 0.0f;
        this.f69786s = o70.a.f83961a;
        this.f69787v = o70.a.f83962b;
        this.f69789w = -1996488705;
        this.f69790x = -2013265920;
        this.f69792y = 1;
        this.M = o70.a.f83965e;
        this.P = o70.a.f83966f;
        this.f69778i1 = true;
        this.f69791x1 = new a();
        l(context);
        o(context, attributeSet);
    }
}
