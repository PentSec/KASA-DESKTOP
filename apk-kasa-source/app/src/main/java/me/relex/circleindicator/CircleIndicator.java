package me.relex.circleindicator;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.AnimatorRes;
import androidx.annotation.DrawableRes;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes8.dex */
public class CircleIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager f82834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82840g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f82841i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Animator f82842k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Animator f82843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Animator f82844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Animator f82845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f82846r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ViewPager.OnPageChangeListener f82847s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DataSetObserver f82848v;

    class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            int count;
            super.onChanged();
            if (CircleIndicator.this.f82834a == null || (count = CircleIndicator.this.f82834a.getAdapter().getCount()) == CircleIndicator.this.getChildCount()) {
                return;
            }
            if (CircleIndicator.this.f82846r < count) {
                CircleIndicator circleIndicator = CircleIndicator.this;
                circleIndicator.f82846r = circleIndicator.f82834a.getCurrentItem();
            } else {
                CircleIndicator.this.f82846r = -1;
            }
            CircleIndicator.this.n();
        }
    }

    private class c implements Interpolator {
        private c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return Math.abs(1.0f - f11);
        }

        /* synthetic */ c(CircleIndicator circleIndicator, a aVar) {
            this();
        }
    }

    public CircleIndicator(Context context) {
        super(context);
        this.f82835b = -1;
        this.f82836c = -1;
        this.f82837d = -1;
        this.f82838e = jg0.a.scale_with_alpha;
        this.f82839f = 0;
        int i11 = jg0.b.white_radius;
        this.f82840g = i11;
        this.f82841i = i11;
        this.f82846r = -1;
        this.f82847s = new a();
        this.f82848v = new b();
        q(context, null);
    }

    private void i(@DrawableRes int i11, Animator animator) {
        if (animator.isRunning()) {
            animator.end();
            animator.cancel();
        }
        View view = new View(getContext());
        view.setBackgroundResource(i11);
        addView(view, this.f82836c, this.f82837d);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        int i12 = this.f82835b;
        layoutParams.leftMargin = i12;
        layoutParams.rightMargin = i12;
        view.setLayoutParams(layoutParams);
        animator.setTarget(view);
        animator.start();
    }

    private void j(Context context) {
        int iO = this.f82836c;
        if (iO < 0) {
            iO = o(5.0f);
        }
        this.f82836c = iO;
        int iO2 = this.f82837d;
        if (iO2 < 0) {
            iO2 = o(5.0f);
        }
        this.f82837d = iO2;
        int iO3 = this.f82835b;
        if (iO3 < 0) {
            iO3 = o(5.0f);
        }
        this.f82835b = iO3;
        int i11 = this.f82838e;
        if (i11 == 0) {
            i11 = jg0.a.scale_with_alpha;
        }
        this.f82838e = i11;
        this.f82842k = m(context);
        Animator animatorM = m(context);
        this.f82844p = animatorM;
        animatorM.setDuration(0L);
        this.f82843o = l(context);
        Animator animatorL = l(context);
        this.f82845q = animatorL;
        animatorL.setDuration(0L);
        int i12 = this.f82840g;
        if (i12 == 0) {
            i12 = jg0.b.white_radius;
        }
        this.f82840g = i12;
        int i13 = this.f82841i;
        if (i13 != 0) {
            i12 = i13;
        }
        this.f82841i = i12;
    }

    private Animator l(Context context) {
        int i11 = this.f82839f;
        if (i11 != 0) {
            return AnimatorInflater.loadAnimator(context, i11);
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, this.f82838e);
        animatorLoadAnimator.setInterpolator(new c(this, null));
        return animatorLoadAnimator;
    }

    private Animator m(Context context) {
        return AnimatorInflater.loadAnimator(context, this.f82838e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        removeAllViews();
        int count = this.f82834a.getAdapter().getCount();
        if (count <= 0) {
            return;
        }
        int currentItem = this.f82834a.getCurrentItem();
        for (int i11 = 0; i11 < count; i11++) {
            if (currentItem == i11) {
                i(this.f82840g, this.f82844p);
            } else {
                i(this.f82841i, this.f82845q);
            }
        }
    }

    private void p(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jg0.c.CircleIndicator);
        this.f82836c = typedArrayObtainStyledAttributes.getDimensionPixelSize(jg0.c.CircleIndicator_ci_width, -1);
        this.f82837d = typedArrayObtainStyledAttributes.getDimensionPixelSize(jg0.c.CircleIndicator_ci_height, -1);
        this.f82835b = typedArrayObtainStyledAttributes.getDimensionPixelSize(jg0.c.CircleIndicator_ci_margin, -1);
        this.f82838e = typedArrayObtainStyledAttributes.getResourceId(jg0.c.CircleIndicator_ci_animator, jg0.a.scale_with_alpha);
        this.f82839f = typedArrayObtainStyledAttributes.getResourceId(jg0.c.CircleIndicator_ci_animator_reverse, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(jg0.c.CircleIndicator_ci_drawable, jg0.b.white_radius);
        this.f82840g = resourceId;
        this.f82841i = typedArrayObtainStyledAttributes.getResourceId(jg0.c.CircleIndicator_ci_drawable_unselected, resourceId);
        setOrientation(typedArrayObtainStyledAttributes.getInt(jg0.c.CircleIndicator_ci_orientation, -1) == 1 ? 1 : 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(jg0.c.CircleIndicator_ci_gravity, -1);
        if (i11 < 0) {
            i11 = 17;
        }
        setGravity(i11);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void q(Context context, AttributeSet attributeSet) {
        p(context, attributeSet);
        j(context);
    }

    public DataSetObserver getDataSetObserver() {
        return this.f82848v;
    }

    public void k(int i11, int i12, int i13, @AnimatorRes int i14, @AnimatorRes int i15, @DrawableRes int i16, @DrawableRes int i17) {
        this.f82836c = i11;
        this.f82837d = i12;
        this.f82835b = i13;
        this.f82838e = i14;
        this.f82839f = i15;
        this.f82840g = i16;
        this.f82841i = i17;
        j(getContext());
    }

    public int o(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Deprecated
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        ViewPager viewPager = this.f82834a;
        if (viewPager == null) {
            throw new NullPointerException("can not find Viewpager , setViewPager first");
        }
        viewPager.removeOnPageChangeListener(onPageChangeListener);
        this.f82834a.addOnPageChangeListener(onPageChangeListener);
    }

    public void setViewPager(ViewPager viewPager) {
        this.f82834a = viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f82846r = -1;
        n();
        this.f82834a.removeOnPageChangeListener(this.f82847s);
        this.f82834a.addOnPageChangeListener(this.f82847s);
        this.f82847s.onPageSelected(this.f82834a.getCurrentItem());
    }

    public CircleIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f82835b = -1;
        this.f82836c = -1;
        this.f82837d = -1;
        this.f82838e = jg0.a.scale_with_alpha;
        this.f82839f = 0;
        int i11 = jg0.b.white_radius;
        this.f82840g = i11;
        this.f82841i = i11;
        this.f82846r = -1;
        this.f82847s = new a();
        this.f82848v = new b();
        q(context, attributeSet);
    }

    public CircleIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f82835b = -1;
        this.f82836c = -1;
        this.f82837d = -1;
        this.f82838e = jg0.a.scale_with_alpha;
        this.f82839f = 0;
        int i12 = jg0.b.white_radius;
        this.f82840g = i12;
        this.f82841i = i12;
        this.f82846r = -1;
        this.f82847s = new a();
        this.f82848v = new b();
        q(context, attributeSet);
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            CircleIndicator circleIndicator;
            View childAt;
            if (CircleIndicator.this.f82834a.getAdapter() == null || CircleIndicator.this.f82834a.getAdapter().getCount() <= 0) {
                return;
            }
            if (CircleIndicator.this.f82843o.isRunning()) {
                CircleIndicator.this.f82843o.end();
                CircleIndicator.this.f82843o.cancel();
            }
            if (CircleIndicator.this.f82842k.isRunning()) {
                CircleIndicator.this.f82842k.end();
                CircleIndicator.this.f82842k.cancel();
            }
            if (CircleIndicator.this.f82846r >= 0 && (childAt = (circleIndicator = CircleIndicator.this).getChildAt(circleIndicator.f82846r)) != null) {
                childAt.setBackgroundResource(CircleIndicator.this.f82841i);
                CircleIndicator.this.f82843o.setTarget(childAt);
                CircleIndicator.this.f82843o.start();
            }
            View childAt2 = CircleIndicator.this.getChildAt(i11);
            if (childAt2 != null) {
                childAt2.setBackgroundResource(CircleIndicator.this.f82840g);
                CircleIndicator.this.f82842k.setTarget(childAt2);
                CircleIndicator.this.f82842k.start();
            }
            CircleIndicator.this.f82846r = i11;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
