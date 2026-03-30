package com.github.rahatarmanahmed.cpv;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CircularProgressView extends View {
    private ValueAnimator A;
    private AnimatorSet B;
    private float H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f3856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f3858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f3862g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3863i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f3864k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3865o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3869s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3870v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<r1.a> f3871w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f3872x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f3873y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ValueAnimator f3874z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3873y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3876a;

        b(float f11) {
            this.f3876a = f11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Iterator it = CircularProgressView.this.f3871w.iterator();
            while (it.hasNext()) {
                ((r1.a) it.next()).b(this.f3876a);
            }
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3872x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3873y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f3880a = false;

        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3880a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3880a) {
                return;
            }
            CircularProgressView.this.j();
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3863i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3864k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    class h implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3885b;

        h(float f11, float f12) {
            this.f3884a = f11;
            this.f3885b = f12;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3872x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView circularProgressView = CircularProgressView.this;
            circularProgressView.f3863i = (this.f3884a - circularProgressView.f3872x) + this.f3885b;
            CircularProgressView.this.invalidate();
        }
    }

    class i implements ValueAnimator.AnimatorUpdateListener {
        i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f3864k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    public CircularProgressView(Context context) {
        super(context);
        this.f3857b = 0;
        h(null, 0);
    }

    private AnimatorSet g(float f11) {
        float f12 = (((r0 - 1) * 360.0f) / this.f3870v) + 15.0f;
        float f13 = ((f12 - 15.0f) * f11) - 90.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(15.0f, f12);
        valueAnimatorOfFloat.setDuration((this.f3867q / this.f3870v) / 2);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        valueAnimatorOfFloat.addUpdateListener(new f());
        int i11 = this.f3870v;
        float f14 = (0.5f + f11) * 720.0f;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((f11 * 720.0f) / i11, f14 / i11);
        valueAnimatorOfFloat2.setDuration((this.f3867q / this.f3870v) / 2);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new g());
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f13, (f13 + f12) - 15.0f);
        valueAnimatorOfFloat3.setDuration((this.f3867q / this.f3870v) / 2);
        valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.0f));
        valueAnimatorOfFloat3.addUpdateListener(new h(f12, f13));
        int i12 = this.f3870v;
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f14 / i12, ((f11 + 1.0f) * 720.0f) / i12);
        valueAnimatorOfFloat4.setDuration((this.f3867q / this.f3870v) / 2);
        valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat4.addUpdateListener(new i());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).after(valueAnimatorOfFloat2);
        return animatorSet;
    }

    private void i(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r1.f.CircularProgressView, i11, 0);
        Resources resources = getResources();
        this.f3861f = typedArrayObtainStyledAttributes.getFloat(r1.f.CircularProgressView_cpv_progress, resources.getInteger(r1.e.cpv_default_progress));
        this.f3862g = typedArrayObtainStyledAttributes.getFloat(r1.f.CircularProgressView_cpv_maxProgress, resources.getInteger(r1.e.cpv_default_max_progress));
        this.f3865o = typedArrayObtainStyledAttributes.getDimensionPixelSize(r1.f.CircularProgressView_cpv_thickness, resources.getDimensionPixelSize(r1.d.cpv_default_thickness));
        this.f3859d = typedArrayObtainStyledAttributes.getBoolean(r1.f.CircularProgressView_cpv_indeterminate, resources.getBoolean(r1.b.cpv_default_is_indeterminate));
        this.f3860e = typedArrayObtainStyledAttributes.getBoolean(r1.f.CircularProgressView_cpv_animAutostart, resources.getBoolean(r1.b.cpv_default_anim_autostart));
        float f11 = typedArrayObtainStyledAttributes.getFloat(r1.f.CircularProgressView_cpv_startAngle, resources.getInteger(r1.e.cpv_default_start_angle));
        this.H = f11;
        this.f3872x = f11;
        int identifier = getContext().getResources().getIdentifier("colorAccent", "attr", getContext().getPackageName());
        int i12 = r1.f.CircularProgressView_cpv_color;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f3866p = typedArrayObtainStyledAttributes.getColor(i12, resources.getColor(r1.c.cpv_default_color));
        } else if (identifier != 0) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(identifier, typedValue, true);
            this.f3866p = typedValue.data;
        } else {
            this.f3866p = getContext().obtainStyledAttributes(new int[]{R.attr.colorAccent}).getColor(0, resources.getColor(r1.c.cpv_default_color));
        }
        this.f3867q = typedArrayObtainStyledAttributes.getInteger(r1.f.CircularProgressView_cpv_animDuration, resources.getInteger(r1.e.cpv_default_anim_duration));
        this.f3868r = typedArrayObtainStyledAttributes.getInteger(r1.f.CircularProgressView_cpv_animSwoopDuration, resources.getInteger(r1.e.cpv_default_anim_swoop_duration));
        this.f3869s = typedArrayObtainStyledAttributes.getInteger(r1.f.CircularProgressView_cpv_animSyncDuration, resources.getInteger(r1.e.cpv_default_anim_sync_duration));
        this.f3870v = typedArrayObtainStyledAttributes.getInteger(r1.f.CircularProgressView_cpv_animSteps, resources.getInteger(r1.e.cpv_default_anim_steps));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.f3858c;
        int i11 = this.f3865o;
        int i12 = this.f3857b;
        rectF.set(paddingLeft + i11, paddingTop + i11, (i12 - paddingLeft) - i11, (i12 - paddingTop) - i11);
    }

    private void n() {
        this.f3856a.setColor(this.f3866p);
        this.f3856a.setStyle(Paint.Style.STROKE);
        this.f3856a.setStrokeWidth(this.f3865o);
        this.f3856a.setStrokeCap(Paint.Cap.BUTT);
    }

    public int getColor() {
        return this.f3866p;
    }

    public float getMaxProgress() {
        return this.f3862g;
    }

    public float getProgress() {
        return this.f3861f;
    }

    public int getThickness() {
        return this.f3865o;
    }

    protected void h(AttributeSet attributeSet, int i11) {
        this.f3871w = new ArrayList();
        i(attributeSet, i11);
        this.f3856a = new Paint(1);
        n();
        this.f3858c = new RectF();
    }

    public void j() {
        ValueAnimator valueAnimator = this.f3874z;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f3874z.cancel();
        }
        ValueAnimator valueAnimator2 = this.A;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.A.cancel();
        }
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.B.cancel();
        }
        int i11 = 0;
        if (this.f3859d) {
            this.f3863i = 15.0f;
            this.B = new AnimatorSet();
            AnimatorSet animatorSet2 = null;
            while (i11 < this.f3870v) {
                AnimatorSet animatorSetG = g(i11);
                AnimatorSet.Builder builderPlay = this.B.play(animatorSetG);
                if (animatorSet2 != null) {
                    builderPlay.after(animatorSet2);
                }
                i11++;
                animatorSet2 = animatorSetG;
            }
            this.B.addListener(new e());
            this.B.start();
            Iterator<r1.a> it = this.f3871w.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            return;
        }
        float f11 = this.H;
        this.f3872x = f11;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f11 + 360.0f);
        this.f3874z = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f3868r);
        this.f3874z.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f3874z.addUpdateListener(new c());
        this.f3874z.start();
        this.f3873y = 0.0f;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, this.f3861f);
        this.A = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(this.f3869s);
        this.A.setInterpolator(new LinearInterpolator());
        this.A.addUpdateListener(new d());
        this.A.start();
    }

    public void k() {
        j();
    }

    public void l() {
        ValueAnimator valueAnimator = this.f3874z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f3874z = null;
        }
        ValueAnimator valueAnimator2 = this.A;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.A = null;
        }
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B = null;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3860e) {
            k();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f11 = ((isInEditMode() ? this.f3861f : this.f3873y) / this.f3862g) * 360.0f;
        if (this.f3859d) {
            canvas.drawArc(this.f3858c, this.f3872x + this.f3864k, this.f3863i, false, this.f3856a);
        } else {
            canvas.drawArc(this.f3858c, this.f3872x, f11, false, this.f3856a);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int measuredWidth = getMeasuredWidth() - paddingLeft;
        int measuredHeight = getMeasuredHeight() - paddingTop;
        if (measuredWidth >= measuredHeight) {
            measuredWidth = measuredHeight;
        }
        this.f3857b = measuredWidth;
        setMeasuredDimension(paddingLeft + measuredWidth, measuredWidth + paddingTop);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 >= i12) {
            i11 = i12;
        }
        this.f3857b = i11;
        m();
    }

    public void setColor(int i11) {
        this.f3866p = i11;
        n();
        invalidate();
    }

    public void setIndeterminate(boolean z11) {
        boolean z12 = this.f3859d;
        boolean z13 = z12 == z11;
        this.f3859d = z11;
        if (z13) {
            j();
        }
        if (z12 != z11) {
            Iterator<r1.a> it = this.f3871w.iterator();
            while (it.hasNext()) {
                it.next().c(z11);
            }
        }
    }

    public void setMaxProgress(float f11) {
        this.f3862g = f11;
        invalidate();
    }

    public void setProgress(float f11) {
        this.f3861f = f11;
        if (!this.f3859d) {
            ValueAnimator valueAnimator = this.A;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.A.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f3873y, f11);
            this.A = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f3869s);
            this.A.setInterpolator(new LinearInterpolator());
            this.A.addUpdateListener(new a());
            this.A.addListener(new b(f11));
            this.A.start();
        }
        invalidate();
        Iterator<r1.a> it = this.f3871w.iterator();
        while (it.hasNext()) {
            it.next().d(f11);
        }
    }

    public void setThickness(int i11) {
        this.f3865o = i11;
        n();
        m();
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        int visibility = getVisibility();
        super.setVisibility(i11);
        if (i11 != visibility) {
            if (i11 == 0) {
                j();
            } else if (i11 == 8 || i11 == 4) {
                l();
            }
        }
    }

    public CircularProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3857b = 0;
        h(attributeSet, 0);
    }

    public CircularProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3857b = 0;
        h(attributeSet, i11);
    }
}
