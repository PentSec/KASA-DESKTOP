package com.tplink.libtpcontrols.horizontalpageview;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.viewpager.widget.ViewPager;
import com.tplink.libtpcontrols.h;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager f68731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68737g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68738i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Animator f68739k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Animator f68740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Animator f68741p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Animator f68742q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68743r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ViewPager.OnPageChangeListener f68744s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DataSetObserver f68745v;

    class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            if (TPCircleIndicator.this.f68731a == null) {
                return;
            }
            int count = TPCircleIndicator.this.f68731a.getAdapter() != null ? TPCircleIndicator.this.f68731a.getAdapter().getCount() : 0;
            if (count == TPCircleIndicator.this.getChildCount()) {
                return;
            }
            if (TPCircleIndicator.this.f68743r < count) {
                TPCircleIndicator tPCircleIndicator = TPCircleIndicator.this;
                tPCircleIndicator.f68743r = tPCircleIndicator.f68731a.getCurrentItem();
            } else {
                TPCircleIndicator.this.f68743r = -1;
            }
            TPCircleIndicator.this.m();
        }
    }

    private static class c implements Interpolator {
        private c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return Math.abs(1.0f - f11);
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public TPCircleIndicator(Context context) {
        super(context);
        this.f68732b = -1;
        this.f68733c = -1;
        this.f68734d = -1;
        this.f68735e = com.tplink.libtpcontrols.c.scale_with_alpha;
        this.f68736f = 0;
        int i11 = h.white_radius;
        this.f68737g = i11;
        this.f68738i = i11;
        this.f68743r = -1;
        this.f68744s = new a();
        this.f68745v = new b();
        p(context, null);
    }

    private void i(int i11, @DrawableRes int i12, Animator animator) {
        if (animator != null && animator.isRunning()) {
            animator.end();
            animator.cancel();
        }
        View view = new View(getContext());
        view.setBackgroundResource(i12);
        addView(view, this.f68733c, this.f68734d);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i11 == 0) {
            int i13 = this.f68732b;
            layoutParams.leftMargin = i13;
            layoutParams.rightMargin = i13;
        } else {
            int i14 = this.f68732b;
            layoutParams.topMargin = i14;
            layoutParams.bottomMargin = i14;
        }
        view.setLayoutParams(layoutParams);
        if (animator != null) {
            animator.setTarget(view);
            animator.start();
        }
    }

    private void j(Context context) {
        int iN = this.f68733c;
        if (iN < 0) {
            iN = n(5.0f);
        }
        this.f68733c = iN;
        int iN2 = this.f68734d;
        if (iN2 < 0) {
            iN2 = n(5.0f);
        }
        this.f68734d = iN2;
        int iN3 = this.f68732b;
        if (iN3 < 0) {
            iN3 = n(5.0f);
        }
        this.f68732b = iN3;
        int i11 = this.f68735e;
        if (i11 == 0) {
            i11 = com.tplink.libtpcontrols.c.scale_with_alpha;
        }
        this.f68735e = i11;
        this.f68739k = l(context);
        Animator animatorL = l(context);
        this.f68741p = animatorL;
        animatorL.setDuration(0L);
        this.f68740o = k(context);
        Animator animatorK = k(context);
        this.f68742q = animatorK;
        animatorK.setDuration(0L);
        int i12 = this.f68737g;
        if (i12 == 0) {
            i12 = h.white_radius;
        }
        this.f68737g = i12;
        int i13 = this.f68738i;
        if (i13 != 0) {
            i12 = i13;
        }
        this.f68738i = i12;
    }

    private Animator k(Context context) {
        int i11 = this.f68736f;
        if (i11 != 0) {
            return AnimatorInflater.loadAnimator(context, i11);
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, this.f68735e);
        animatorLoadAnimator.setInterpolator(new c(null));
        return animatorLoadAnimator;
    }

    private Animator l(Context context) {
        return AnimatorInflater.loadAnimator(context, this.f68735e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        removeAllViews();
        int count = this.f68731a.getAdapter() != null ? this.f68731a.getAdapter().getCount() : 0;
        if (count <= 0) {
            return;
        }
        int currentItem = this.f68731a.getCurrentItem();
        int orientation = getOrientation();
        for (int i11 = 0; i11 < count; i11++) {
            if (currentItem == i11) {
                i(orientation, this.f68737g, this.f68741p);
            } else {
                i(orientation, this.f68738i, this.f68742q);
            }
        }
    }

    private void o(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.CircleIndicator);
        this.f68733c = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.CircleIndicator_ci_width, -1);
        this.f68734d = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.CircleIndicator_ci_height, -1);
        this.f68732b = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.CircleIndicator_ci_margin, -1);
        this.f68735e = typedArrayObtainStyledAttributes.getResourceId(n.CircleIndicator_ci_animator, com.tplink.libtpcontrols.c.scale_with_alpha);
        this.f68736f = typedArrayObtainStyledAttributes.getResourceId(n.CircleIndicator_ci_animator_reverse, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.CircleIndicator_ci_drawable, h.white_radius);
        this.f68737g = resourceId;
        this.f68738i = typedArrayObtainStyledAttributes.getResourceId(n.CircleIndicator_ci_drawable_unselected, resourceId);
        setOrientation(0);
        setGravity(17);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void p(Context context, AttributeSet attributeSet) {
        o(context, attributeSet);
        j(context);
    }

    public DataSetObserver getDataSetObserver() {
        return this.f68745v;
    }

    public int n(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Deprecated
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        ViewPager viewPager = this.f68731a;
        if (viewPager == null) {
            throw new NullPointerException("can not find Viewpager , setViewPager first");
        }
        viewPager.removeOnPageChangeListener(onPageChangeListener);
        this.f68731a.addOnPageChangeListener(onPageChangeListener);
    }

    public void setViewPager(ViewPager viewPager) {
        this.f68731a = viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        m();
        this.f68731a.removeOnPageChangeListener(this.f68744s);
        this.f68731a.addOnPageChangeListener(this.f68744s);
        if (this.f68743r != this.f68731a.getCurrentItem()) {
            this.f68743r = -1;
            this.f68744s.onPageSelected(this.f68731a.getCurrentItem());
        }
    }

    public TPCircleIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68732b = -1;
        this.f68733c = -1;
        this.f68734d = -1;
        this.f68735e = com.tplink.libtpcontrols.c.scale_with_alpha;
        this.f68736f = 0;
        int i11 = h.white_radius;
        this.f68737g = i11;
        this.f68738i = i11;
        this.f68743r = -1;
        this.f68744s = new a();
        this.f68745v = new b();
        p(context, attributeSet);
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            TPCircleIndicator tPCircleIndicator;
            View childAt;
            if (TPCircleIndicator.this.f68731a.getAdapter() == null || TPCircleIndicator.this.f68731a.getAdapter().getCount() <= 0) {
                return;
            }
            if (TPCircleIndicator.this.f68740o.isRunning()) {
                TPCircleIndicator.this.f68740o.end();
                TPCircleIndicator.this.f68740o.cancel();
            }
            if (TPCircleIndicator.this.f68739k.isRunning()) {
                TPCircleIndicator.this.f68739k.end();
                TPCircleIndicator.this.f68739k.cancel();
            }
            if (TPCircleIndicator.this.f68743r >= 0 && (childAt = (tPCircleIndicator = TPCircleIndicator.this).getChildAt(tPCircleIndicator.f68743r)) != null) {
                childAt.setBackgroundResource(TPCircleIndicator.this.f68738i);
                TPCircleIndicator.this.f68740o.setTarget(childAt);
                TPCircleIndicator.this.f68740o.start();
            }
            View childAt2 = TPCircleIndicator.this.getChildAt(i11);
            if (childAt2 != null) {
                childAt2.setBackgroundResource(TPCircleIndicator.this.f68737g);
                TPCircleIndicator.this.f68739k.setTarget(childAt2);
                TPCircleIndicator.this.f68739k.start();
            }
            TPCircleIndicator.this.f68743r = i11;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    public TPCircleIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68732b = -1;
        this.f68733c = -1;
        this.f68734d = -1;
        this.f68735e = com.tplink.libtpcontrols.c.scale_with_alpha;
        this.f68736f = 0;
        int i12 = h.white_radius;
        this.f68737g = i12;
        this.f68738i = i12;
        this.f68743r = -1;
        this.f68744s = new a();
        this.f68745v = new b();
        p(context, attributeSet);
    }
}
