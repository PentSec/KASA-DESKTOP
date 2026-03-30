package com.tplink.libtpcontrols.materialnormalcompat.seekbar;

import a60.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import b60.a;
import b60.f;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.libtpcontrols.e;
import com.tplink.libtpcontrols.m;
import com.tplink.libtpcontrols.n;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class DiscreteSeekBar extends View {

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final boolean f69056x1 = true;
    private boolean A;
    private int B;
    private Rect H;
    private Rect I;
    private z50.a L;
    private a60.a M;
    private float P;
    private int Q;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b60.c f69057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f69058b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f69059b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f69060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f69061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69064g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f69065i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f69066i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f69067k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f69068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f69069p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f69070p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Runnable f69071p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f69072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f69073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Formatter f69074s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f69075v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private a.b f69076v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f69077w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private StringBuilder f69078x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f69079y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t50.b f69080z;

    private static class b extends c {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.seekbar.DiscreteSeekBar.c
        public int a(int i11) {
            return i11;
        }
    }

    public static abstract class c {
        public abstract int a(int i11);

        public String b(int i11) {
            return String.valueOf(i11);
        }

        public boolean c() {
            return false;
        }
    }

    public interface d {
        void a(DiscreteSeekBar discreteSeekBar);

        void b(DiscreteSeekBar discreteSeekBar, int i11, boolean z11);

        void c(DiscreteSeekBar discreteSeekBar);
    }

    public DiscreteSeekBar(Context context) {
        this(context, null);
    }

    private void A() {
        int intrinsicWidth = this.f69057a.getIntrinsicWidth();
        int i11 = this.f69064g;
        int i12 = intrinsicWidth / 2;
        int i13 = this.f69068o;
        int i14 = this.f69067k;
        z((int) ((((i13 - i14) / (this.f69065i - i14)) * ((getWidth() - ((getPaddingRight() + i12) + i11)) - ((getPaddingLeft() + i12) + i11))) + 0.5f));
    }

    private void d() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    private String e(int i11) {
        String str = this.f69075v;
        if (str == null) {
            str = TimeModel.NUMBER_FORMAT;
        }
        Formatter formatter = this.f69074s;
        if (formatter == null || !formatter.locale().equals(Locale.getDefault())) {
            int length = str.length() + String.valueOf(this.f69065i).length();
            StringBuilder sb2 = this.f69078x;
            if (sb2 == null) {
                this.f69078x = new StringBuilder(length);
            } else {
                sb2.ensureCapacity(length);
            }
            this.f69074s = new Formatter(this.f69078x, Locale.getDefault());
        } else {
            this.f69078x.setLength(0);
        }
        return this.f69074s.format(str, Integer.valueOf(i11)).toString();
    }

    private void f() {
        removeCallbacks(this.f69071p1);
        if (isInEditMode()) {
            return;
        }
        this.L.d();
        k(false);
    }

    private int getAnimatedProgress() {
        return g() ? getAnimationTarget() : this.f69068o;
    }

    private int getAnimationTarget() {
        return this.Q;
    }

    private boolean h() {
        return this.A;
    }

    private boolean i() {
        return a60.c.c(getParent());
    }

    private void k(boolean z11) {
        if (z11) {
            n();
        } else {
            m();
        }
    }

    private void l(int i11, boolean z11) {
        d dVar = this.f69079y;
        if (dVar != null) {
            dVar.b(this, i11, z11);
        }
        o(i11);
    }

    private void p(float f11, float f12) {
        DrawableCompat.setHotspot(this.f69061d, f11, f12);
    }

    private void q(int i11, boolean z11) {
        int iMax = Math.max(this.f69067k, Math.min(this.f69065i, i11));
        if (g()) {
            this.M.a();
        }
        if (this.f69068o != iMax) {
            this.f69068o = iMax;
            l(iMax, z11);
            y(iMax);
            A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (isInEditMode()) {
            return;
        }
        this.f69057a.h();
        this.L.m(this, this.f69057a.getBounds());
        k(true);
    }

    private boolean s(MotionEvent motionEvent, boolean z11) {
        Rect rect = this.I;
        this.f69057a.copyBounds(rect);
        int i11 = this.f69064g;
        rect.inset(-i11, -i11);
        boolean zContains = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        this.A = zContains;
        if (!zContains && this.f69073r && !z11) {
            this.A = true;
            this.B = (rect.width() / 2) - this.f69064g;
            u(motionEvent);
            this.f69057a.copyBounds(rect);
            int i12 = this.f69064g;
            rect.inset(-i12, -i12);
        }
        if (this.A) {
            setPressed(true);
            d();
            p(motionEvent.getX(), motionEvent.getY());
            this.B = (int) ((motionEvent.getX() - rect.left) - this.f69064g);
            d dVar = this.f69079y;
            if (dVar != null) {
                dVar.a(this);
            }
        }
        return this.A;
    }

    private void t() {
        d dVar = this.f69079y;
        if (dVar != null) {
            dVar.c(this);
        }
        this.A = false;
        setPressed(false);
    }

    private void u(MotionEvent motionEvent) {
        p(motionEvent.getX(), motionEvent.getY());
        int x11 = (int) motionEvent.getX();
        int iWidth = this.f69057a.getBounds().width() / 2;
        int i11 = this.f69064g;
        int i12 = (x11 - this.B) + iWidth;
        int paddingLeft = getPaddingLeft() + iWidth + i11;
        int width = getWidth() - ((getPaddingRight() + iWidth) + i11);
        if (i12 < paddingLeft) {
            i12 = paddingLeft;
        } else if (i12 > width) {
            i12 = width;
        }
        float f11 = (i12 - paddingLeft) / (width - paddingLeft);
        if (j()) {
            f11 = 1.0f - f11;
        }
        int i13 = this.f69065i;
        q(Math.round((f11 * (i13 - r1)) + this.f69067k), true);
    }

    private void v() {
        int[] drawableState = getDrawableState();
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 : drawableState) {
            if (i11 == 16842908) {
                z11 = true;
            } else if (i11 == 16842919) {
                z12 = true;
            }
        }
        if (isEnabled() && (z11 || z12)) {
            removeCallbacks(this.f69071p1);
            postDelayed(this.f69071p1, 150L);
        } else {
            f();
        }
        this.f69057a.setState(drawableState);
        this.f69058b.setState(drawableState);
        this.f69060c.setState(drawableState);
        this.f69061d.setState(drawableState);
    }

    private void w() {
        int i11 = this.f69065i - this.f69067k;
        int i12 = this.f69069p;
        if (i12 == 0 || i11 / i12 > 20) {
            this.f69069p = Math.max(1, Math.round(i11 / 20.0f));
        }
    }

    private void x(float f11) {
        int iWidth = this.f69057a.getBounds().width() / 2;
        int i11 = this.f69064g;
        int width = (getWidth() - ((getPaddingRight() + iWidth) + i11)) - ((getPaddingLeft() + iWidth) + i11);
        int i12 = this.f69065i;
        int iRound = Math.round(((i12 - r1) * f11) + this.f69067k);
        if (iRound != getProgress()) {
            this.f69068o = iRound;
            l(iRound, true);
            y(iRound);
        }
        z((int) ((f11 * width) + 0.5f));
    }

    private void y(int i11) {
        if (isInEditMode()) {
            return;
        }
        if (this.f69077w.c()) {
            this.L.l(this.f69077w.b(i11));
        } else {
            this.L.l(e(this.f69077w.a(i11)));
        }
    }

    private void z(int i11) {
        int paddingLeft;
        int i12;
        int intrinsicWidth = this.f69057a.getIntrinsicWidth();
        int i13 = intrinsicWidth / 2;
        if (j()) {
            paddingLeft = (getWidth() - getPaddingRight()) - this.f69064g;
            i12 = (paddingLeft - i11) - intrinsicWidth;
        } else {
            paddingLeft = getPaddingLeft() + this.f69064g;
            i12 = i11 + paddingLeft;
        }
        this.f69057a.copyBounds(this.H);
        b60.c cVar = this.f69057a;
        Rect rect = this.H;
        cVar.setBounds(i12, rect.top, intrinsicWidth + i12, rect.bottom);
        if (j()) {
            this.f69060c.getBounds().right = paddingLeft - i13;
            this.f69060c.getBounds().left = i12 + i13;
        } else {
            this.f69060c.getBounds().left = paddingLeft + i13;
            this.f69060c.getBounds().right = i12 + i13;
        }
        Rect rect2 = this.I;
        this.f69057a.copyBounds(rect2);
        if (!isInEditMode()) {
            this.L.i(rect2.centerX());
        }
        Rect rect3 = this.H;
        int i14 = this.f69064g;
        rect3.inset(-i14, -i14);
        int i15 = this.f69064g;
        rect2.inset(-i15, -i15);
        this.H.union(rect2);
        a60.c.e(this.f69061d, rect2.left, rect2.top, rect2.right, rect2.bottom);
        invalidate(this.H);
    }

    void c(int i11) {
        float animationPosition = g() ? getAnimationPosition() : getProgress();
        int i12 = this.f69067k;
        if (i11 < i12 || i11 > (i12 = this.f69065i)) {
            i11 = i12;
        }
        a60.a aVar = this.M;
        if (aVar != null) {
            aVar.a();
        }
        this.Q = i11;
        a60.a aVarB = a60.a.b(animationPosition, i11, new a.InterfaceC0003a() { // from class: com.tplink.libtpcontrols.materialnormalcompat.seekbar.b
            @Override // a60.a.InterfaceC0003a
            public final void a(float f11) {
                this.f69086a.setAnimationPosition(f11);
            }
        });
        this.M = aVarB;
        aVarB.d(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        this.M.e();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        v();
    }

    boolean g() {
        a60.a aVar = this.M;
        return aVar != null && aVar.c();
    }

    float getAnimationPosition() {
        return this.P;
    }

    public int getMax() {
        return this.f69065i;
    }

    public int getMin() {
        return this.f69067k;
    }

    public c getNumericTransformer() {
        return this.f69077w;
    }

    public int getProgress() {
        return this.f69068o;
    }

    public boolean j() {
        return ViewCompat.getLayoutDirection(this) == 1 && this.f69072q;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f69071p1);
        if (isInEditMode()) {
            return;
        }
        this.L.e();
    }

    @Override // android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        if (!f69056x1) {
            this.f69061d.draw(canvas);
        }
        super.onDraw(canvas);
        this.f69058b.draw(canvas);
        this.f69060c.draw(canvas);
        this.f69057a.draw(canvas);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        boolean z11;
        if (isEnabled()) {
            int animatedProgress = getAnimatedProgress();
            if (i11 != 21) {
                if (i11 == 22) {
                    if (animatedProgress < this.f69065i) {
                        c(animatedProgress + this.f69069p);
                    }
                }
                z11 = false;
            } else if (animatedProgress > this.f69067k) {
                c(animatedProgress - this.f69069p);
            }
            z11 = true;
        } else {
            z11 = false;
        }
        return z11 || super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            removeCallbacks(this.f69071p1);
            if (!isInEditMode()) {
                this.L.e();
            }
            v();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(View.MeasureSpec.getSize(i11), this.f69057a.getIntrinsicHeight() + getPaddingTop() + getPaddingBottom() + (this.f69064g * 2));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(CustomState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        CustomState customState = (CustomState) parcelable;
        setMin(customState.f69083c);
        setMax(customState.f69082b);
        q(customState.f69081a, false);
        super.onRestoreInstanceState(customState.getSuperState());
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        CustomState customState = new CustomState(super.onSaveInstanceState());
        customState.f69081a = getProgress();
        customState.f69082b = this.f69065i;
        customState.f69083c = this.f69067k;
        return customState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        int intrinsicWidth = this.f69057a.getIntrinsicWidth();
        int intrinsicHeight = this.f69057a.getIntrinsicHeight();
        int i15 = this.f69064g;
        int i16 = intrinsicWidth / 2;
        int paddingLeft = getPaddingLeft() + i15;
        int paddingRight = getPaddingRight();
        int height = (getHeight() - getPaddingBottom()) - i15;
        this.f69057a.setBounds(paddingLeft, height - intrinsicHeight, intrinsicWidth + paddingLeft, height);
        int iMax = Math.max(this.f69062e / 2, 1);
        int i17 = paddingLeft + i16;
        int i18 = height - i16;
        this.f69058b.setBounds(i17, i18 - iMax, ((getWidth() - i16) - paddingRight) - i15, iMax + i18);
        int iMax2 = Math.max(this.f69063f / 2, 2);
        this.f69060c.setBounds(i17, i18 - iMax2, i17, i18 + iMax2);
        A();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = androidx.core.view.MotionEventCompat.getActionMasked(r5)
            r2 = 1
            if (r0 == 0) goto L49
            if (r0 == r2) goto L3e
            r3 = 2
            if (r0 == r3) goto L18
            r5 = 3
            if (r0 == r5) goto L3e
            goto L66
        L18:
            boolean r0 = r4.h()
            if (r0 == 0) goto L22
            r4.u(r5)
            goto L36
        L22:
            float r0 = r5.getX()
            float r3 = r4.W
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            float r3 = r4.f69070p0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L36
            r4.s(r5, r1)
        L36:
            t50.b r5 = r4.f69080z
            if (r5 == 0) goto L66
            r5.a(r1)
            goto L66
        L3e:
            r4.t()
            t50.b r5 = r4.f69080z
            if (r5 == 0) goto L66
            r5.a(r2)
            goto L66
        L49:
            float r0 = r5.getX()
            r4.W = r0
            boolean r0 = r4.i()
            if (r0 == 0) goto L5b
            boolean r0 = r4.f69066i1
            if (r0 != 0) goto L5b
            r0 = r2
            goto L5c
        L5b:
            r0 = r1
        L5c:
            r4.s(r5, r0)
            t50.b r5 = r4.f69080z
            if (r5 == 0) goto L66
            r5.a(r1)
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.materialnormalcompat.seekbar.DiscreteSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
        super.scheduleDrawable(drawable, runnable, j11);
    }

    void setAnimationPosition(float f11) {
        this.P = f11;
        x((f11 - this.f69067k) / (this.f69065i - r0));
    }

    public void setIndicatorFormatter(@Nullable String str) {
        this.f69075v = str;
        y(this.f69068o);
    }

    public void setMax(int i11) {
        this.f69065i = i11;
        if (i11 < this.f69067k) {
            setMin(i11 - 1);
        }
        w();
        int i12 = this.f69068o;
        int i13 = this.f69067k;
        if (i12 < i13 || i12 > this.f69065i) {
            setProgress(i13);
        }
    }

    public void setMin(int i11) {
        this.f69067k = i11;
        if (i11 > this.f69065i) {
            setMax(i11 + 1);
        }
        w();
        int i12 = this.f69068o;
        int i13 = this.f69067k;
        if (i12 < i13 || i12 > this.f69065i) {
            setProgress(i13);
        }
    }

    public void setNumericTransformer(@Nullable c cVar) {
        if (cVar == null) {
            cVar = new b(null);
        }
        this.f69077w = cVar;
        if (!isInEditMode()) {
            if (this.f69077w.c()) {
                this.L.p(this.f69077w.b(this.f69065i));
            } else {
                this.L.p(e(this.f69077w.a(this.f69065i)));
            }
        }
        y(this.f69068o);
    }

    public void setOnProgressChangeListener(d dVar) {
        this.f69079y = dVar;
    }

    public void setOnTouchCancelListener(t50.b bVar) {
        this.f69080z = bVar;
    }

    public void setProgress(int i11) {
        q(i11, false);
    }

    public void setScrubberColor(int i11) {
        this.f69060c.setColorFilter(i11, PorterDuff.Mode.SRC_ATOP);
    }

    public void setThumbColor(int i11, int i12) {
        this.f69057a.c(ColorStateList.valueOf(i11));
        this.L.j(i11, i12);
    }

    public void setTrackColor(int i11) {
        this.f69058b.setColorFilter(i11, PorterDuff.Mode.SRC_ATOP);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable drawable) {
        return drawable == this.f69057a || drawable == this.f69058b || drawable == this.f69060c || drawable == this.f69061d || super.verifyDrawable(drawable);
    }

    public DiscreteSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m.DefaultSeekBar);
    }

    public DiscreteSeekBar(Context context, AttributeSet attributeSet, int i11) {
        int integer;
        int integer2;
        super(context, attributeSet, i11);
        this.f69069p = 1;
        this.f69072q = false;
        this.f69073r = true;
        this.H = new Rect();
        this.I = new Rect();
        this.f69071p1 = new Runnable() { // from class: com.tplink.libtpcontrols.materialnormalcompat.seekbar.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f69085a.r();
            }
        };
        this.f69076v1 = new a();
        setFocusable(true);
        setWillNotDraw(false);
        this.f69070p0 = ViewConfiguration.get(context).getScaledTouchSlop();
        float f11 = context.getResources().getDisplayMetrics().density;
        int i12 = (int) (4.0f * f11);
        this.f69062e = i12;
        this.f69063f = i12;
        int i13 = (int) (22.0f * f11);
        this.f69064g = (((int) (f11 * 32.0f)) - i13) / 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.DiscreteSeekBar, e.discreteSeekBarStyle, i11);
        this.f69072q = typedArrayObtainStyledAttributes.getBoolean(n.DiscreteSeekBar_dsb_mirrorForRtl, this.f69072q);
        this.f69073r = typedArrayObtainStyledAttributes.getBoolean(n.DiscreteSeekBar_dsb_allowTrackClickToDrag, this.f69073r);
        int i14 = n.DiscreteSeekBar_dsb_max;
        int i15 = n.DiscreteSeekBar_dsb_min;
        int i16 = n.DiscreteSeekBar_dsb_value;
        TypedValue typedValue = new TypedValue();
        int integer3 = 100;
        if (typedArrayObtainStyledAttributes.getValue(i14, typedValue)) {
            if (typedValue.type == 5) {
                integer3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i14, 100);
            } else {
                integer3 = typedArrayObtainStyledAttributes.getInteger(i14, 100);
            }
        }
        if (!typedArrayObtainStyledAttributes.getValue(i15, typedValue)) {
            integer = 0;
        } else if (typedValue.type == 5) {
            integer = typedArrayObtainStyledAttributes.getDimensionPixelSize(i15, 0);
        } else {
            integer = typedArrayObtainStyledAttributes.getInteger(i15, 0);
        }
        if (!typedArrayObtainStyledAttributes.getValue(i16, typedValue)) {
            integer2 = 0;
        } else if (typedValue.type == 5) {
            integer2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i16, 0);
        } else {
            integer2 = typedArrayObtainStyledAttributes.getInteger(i16, 0);
        }
        this.f69067k = integer;
        this.f69065i = Math.max(integer + 1, integer3);
        this.f69068o = Math.max(integer, Math.min(integer3, integer2));
        w();
        this.f69075v = typedArrayObtainStyledAttributes.getString(n.DiscreteSeekBar_dsb_indicatorFormatter);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(n.DiscreteSeekBar_dsb_trackColor);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(n.DiscreteSeekBar_dsb_progressColor);
        ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(n.DiscreteSeekBar_dsb_rippleColor);
        boolean zIsInEditMode = isInEditMode();
        if (zIsInEditMode && colorStateList3 == null) {
            colorStateList3 = new ColorStateList(new int[][]{new int[0]}, new int[]{-12303292});
        }
        if (zIsInEditMode && colorStateList == null) {
            colorStateList = new ColorStateList(new int[][]{new int[0]}, new int[]{-7829368});
        }
        if (zIsInEditMode && colorStateList2 == null) {
            colorStateList2 = new ColorStateList(new int[][]{new int[0]}, new int[]{-16738680});
        }
        Drawable drawableA = a60.c.a(colorStateList3);
        this.f69061d = drawableA;
        if (f69056x1) {
            a60.c.d(this, drawableA);
        } else {
            drawableA.setCallback(this);
        }
        int integer4 = typedArrayObtainStyledAttributes.getInteger(n.DiscreteSeekBar_dsb_progressStyle, 0);
        this.f69059b1 = integer4;
        if (integer4 == 0) {
            b60.e eVar = new b60.e(colorStateList);
            this.f69058b = eVar;
            eVar.setCallback(this);
            b60.e eVar2 = new b60.e(colorStateList2);
            this.f69060c = eVar2;
            eVar2.setCallback(this);
        } else if (integer4 == 1) {
            b60.d dVar = new b60.d(colorStateList);
            this.f69058b = dVar;
            dVar.setCallback(this);
            b60.d dVar2 = new b60.d(colorStateList2);
            this.f69060c = dVar2;
            dVar2.setCallback(this);
        } else {
            f fVar = new f(colorStateList);
            this.f69058b = fVar;
            fVar.setCallback(this);
            f fVar2 = new f(colorStateList2);
            this.f69060c = fVar2;
            fVar2.setCallback(this);
        }
        b60.c cVar = new b60.c(colorStateList2, i13);
        this.f69057a = cVar;
        cVar.setCallback(this);
        b60.c cVar2 = this.f69057a;
        cVar2.setBounds(0, 0, cVar2.getIntrinsicWidth(), this.f69057a.getIntrinsicHeight());
        if (!zIsInEditMode) {
            z50.a aVar = new z50.a(context, attributeSet, i11, e(this.f69065i));
            this.L = aVar;
            aVar.k(this.f69076v1);
        }
        this.f69066i1 = typedArrayObtainStyledAttributes.getBoolean(n.DiscreteSeekBar_dsb_ignoreScrollContainer, false);
        typedArrayObtainStyledAttributes.recycle();
        setNumericTransformer(new b(null));
    }

    static class CustomState extends View.BaseSavedState {
        public static final Parcelable.Creator<CustomState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f69081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f69082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f69083c;

        static class a implements Parcelable.Creator<CustomState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomState createFromParcel(Parcel parcel) {
                return new CustomState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomState[] newArray(int i11) {
                return new CustomState[i11];
            }
        }

        public CustomState(Parcel parcel) {
            super(parcel);
            this.f69081a = parcel.readInt();
            this.f69082b = parcel.readInt();
            this.f69083c = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f69081a);
            parcel.writeInt(this.f69082b);
            parcel.writeInt(this.f69083c);
        }

        public CustomState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    protected void o(int i11) {
    }

    class a implements a.b {
        a() {
        }

        @Override // b60.a.b
        public void a() {
            DiscreteSeekBar.this.f69057a.g();
        }

        @Override // b60.a.b
        public void b() {
        }
    }

    protected void m() {
    }

    protected void n() {
    }
}
