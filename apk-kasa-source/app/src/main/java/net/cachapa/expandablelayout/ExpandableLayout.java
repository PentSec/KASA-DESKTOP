package net.cachapa.expandablelayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public class ExpandableLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f83311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f83312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Interpolator f83315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ValueAnimator f83316g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f83317i;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ExpandableLayout.this.setExpansion(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public interface c {
        void c(float f11, int i11);
    }

    public ExpandableLayout(Context context) {
        this(context, null);
    }

    private void b(int i11) {
        ValueAnimator valueAnimator = this.f83316g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f83316g = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f83312c, i11);
        this.f83316g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.f83315f);
        this.f83316g.setDuration(this.f83310a);
        this.f83316g.addUpdateListener(new a());
        this.f83316g.addListener(new b(i11));
        this.f83316g.start();
    }

    public void d() {
        e(true);
    }

    public void e(boolean z11) {
        setExpanded(false, z11);
    }

    public void f() {
        g(true);
    }

    public void g(boolean z11) {
        setExpanded(true, z11);
    }

    public int getDuration() {
        return this.f83310a;
    }

    public float getExpansion() {
        return this.f83312c;
    }

    public int getOrientation() {
        return this.f83313d;
    }

    public float getParallax() {
        return this.f83311b;
    }

    public int getState() {
        return this.f83314e;
    }

    public boolean h() {
        int i11 = this.f83314e;
        return i11 == 2 || i11 == 3;
    }

    public void i() {
        j(true);
    }

    public void j(boolean z11) {
        if (h()) {
            e(z11);
        } else {
            g(z11);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        ValueAnimator valueAnimator = this.f83316g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i13 = this.f83313d == 0 ? measuredWidth : measuredHeight;
        setVisibility((this.f83312c == 0.0f && i13 == 0) ? 8 : 0);
        int iRound = i13 - Math.round(i13 * this.f83312c);
        float f11 = this.f83311b;
        if (f11 > 0.0f) {
            float f12 = iRound * f11;
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                if (this.f83313d == 0) {
                    childAt.setTranslationX((getLayoutDirection() != 1 ? -1 : 1) * f12);
                } else {
                    childAt.setTranslationY(-f12);
                }
            }
        }
        if (this.f83313d == 0) {
            setMeasuredDimension(measuredWidth - iRound, measuredHeight);
        } else {
            setMeasuredDimension(measuredWidth, measuredHeight - iRound);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        float f11 = bundle.getFloat("expansion");
        this.f83312c = f11;
        this.f83314e = f11 == 1.0f ? 3 : 0;
        super.onRestoreInstanceState(bundle.getParcelable("super_state"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        float f11 = h() ? 1.0f : 0.0f;
        this.f83312c = f11;
        bundle.putFloat("expansion", f11);
        bundle.putParcelable("super_state", parcelableOnSaveInstanceState);
        return bundle;
    }

    public void setDuration(int i11) {
        this.f83310a = i11;
    }

    public void setExpanded(boolean z11) {
        setExpanded(z11, true);
    }

    public void setExpansion(float f11) {
        float f12 = this.f83312c;
        if (f12 == f11) {
            return;
        }
        float f13 = f11 - f12;
        if (f11 == 0.0f) {
            this.f83314e = 0;
        } else if (f11 == 1.0f) {
            this.f83314e = 3;
        } else if (f13 < 0.0f) {
            this.f83314e = 1;
        } else if (f13 > 0.0f) {
            this.f83314e = 2;
        }
        setVisibility(this.f83314e == 0 ? 8 : 0);
        this.f83312c = f11;
        requestLayout();
        c cVar = this.f83317i;
        if (cVar != null) {
            cVar.c(f11, this.f83314e);
        }
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f83315f = interpolator;
    }

    public void setOnExpansionUpdateListener(c cVar) {
        this.f83317i = cVar;
    }

    public void setOrientation(int i11) {
        if (i11 < 0 || i11 > 1) {
            throw new IllegalArgumentException("Orientation must be either 0 (horizontal) or 1 (vertical)");
        }
        this.f83313d = i11;
    }

    public void setParallax(float f11) {
        this.f83311b = Math.min(1.0f, Math.max(0.0f, f11));
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f83310a = 300;
        this.f83315f = new lg0.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, kg0.a.ExpandableLayout);
            this.f83310a = typedArrayObtainStyledAttributes.getInt(kg0.a.ExpandableLayout_el_duration, 300);
            this.f83312c = typedArrayObtainStyledAttributes.getBoolean(kg0.a.ExpandableLayout_el_expanded, false) ? 1.0f : 0.0f;
            this.f83313d = typedArrayObtainStyledAttributes.getInt(kg0.a.ExpandableLayout_android_orientation, 1);
            this.f83311b = typedArrayObtainStyledAttributes.getFloat(kg0.a.ExpandableLayout_el_parallax, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.f83314e = this.f83312c != 0.0f ? 3 : 0;
            setParallax(this.f83311b);
        }
    }

    public void setExpanded(boolean z11, boolean z12) {
        if (z11 == h()) {
            return;
        }
        if (z12) {
            b(z11 ? 1 : 0);
        } else {
            setExpansion(z11 ? 1.0f : 0.0f);
        }
    }

    private class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f83319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83320b;

        public b(int i11) {
            this.f83319a = i11;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f83320b = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f83320b) {
                return;
            }
            ExpandableLayout.this.f83314e = this.f83319a == 0 ? 0 : 3;
            ExpandableLayout.this.setExpansion(this.f83319a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ExpandableLayout.this.f83314e = this.f83319a == 0 ? 1 : 2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
