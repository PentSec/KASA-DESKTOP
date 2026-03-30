package com.tplink.hellotp.ui.swipebutton.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import com.tplink.hellotp.util.a0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class SwipeButton extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f22816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f22819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewGroup f22820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f22821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f22822g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ao.a f22823i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ao.b f22824k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.ui.f f22825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LinearLayout f22828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22829s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22830v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f22831w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f22832x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f22833y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f22834z;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!view.isActivated()) {
                return SwipeButton.super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                SwipeButton swipeButton = SwipeButton.this;
                return !swipeButton.J(motionEvent, swipeButton.f22816a);
            }
            if (action == 1) {
                if (SwipeButton.this.f22818c) {
                    SwipeButton.this.B(false);
                } else if (SwipeButton.this.f22816a.getX() + SwipeButton.this.f22816a.getWidth() <= ((double) SwipeButton.this.getWidth()) * 0.9d) {
                    if (SwipeButton.this.f22824k != null) {
                        SwipeButton.this.f22824k.a();
                    }
                    SwipeButton.this.E();
                } else if (SwipeButton.this.f22830v) {
                    SwipeButton.this.B(true);
                } else if (SwipeButton.this.f22823i != null) {
                    SwipeButton.this.f22823i.a(true);
                    SwipeButton.this.K();
                }
                return true;
            }
            if (action == 2 && SwipeButton.this.I()) {
                SwipeButton swipeButton2 = SwipeButton.this;
                if (!swipeButton2.J(motionEvent, swipeButton2.f22816a)) {
                    if (SwipeButton.this.f22817b == 0.0f) {
                        SwipeButton swipeButton3 = SwipeButton.this;
                        swipeButton3.f22817b = swipeButton3.f22816a.getX();
                    }
                    if (motionEvent.getX() > SwipeButton.this.f22816a.getWidth() / 2 && motionEvent.getX() + (SwipeButton.this.f22816a.getWidth() / 2) < SwipeButton.this.getWidth()) {
                        SwipeButton.this.f22816a.setX(motionEvent.getX() - (SwipeButton.this.f22816a.getWidth() / 2));
                        SwipeButton.this.f22819d.setAlpha(1.0f - (((SwipeButton.this.f22816a.getX() + SwipeButton.this.f22816a.getWidth()) * 1.3f) / SwipeButton.this.getWidth()));
                        SwipeButton.this.P();
                    }
                    if (motionEvent.getX() + (SwipeButton.this.f22816a.getWidth() / 2) > SwipeButton.this.getWidth() && SwipeButton.this.f22816a.getX() + (SwipeButton.this.f22816a.getWidth() / 2) < SwipeButton.this.getWidth()) {
                        SwipeButton.this.f22816a.setX(SwipeButton.this.getWidth() - SwipeButton.this.f22816a.getWidth());
                    }
                    if (motionEvent.getX() < SwipeButton.this.f22816a.getWidth() / 2) {
                        SwipeButton.this.f22816a.setX(0.0f);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ValueAnimator f22836a;

        b(ValueAnimator valueAnimator) {
            this.f22836a = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeButton.this.f22820e.setX(((Float) this.f22836a.getAnimatedValue()).floatValue());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ValueAnimator f22838a;

        c(ValueAnimator valueAnimator) {
            this.f22838a = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = SwipeButton.this.f22820e.getLayoutParams();
            layoutParams.width = ((Integer) this.f22838a.getAnimatedValue()).intValue();
            SwipeButton.this.f22820e.setLayoutParams(layoutParams);
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ValueAnimator f22840a;

        d(ValueAnimator valueAnimator) {
            this.f22840a = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = SwipeButton.this.f22820e.getLayoutParams();
            layoutParams.width = ((Integer) this.f22840a.getAnimatedValue()).intValue();
            SwipeButton.this.f22820e.setLayoutParams(layoutParams);
            SwipeButton.this.P();
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ValueAnimator f22842a;

        e(ValueAnimator valueAnimator) {
            this.f22842a = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeButton.this.f22816a.setX(((Float) this.f22842a.getAnimatedValue()).floatValue());
            SwipeButton.this.P();
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (SwipeButton.this.f22828r != null) {
                SwipeButton.this.f22828r.setVisibility(8);
            }
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ValueAnimator f22845a;

        g(ValueAnimator valueAnimator) {
            this.f22845a = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeButton.this.f22816a.setX(((Float) this.f22845a.getAnimatedValue()).floatValue());
            SwipeButton.this.P();
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f22848b;

        h(boolean z11, boolean z12) {
            this.f22847a = z11;
            this.f22848b = z12;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (SwipeButton.this.f22828r != null) {
                SwipeButton.this.f22828r.setVisibility(8);
            }
            SwipeButton.this.f22818c = this.f22847a;
            if (SwipeButton.this.H()) {
                SwipeButton.this.f22816a.setImageDrawable(SwipeButton.this.f22822g);
            } else {
                SwipeButton.this.f22816a.setImageDrawable(SwipeButton.this.f22821f);
            }
            SwipeButton.this.f22816a.setActivated(SwipeButton.this.H());
            if (SwipeButton.this.f22823i == null || this.f22848b) {
                return;
            }
            SwipeButton.this.f22823i.a(SwipeButton.this.H());
        }
    }

    public SwipeButton(Context context) {
        super(context);
        this.f22829s = false;
        G(context, null, 0, 0);
    }

    private AnimatorSet A(boolean z11, boolean z12) {
        int width = getWidth();
        int width2 = this.f22816a.getWidth();
        if (width == 0) {
            width2 = 0;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f22816a.getX(), (width / 2.0f) - (width2 / 2.0f));
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new g(valueAnimatorOfFloat));
        valueAnimatorOfFloat.addListener(new h(z11, z12));
        valueAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f22819d, AppEnvironment.ALPHA, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(boolean z11) {
        C(z11, false);
    }

    private void C(boolean z11, boolean z12) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(x(), A(z11, z12));
        animatorSet.start();
    }

    private void D(Context context) {
        this.f22816a = new ImageView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(y(), z());
        animatorSet.start();
    }

    private void F(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.SwipeButton, i11, i12);
        try {
            try {
                this.f22826p = (int) typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_button_image_width, -2.0f);
                this.f22827q = (int) typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_button_image_height, -2.0f);
                this.f22829s = typedArrayObtainStyledAttributes.getBoolean(r.SwipeButton_button_trail_enabled, false);
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(r.SwipeButton_inner_text_background);
                if (drawable != null) {
                    this.f22820e.setBackground(drawable);
                }
                L();
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(r.SwipeButton_button_background);
                this.f22831w = typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_button_left_padding, 0.0f);
                this.f22832x = typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_button_top_padding, 0.0f);
                this.f22833y = typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_button_right_padding, 0.0f);
                this.f22834z = typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_button_bottom_padding, 0.0f);
                this.f22821f = typedArrayObtainStyledAttributes.getDrawable(r.SwipeButton_button_image_disabled);
                this.f22822g = typedArrayObtainStyledAttributes.getDrawable(r.SwipeButton_button_image_enabled);
                Q(drawable2, typedArrayObtainStyledAttributes.getInt(r.SwipeButton_initial_state, 1));
                if (this.f22829s) {
                    w(context, this.f22820e, typedArrayObtainStyledAttributes.getDrawable(r.SwipeButton_button_trail_drawable), drawable2);
                }
                R(typedArrayObtainStyledAttributes.getText(r.SwipeButton_inner_text), typedArrayObtainStyledAttributes.getColor(r.SwipeButton_inner_text_color, -1), a0.b(typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_inner_text_size, 0.0f), context), new RectF(typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_inner_text_left_padding, 0.0f), typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_inner_text_top_padding, 0.0f), typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_inner_text_right_padding, 0.0f), typedArrayObtainStyledAttributes.getDimension(r.SwipeButton_inner_text_bottom_padding, 0.0f)));
                this.f22830v = typedArrayObtainStyledAttributes.getBoolean(r.SwipeButton_has_activate_state, true);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void G(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f22830v = true;
        t(context);
        v(context);
        D(context);
        if (attributeSet != null) {
            F(context, attributeSet, i11, i12);
        }
        com.tplink.hellotp.ui.f fVar = new com.tplink.hellotp.ui.f();
        this.f22825o = fVar;
        setOnTouchListener(fVar);
        u(getButtonTouchListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J(MotionEvent motionEvent, View view) {
        return motionEvent.getX() > view.getX() + ((float) view.getWidth());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        z().start();
    }

    private void L() {
        int height = this.f22826p;
        if (height == -2) {
            height = this.f22820e.getHeight();
        }
        ViewGroup.LayoutParams layoutParams = this.f22820e.getLayoutParams();
        layoutParams.width = height;
        this.f22820e.setLayoutParams(layoutParams);
    }

    private void M() {
        this.f22819d.setAlpha(1.0f);
        this.f22818c = false;
        setButtonStateNotAnimated(false);
        L();
    }

    private void N() {
        this.f22819d.setAlpha(1.0f);
        this.f22818c = true;
        setButtonStateNotAnimated(true);
        L();
    }

    private void O() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13, -1);
        this.f22820e.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        if (this.f22829s) {
            this.f22828r.setVisibility(0);
            this.f22828r.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.f22816a.getX() + (this.f22816a.getWidth() / 3)), this.f22820e.getHeight()));
        }
    }

    private void Q(Drawable drawable, int i11) {
        if (drawable != null) {
            this.f22816a.setBackground(drawable);
        }
        this.f22816a.setPadding((int) this.f22831w, (int) this.f22832x, (int) this.f22833y, (int) this.f22834z);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f22826p, this.f22827q);
        layoutParams.addRule(13, -1);
        layoutParams.addRule(15, -1);
        if (i11 == 0) {
            this.f22816a.setImageDrawable(this.f22822g);
            this.f22818c = true;
        } else {
            this.f22816a.setImageDrawable(this.f22821f);
            this.f22818c = false;
        }
        addView(this.f22816a, layoutParams);
    }

    private void R(CharSequence charSequence, int i11, float f11, RectF rectF) {
        this.f22819d.setText(charSequence);
        this.f22819d.setTextColor(i11);
        if (f11 != 0.0f) {
            this.f22819d.setTextSize(f11);
        } else {
            this.f22819d.setTextSize(12.0f);
        }
        this.f22819d.setPadding((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    private View.OnTouchListener getButtonTouchListener() {
        return new a();
    }

    private void setButtonStateNotAnimated(boolean z11) {
        this.f22816a.setImageDrawable(z11 ? this.f22822g : this.f22821f);
        this.f22816a.setPadding((int) this.f22831w, (int) this.f22832x, (int) this.f22833y, (int) this.f22834z);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f22826p, this.f22827q);
        layoutParams.addRule(13, -1);
        layoutParams.addRule(15, -1);
        int width = getWidth();
        int width2 = this.f22816a.getWidth();
        if (width == 0) {
            width2 = 0;
        }
        this.f22816a.setX((width / 2.0f) - (width2 / 2.0f));
        this.f22816a.setLayoutParams(layoutParams);
    }

    private void t(Context context) {
        this.f22820e = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13, -1);
        addView(this.f22820e, layoutParams);
    }

    private void v(Context context) {
        TextView textView = new TextView(context);
        this.f22819d = textView;
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        this.f22820e.addView(this.f22819d, layoutParams);
    }

    private void w(Context context, ViewGroup viewGroup, Drawable drawable, Drawable drawable2) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.f22828r = linearLayout;
        if (drawable != null) {
            linearLayout.setBackground(drawable);
        } else {
            linearLayout.setBackground(drawable2);
        }
        this.f22828r.setGravity(GravityCompat.START);
        this.f22828r.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13, -1);
        viewGroup.addView(this.f22828r, layoutParams);
    }

    private AnimatorSet x() {
        int height = this.f22826p;
        if (height == -2) {
            height = this.f22820e.getHeight();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f22820e.getWidth(), height);
        valueAnimatorOfInt.addUpdateListener(new d(valueAnimatorOfInt));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt);
        return animatorSet;
    }

    private AnimatorSet y() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f22820e.getX(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(valueAnimatorOfFloat));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f22820e.getWidth(), getWidth());
        valueAnimatorOfInt.addUpdateListener(new c(valueAnimatorOfInt));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
        return animatorSet;
    }

    private AnimatorSet z() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f22816a.getX(), 0.0f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new e(valueAnimatorOfFloat));
        valueAnimatorOfFloat.addListener(new f());
        valueAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f22819d, AppEnvironment.ALPHA, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat);
        return animatorSet;
    }

    public boolean H() {
        return this.f22818c;
    }

    public boolean I() {
        return this.f22820e.getWidth() > this.f22816a.getWidth();
    }

    public void S(boolean z11) {
        if (z11) {
            N();
        } else {
            M();
        }
    }

    public void T(boolean z11, boolean z12, boolean z13) {
        if (z12) {
            if (z11) {
                E();
                return;
            } else {
                C(false, z13);
                return;
            }
        }
        setButtonStateNotAnimated(false);
        if (!z11) {
            L();
        } else {
            O();
            K();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.f22820e.setBackground(drawable);
    }

    public void setButtonBackground(Drawable drawable) {
        if (drawable != null) {
            this.f22816a.setBackground(drawable);
        }
    }

    public void setCenterTextColor(Context context, int i11) {
        this.f22819d.setTextColor(context.getResources().getColor(i11));
    }

    public void setDisabledDrawable(Drawable drawable) {
        this.f22821f = drawable;
        if (this.f22818c) {
            return;
        }
        this.f22816a.setImageDrawable(drawable);
    }

    public void setEnabledDrawable(Drawable drawable) {
        this.f22822g = drawable;
        if (this.f22818c) {
            this.f22816a.setImageDrawable(drawable);
        }
    }

    public void setHasActivationState(boolean z11) {
        this.f22830v = z11;
    }

    public void setInnerTextPadding(int i11, int i12, int i13, int i14) {
        this.f22819d.setPadding(i11, i12, i13, i14);
    }

    public void setOnStateChangeListener(ao.a aVar) {
        this.f22823i = aVar;
    }

    public void setOnSwipeActiveListener(ao.b bVar) {
        this.f22824k = bVar;
    }

    public void setSlidingButtonBackground(Drawable drawable) {
        this.f22820e.setBackground(drawable);
    }

    public void setSwipeButtonPadding(int i11, int i12, int i13, int i14) {
        this.f22816a.setPadding(i11, i12, i13, i14);
    }

    public void setText(String str) {
        this.f22819d.setText(str);
    }

    public void setTrailBackground(@NonNull Drawable drawable) {
        if (this.f22829s) {
            this.f22828r.setBackground(drawable);
        }
    }

    public void u(View.OnTouchListener onTouchListener) {
        com.tplink.hellotp.ui.f fVar = this.f22825o;
        if (fVar != null) {
            fVar.a(onTouchListener);
        }
    }

    public SwipeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22829s = false;
        G(context, attributeSet, 0, 0);
    }

    public SwipeButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22829s = false;
        G(context, attributeSet, i11, 0);
    }
}
