package com.balysv.materialripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class MaterialRippleLayout extends FrameLayout {
    private Point A;
    private Point B;
    private boolean H;
    private boolean I;
    private int L;
    private GestureDetector M;
    private f P;
    private g Q;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f2614b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Property<MaterialRippleLayout, Float> f2615b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2620g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2621i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Property<MaterialRippleLayout, Integer> f2622i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2623k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2624o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2625p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private GestureDetector.SimpleOnGestureListener f2626p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f2627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2629s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AdapterView f2631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f2632x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AnimatorSet f2633y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ObjectAnimator f2634z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialRippleLayout.this.f2632x.setPressed(false);
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            MaterialRippleLayout.this.W = false;
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            MaterialRippleLayout materialRippleLayout = MaterialRippleLayout.this;
            materialRippleLayout.W = materialRippleLayout.f2632x.performLongClick();
            if (MaterialRippleLayout.this.W) {
                if (MaterialRippleLayout.this.f2618e) {
                    MaterialRippleLayout.this.y(null);
                }
                MaterialRippleLayout.this.q();
            }
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f2637a;

        c(Runnable runnable) {
            this.f2637a = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!MaterialRippleLayout.this.f2625p) {
                MaterialRippleLayout.this.setRadius(0.0f);
                MaterialRippleLayout materialRippleLayout = MaterialRippleLayout.this;
                materialRippleLayout.setRippleAlpha(Integer.valueOf(materialRippleLayout.f2621i));
            }
            if (this.f2637a != null && MaterialRippleLayout.this.f2623k) {
                this.f2637a.run();
            }
            MaterialRippleLayout.this.f2632x.setPressed(false);
        }
    }

    class d extends Property<MaterialRippleLayout, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(MaterialRippleLayout materialRippleLayout) {
            return Float.valueOf(materialRippleLayout.getRadius());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(MaterialRippleLayout materialRippleLayout, Float f11) {
            materialRippleLayout.setRadius(f11.floatValue());
        }
    }

    class e extends Property<MaterialRippleLayout, Integer> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(MaterialRippleLayout materialRippleLayout) {
            return Integer.valueOf(materialRippleLayout.getRippleAlpha());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(MaterialRippleLayout materialRippleLayout, Integer num) {
            materialRippleLayout.setRippleAlpha(num);
        }
    }

    private class f implements Runnable {
        private f() {
        }

        private void a(AdapterView adapterView) {
            int positionForView = adapterView.getPositionForView(MaterialRippleLayout.this);
            long itemId = adapterView.getAdapter() != null ? adapterView.getAdapter().getItemId(positionForView) : 0L;
            if (positionForView != -1) {
                adapterView.performItemClick(MaterialRippleLayout.this, positionForView, itemId);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MaterialRippleLayout.this.W) {
                return;
            }
            if (MaterialRippleLayout.this.getParent() instanceof AdapterView) {
                a((AdapterView) MaterialRippleLayout.this.getParent());
            } else if (MaterialRippleLayout.this.f2628r) {
                a(MaterialRippleLayout.this.u());
            } else {
                MaterialRippleLayout.this.f2632x.performClick();
            }
        }

        /* synthetic */ f(MaterialRippleLayout materialRippleLayout, a aVar) {
            this();
        }
    }

    private final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MotionEvent f2642a;

        public g(MotionEvent motionEvent) {
            this.f2642a = motionEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialRippleLayout.this.I = false;
            MaterialRippleLayout.this.f2632x.setLongClickable(false);
            MaterialRippleLayout.this.f2632x.onTouchEvent(this.f2642a);
            MaterialRippleLayout.this.f2632x.setPressed(true);
            if (MaterialRippleLayout.this.f2618e) {
                MaterialRippleLayout.this.x();
            }
        }
    }

    public MaterialRippleLayout(Context context) {
        this(context, null, 0);
    }

    private float getEndRadius() {
        int width = getWidth();
        int i11 = width / 2;
        int height = getHeight() / 2;
        Point point = this.A;
        int i12 = point.x;
        return ((float) Math.sqrt(Math.pow(i11 > i12 ? width - i12 : i12, 2.0d) + Math.pow(height > point.y ? r1 - r2 : r2, 2.0d))) * 1.2f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getRadius() {
        return this.f2630v;
    }

    private boolean o() {
        if (!this.f2628r) {
            return false;
        }
        int positionForView = u().getPositionForView(this);
        boolean z11 = positionForView != this.L;
        this.L = positionForView;
        if (z11) {
            q();
            p();
            this.f2632x.setPressed(false);
            setRadius(0.0f);
        }
        return z11;
    }

    private void p() {
        AnimatorSet animatorSet = this.f2633y;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f2633y.removeAllListeners();
        }
        ObjectAnimator objectAnimator = this.f2634z;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        g gVar = this.Q;
        if (gVar != null) {
            removeCallbacks(gVar);
            this.I = false;
        }
    }

    static float r(Resources resources, float f11) {
        return TypedValue.applyDimension(1, f11, resources.getDisplayMetrics());
    }

    private boolean t(View view, int i11, int i12) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i13 = 0; i13 < viewGroup.getChildCount(); i13++) {
                View childAt = viewGroup.getChildAt(i13);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                if (rect.contains(i11, i12)) {
                    return t(childAt, i11 - rect.left, i12 - rect.top);
                }
            }
        } else if (view != this.f2632x) {
            if (view.isEnabled()) {
                return view.isClickable() || view.isLongClickable() || view.isFocusableInTouchMode();
            }
            return false;
        }
        return view.isFocusableInTouchMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AdapterView u() {
        AdapterView adapterView = this.f2631w;
        if (adapterView != null) {
            return adapterView;
        }
        ViewParent parent = getParent();
        while (!(parent instanceof AdapterView)) {
            try {
                parent = parent.getParent();
            } catch (NullPointerException unused) {
                throw new RuntimeException("Could not find a parent AdapterView");
            }
        }
        AdapterView adapterView2 = (AdapterView) parent;
        this.f2631w = adapterView2;
        return adapterView2;
    }

    private boolean v() {
        for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void w() {
        if (this.f2628r) {
            this.L = u().getPositionForView(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (this.H) {
            return;
        }
        ObjectAnimator objectAnimator = this.f2634z;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, this.f2615b1, this.f2619f, (float) (Math.sqrt(Math.pow(getWidth(), 2.0d) + Math.pow(getHeight(), 2.0d)) * 1.2000000476837158d)).setDuration(2500L);
        this.f2634z = duration;
        duration.setInterpolator(new LinearInterpolator());
        this.f2634z.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Runnable runnable) {
        if (this.H) {
            return;
        }
        float endRadius = getEndRadius();
        p();
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2633y = animatorSet;
        animatorSet.addListener(new c(runnable));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.f2615b1, this.f2630v, endRadius);
        objectAnimatorOfFloat.setDuration(this.f2620g);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, this.f2622i1, this.f2621i, 0);
        objectAnimatorOfInt.setDuration(this.f2624o);
        objectAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfInt.setStartDelay((this.f2620g - this.f2624o) - 50);
        if (this.f2625p) {
            this.f2633y.play(objectAnimatorOfFloat);
        } else if (getRadius() > endRadius) {
            objectAnimatorOfInt.setStartDelay(0L);
            this.f2633y.play(objectAnimatorOfInt);
        } else {
            this.f2633y.playTogether(objectAnimatorOfFloat, objectAnimatorOfInt);
        }
        this.f2633y.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("MaterialRippleLayout can host only one child");
        }
        this.f2632x = view;
        super.addView(view, i11, layoutParams);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean zO = o();
        if (!this.f2617d) {
            if (!zO) {
                this.f2627q.draw(canvas);
                Point point = this.A;
                canvas.drawCircle(point.x, point.y, this.f2630v, this.f2613a);
            }
            super.draw(canvas);
            return;
        }
        if (!zO) {
            this.f2627q.draw(canvas);
        }
        super.draw(canvas);
        if (zO) {
            return;
        }
        if (this.f2629s != 0.0f) {
            Path path = new Path();
            RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            float f11 = this.f2629s;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
            canvas.clipPath(path);
        }
        Point point2 = this.A;
        canvas.drawCircle(point2.x, point2.y, this.f2630v, this.f2613a);
    }

    public <T extends View> T getChildView() {
        return (T) this.f2632x;
    }

    public int getRippleAlpha() {
        return this.f2613a.getAlpha();
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !t(this.f2632x, (int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f2614b.set(0, 0, i11, i12);
        this.f2627q.setBounds(this.f2614b);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!isEnabled() || !this.f2632x.isEnabled()) {
            return zOnTouchEvent;
        }
        boolean zContains = this.f2614b.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        if (zContains) {
            Point point = this.B;
            Point point2 = this.A;
            point.set(point2.x, point2.y);
            this.A.set((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.M.onTouchEvent(motionEvent) && !this.W) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                a aVar = null;
                if (actionMasked == 1) {
                    this.P = new f(this, aVar);
                    if (this.I) {
                        this.f2632x.setPressed(true);
                        postDelayed(new a(), ViewConfiguration.getPressedStateDuration());
                    }
                    if (zContains) {
                        y(this.P);
                    } else if (!this.f2618e) {
                        setRadius(0.0f);
                    }
                    if (!this.f2623k && zContains) {
                        this.P.run();
                    }
                    q();
                } else if (actionMasked == 2) {
                    if (this.f2618e) {
                        if (zContains && !this.H) {
                            invalidate();
                        } else if (!zContains) {
                            y(null);
                        }
                    }
                    if (!zContains) {
                        q();
                        ObjectAnimator objectAnimator = this.f2634z;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        this.f2632x.onTouchEvent(motionEvent);
                        this.H = true;
                    }
                } else if (actionMasked == 3) {
                    if (this.f2628r) {
                        Point point3 = this.A;
                        Point point4 = this.B;
                        point3.set(point4.x, point4.y);
                        this.B = new Point();
                    }
                    this.f2632x.onTouchEvent(motionEvent);
                    if (!this.f2618e) {
                        this.f2632x.setPressed(false);
                    } else if (!this.I) {
                        y(null);
                    }
                    q();
                }
            } else {
                w();
                this.H = false;
                this.Q = new g(motionEvent);
                if (v()) {
                    q();
                    this.I = true;
                    postDelayed(this.Q, ViewConfiguration.getTapTimeout());
                } else {
                    this.Q.run();
                }
            }
        }
        return true;
    }

    public void setDefaultRippleAlpha(int i11) {
        this.f2621i = i11;
        this.f2613a.setAlpha(i11);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View view = this.f2632x;
        if (view == null) {
            throw new IllegalStateException("MaterialRippleLayout must have a child view to handle clicks");
        }
        view.setOnClickListener(onClickListener);
    }

    public void setRadius(float f11) {
        this.f2630v = f11;
        invalidate();
    }

    public void setRippleAlpha(Integer num) {
        this.f2613a.setAlpha(num.intValue());
        invalidate();
    }

    public void setRippleBackground(int i11) {
        ColorDrawable colorDrawable = new ColorDrawable(i11);
        this.f2627q = colorDrawable;
        colorDrawable.setBounds(this.f2614b);
        invalidate();
    }

    public void setRippleColor(int i11) {
        this.f2616c = i11;
        this.f2613a.setColor(i11);
        this.f2613a.setAlpha(this.f2621i);
        invalidate();
    }

    public void setRippleDelayClick(boolean z11) {
        this.f2623k = z11;
    }

    public void setRippleDiameter(int i11) {
        this.f2619f = i11;
    }

    public void setRippleDuration(int i11) {
        this.f2620g = i11;
    }

    public void setRippleFadeDuration(int i11) {
        this.f2624o = i11;
    }

    public void setRippleHover(boolean z11) {
        this.f2618e = z11;
    }

    public void setRippleInAdapter(boolean z11) {
        this.f2628r = z11;
    }

    public void setRippleOverlay(boolean z11) {
        this.f2617d = z11;
    }

    public void setRipplePersistent(boolean z11) {
        this.f2625p = z11;
    }

    public void setRippleRoundedCorners(int i11) {
        this.f2629s = i11;
        s();
    }

    public MaterialRippleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialRippleLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint(1);
        this.f2613a = paint;
        this.f2614b = new Rect();
        this.A = new Point();
        this.B = new Point();
        this.f2626p0 = new b();
        this.f2615b1 = new d(Float.class, "radius");
        this.f2622i1 = new e(Integer.class, "rippleAlpha");
        setWillNotDraw(false);
        this.M = new GestureDetector(context, this.f2626p0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.a.MaterialRippleLayout);
        this.f2616c = typedArrayObtainStyledAttributes.getColor(u.a.MaterialRippleLayout_mrl_rippleColor, ViewCompat.MEASURED_STATE_MASK);
        this.f2619f = typedArrayObtainStyledAttributes.getDimensionPixelSize(u.a.MaterialRippleLayout_mrl_rippleDimension, (int) r(getResources(), 35.0f));
        this.f2617d = typedArrayObtainStyledAttributes.getBoolean(u.a.MaterialRippleLayout_mrl_rippleOverlay, false);
        this.f2618e = typedArrayObtainStyledAttributes.getBoolean(u.a.MaterialRippleLayout_mrl_rippleHover, true);
        this.f2620g = typedArrayObtainStyledAttributes.getInt(u.a.MaterialRippleLayout_mrl_rippleDuration, 350);
        this.f2621i = (int) (typedArrayObtainStyledAttributes.getFloat(u.a.MaterialRippleLayout_mrl_rippleAlpha, 0.2f) * 255.0f);
        this.f2623k = typedArrayObtainStyledAttributes.getBoolean(u.a.MaterialRippleLayout_mrl_rippleDelayClick, true);
        this.f2624o = typedArrayObtainStyledAttributes.getInteger(u.a.MaterialRippleLayout_mrl_rippleFadeDuration, 75);
        this.f2627q = new ColorDrawable(typedArrayObtainStyledAttributes.getColor(u.a.MaterialRippleLayout_mrl_rippleBackground, 0));
        this.f2625p = typedArrayObtainStyledAttributes.getBoolean(u.a.MaterialRippleLayout_mrl_ripplePersistent, false);
        this.f2628r = typedArrayObtainStyledAttributes.getBoolean(u.a.MaterialRippleLayout_mrl_rippleInAdapter, false);
        this.f2629s = typedArrayObtainStyledAttributes.getDimensionPixelSize(u.a.MaterialRippleLayout_mrl_rippleRoundedCorners, 0);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.f2616c);
        paint.setAlpha(this.f2621i);
        s();
    }

    private void s() {
    }
}
