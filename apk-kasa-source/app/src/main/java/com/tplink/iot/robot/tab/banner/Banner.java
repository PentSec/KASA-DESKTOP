package com.tplink.iot.robot.tab.banner;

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
import com.tplink.iot.robot.tab.banner.adapter.BannerAdapter;
import com.tplink.iot.robot.tab.banner.utils.BannerLifecycleObserver;
import com.tplink.iot.robot.tab.banner.utils.ScrollSpeedManger;
import java.lang.ref.WeakReference;
import nu.b;

/* JADX INFO: loaded from: classes5.dex */
public class Banner<T, BA extends BannerAdapter> extends FrameLayout implements BannerLifecycleObserver {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f48762y1 = "Banner";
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
    private ViewPager2 f48763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f48764b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f48765b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private pu.b f48766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BA f48767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.iot.robot.tab.banner.indicator.a f48768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CompositePageTransformer f48769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Banner<T, BA>.c f48770g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f48771i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f48772i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f48773k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f48774o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f48775p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f48776p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Paint f48777p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f48778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f48779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f48780s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f48781v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Paint f48782v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f48783w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f48784x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final RecyclerView.AdapterDataObserver f48785x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f48786y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f48787z;

    class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            if (Banner.this.getItemCount() <= 1) {
                Banner.this.N();
            } else {
                Banner.this.M();
            }
            Banner.this.C();
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<Banner> f48789a;

        b(Banner banner) {
            this.f48789a = new WeakReference<>(banner);
        }

        @Override // java.lang.Runnable
        public void run() {
            int itemCount;
            Banner banner = this.f48789a.get();
            if (banner == null || !banner.f48773k || (itemCount = banner.getItemCount()) == 0) {
                return;
            }
            banner.t((banner.getCurrentItem() + 1) % itemCount);
            banner.postDelayed(banner.f48764b, banner.f48774o);
        }
    }

    class c extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f48790a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f48791b;

        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i11) {
            if (i11 == 1 || i11 == 2) {
                this.f48791b = true;
            } else if (i11 == 0) {
                this.f48791b = false;
                if (this.f48790a != -1 && Banner.this.f48771i) {
                    int i12 = this.f48790a;
                    if (i12 == 0) {
                        Banner banner = Banner.this;
                        banner.u(banner.getRealCount(), false);
                    } else if (i12 == Banner.this.getItemCount() - 1) {
                        Banner.this.u(1, false);
                    }
                }
            }
            if (Banner.this.f48766c != null) {
                Banner.this.f48766c.onPageScrollStateChanged(i11);
            }
            if (Banner.this.f48768e != null) {
                Banner.this.f48768e.onPageScrollStateChanged(i11);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i11, float f11, int i12) {
            int iB = qu.a.b(Banner.this.q(), i11, Banner.this.getRealCount());
            if (Banner.this.f48766c != null) {
                Banner.this.f48766c.onPageScrolled(iB, f11, i12);
            }
            if (Banner.this.f48768e != null) {
                Banner.this.f48768e.onPageScrolled(iB, f11, i12);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            if (this.f48791b) {
                this.f48790a = i11;
                int iB = qu.a.b(Banner.this.q(), i11, Banner.this.getRealCount());
                if (Banner.this.f48766c != null) {
                    Banner.this.f48766c.onPageSelected(iB);
                }
                if (Banner.this.f48768e != null) {
                    Banner.this.f48768e.onPageSelected(iB);
                }
            }
        }
    }

    public Banner(Context context) {
        this(context, null);
    }

    private void H() {
        if (!q()) {
            p(false);
        }
        L(q() ? 1 : 0);
    }

    private void K(int i11, int i12) {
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
        path.moveTo(0.0f, f11 - this.f48779r);
        path.lineTo(0.0f, f11);
        path.lineTo(this.f48779r, f11);
        float f12 = this.f48779r;
        path.arcTo(new RectF(0.0f, f11 - (f12 * 2.0f), f12 * 2.0f, f11), 90.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.f48777p1);
    }

    private void i(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        Path path = new Path();
        float f11 = width;
        float f12 = height;
        path.moveTo(f11 - this.f48779r, f12);
        path.lineTo(f11, f12);
        path.lineTo(f11, f12 - this.f48779r);
        float f13 = this.f48779r;
        path.arcTo(new RectF(f11 - (f13 * 2.0f), f12 - (f13 * 2.0f), f11, f12), 0.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.f48777p1);
    }

    private void j(Canvas canvas) {
        Path path = new Path();
        path.moveTo(0.0f, this.f48779r);
        path.lineTo(0.0f, 0.0f);
        path.lineTo(this.f48779r, 0.0f);
        float f11 = this.f48779r;
        path.arcTo(new RectF(0.0f, 0.0f, f11 * 2.0f, f11 * 2.0f), -90.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.f48777p1);
    }

    private void k(Canvas canvas) {
        int width = getWidth();
        Path path = new Path();
        float f11 = width;
        path.moveTo(f11 - this.f48779r, 0.0f);
        path.lineTo(f11, 0.0f);
        path.lineTo(f11, this.f48779r);
        float f12 = this.f48779r;
        path.arcTo(new RectF(f11 - (f12 * 2.0f), 0.0f, f11, f12 * 2.0f), 0.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.f48777p1);
    }

    private void l(Context context) {
        this.Q = ViewConfiguration.get(context).getScaledTouchSlop() / 2;
        this.f48769f = new CompositePageTransformer();
        this.f48770g = new c();
        this.f48764b = new b(this);
        ViewPager2 viewPager2 = new ViewPager2(context);
        this.f48763a = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f48763a.setOffscreenPageLimit(1);
        this.f48763a.registerOnPageChangeCallback(this.f48770g);
        this.f48763a.setPageTransformer(this.f48769f);
        ScrollSpeedManger.l(this);
        addView(this.f48763a);
        Paint paint = new Paint();
        this.f48777p1 = paint;
        paint.setColor(-1);
        this.f48777p1.setAntiAlias(true);
        this.f48777p1.setStyle(Paint.Style.FILL);
        this.f48777p1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.f48782v1 = paint2;
        paint2.setXfermode(null);
    }

    private void m() {
        if (this.f48768e == null || getAdapter() == null) {
            return;
        }
        if (this.f48768e.getIndicatorConfig().j()) {
            r();
            addView(this.f48768e.getIndicatorView());
        }
        n();
        C();
    }

    private void n() {
        int i11 = this.A;
        if (i11 != 0) {
            z(new b.a(i11));
        } else {
            int i12 = this.B;
            if (i12 != 0 || this.H != 0 || this.I != 0 || this.L != 0) {
                z(new b.a(i12, this.H, this.I, this.L));
            }
        }
        int i13 = this.f48787z;
        if (i13 > 0) {
            G(i13);
        }
        int i14 = this.f48786y;
        if (i14 != 1) {
            w(i14);
        }
        int i15 = this.f48780s;
        if (i15 > 0) {
            B(i15);
        }
        int i16 = this.f48781v;
        if (i16 > 0) {
            F(i16);
        }
        int i17 = this.M;
        if (i17 > 0) {
            y(i17);
        }
        int i18 = this.P;
        if (i18 > 0) {
            D(i18);
        }
        A(this.f48783w);
        E(this.f48784x);
    }

    private void o(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.Banner);
        this.f48779r = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, 0);
        this.f48774o = typedArrayObtainStyledAttributes.getInt(15, 3000);
        this.f48773k = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.f48771i = typedArrayObtainStyledAttributes.getBoolean(14, true);
        this.f48780s = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, nu.a.f83641b);
        this.f48781v = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, nu.a.f83642c);
        this.f48783w = typedArrayObtainStyledAttributes.getColor(8, 857548073);
        this.f48784x = typedArrayObtainStyledAttributes.getColor(11, nu.a.f83640a);
        this.f48786y = typedArrayObtainStyledAttributes.getInt(1, 1);
        this.f48787z = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, nu.a.f83645f);
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, nu.a.f83646g);
        J(typedArrayObtainStyledAttributes.getInt(16, 0));
        H();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setRecyclerViewPadding(int i11) {
        K(i11, i11);
    }

    public Banner A(@ColorInt int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().r(i11);
        }
        return this;
    }

    public Banner B(int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().s(i11);
        }
        return this;
    }

    public Banner C() {
        if (this.f48768e != null) {
            this.f48768e.a(getRealCount(), qu.a.b(q(), getCurrentItem(), getRealCount()));
        }
        return this;
    }

    public Banner<T, BA> D(int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().t(i11);
        }
        return this;
    }

    public Banner E(@ColorInt int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().u(i11);
        }
        return this;
    }

    public Banner F(int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().v(i11);
        }
        return this;
    }

    public Banner G(int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().p(i11);
        }
        return this;
    }

    public Banner I(long j11) {
        this.f48774o = j11;
        return this;
    }

    public Banner J(int i11) {
        getViewPager2().setOrientation(i11);
        return this;
    }

    public Banner L(int i11) {
        this.f48778q = i11;
        return this;
    }

    public Banner M() {
        if (this.f48773k) {
            N();
            postDelayed(this.f48764b, this.f48774o);
        }
        return this;
    }

    public Banner N() {
        if (this.f48773k) {
            removeCallbacks(this.f48764b);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f48779r <= 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), this.f48782v1, 31);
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
            M();
        } else if (actionMasked == 0) {
            N();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void g() {
        if (getViewPager2() != null && this.f48770g != null) {
            getViewPager2().unregisterOnPageChangeCallback(this.f48770g);
            this.f48770g = null;
        }
        N();
    }

    public BA getAdapter() {
        if (this.f48767d == null) {
            Log.e(f48762y1, "你还没有调用 setAdapter() 方法");
        }
        return this.f48767d;
    }

    public int getCurrentItem() {
        return getViewPager2().getCurrentItem();
    }

    public com.tplink.iot.robot.tab.banner.indicator.a getIndicator() {
        if (this.f48768e == null) {
            Log.e(f48762y1, "Banner setAdapter() 参数不能为空");
        }
        return this.f48768e;
    }

    public nu.b getIndicatorConfig() {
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
        return this.f48775p;
    }

    public ViewPager2 getViewPager2() {
        return this.f48763a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override // com.tplink.iot.robot.tab.banner.utils.BannerLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        N();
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
            boolean r0 = r5.f48772i1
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
            float r4 = r5.f48776p0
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
            r5.f48765b1 = r1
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
            r5.f48765b1 = r1
        L60:
            android.view.ViewParent r0 = r5.getParent()
            boolean r1 = r5.f48765b1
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
            r5.f48776p0 = r0
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L85:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L8a:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.tab.banner.Banner.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tplink.iot.robot.tab.banner.utils.BannerLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        M();
    }

    @Override // com.tplink.iot.robot.tab.banner.utils.BannerLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        N();
    }

    public Banner p(boolean z11) {
        this.f48773k = z11;
        return this;
    }

    public boolean q() {
        return this.f48771i;
    }

    public Banner r() {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            removeView(aVar.getIndicatorView());
        }
        return this;
    }

    public Banner s(BA ba2) {
        if (ba2 == null) {
            throw new NullPointerException("Banner setAdapter() 参数不能为空");
        }
        this.f48767d = ba2;
        if (!q()) {
            this.f48767d.r(0);
        }
        this.f48767d.registerAdapterDataObserver(this.f48785x1);
        this.f48763a.setAdapter(ba2);
        u(this.f48778q, false);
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

    public Banner v(com.tplink.iot.robot.tab.banner.indicator.a aVar, boolean z11) {
        r();
        aVar.getIndicatorConfig().k(z11);
        this.f48768e = aVar;
        m();
        return this;
    }

    public Banner w(int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null && aVar.getIndicatorConfig().j()) {
            this.f48768e.getIndicatorConfig().m(i11);
            this.f48768e.getIndicatorView().postInvalidate();
        }
        return this;
    }

    public Banner<T, BA> y(int i11) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar = this.f48768e;
        if (aVar != null) {
            aVar.getIndicatorConfig().n(i11);
        }
        return this;
    }

    public Banner z(b.a aVar) {
        com.tplink.iot.robot.tab.banner.indicator.a aVar2 = this.f48768e;
        if (aVar2 != null && aVar2.getIndicatorConfig().j()) {
            this.f48768e.getIndicatorConfig().q(aVar);
            this.f48768e.getIndicatorView().requestLayout();
        }
        return this;
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f48771i = true;
        this.f48773k = true;
        this.f48774o = 3000L;
        this.f48775p = 600;
        this.f48778q = 1;
        this.f48779r = 0.0f;
        this.f48780s = nu.a.f83641b;
        this.f48781v = nu.a.f83642c;
        this.f48783w = 857548073;
        this.f48784x = nu.a.f83640a;
        this.f48786y = 1;
        this.M = nu.a.f83645f;
        this.P = nu.a.f83646g;
        this.f48772i1 = true;
        this.f48785x1 = new a();
        l(context);
        o(context, attributeSet);
    }
}
