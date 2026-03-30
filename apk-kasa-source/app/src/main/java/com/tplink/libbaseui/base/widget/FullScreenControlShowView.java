package com.tplink.libbaseui.base.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class FullScreenControlShowView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f64535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f64536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f64537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f64538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f64539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f64540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f64541g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64542i;

    public FullScreenControlShowView(Context context) {
        this(context, null);
    }

    private void d() {
        if (this.f64540f) {
            return;
        }
        if (this.f64536b) {
            g(this);
        } else {
            f(this);
        }
        this.f64536b = !this.f64536b;
        this.f64541g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        LinearLayout linearLayout = (LinearLayout) getChildAt(1);
        LinearLayout linearLayout2 = (LinearLayout) getChildAt(0);
        if (linearLayout.getHeight() != 0) {
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, linearLayout.getHeight()));
        }
    }

    public void f(View view) {
        ObjectAnimator objectAnimatorOfFloat = n00.a.d(getContext()) ? ObjectAnimator.ofFloat(view, "translationX", -r0, 0.0f) : ObjectAnimator.ofFloat(view, "translationX", getMeasuredWidth() - this.f64535a.getMeasuredWidth(), 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.addListener(new b());
        objectAnimatorOfFloat.start();
    }

    public void g(View view) {
        ObjectAnimator objectAnimatorOfFloat = n00.a.d(getContext()) ? ObjectAnimator.ofFloat(view, "translationX", 0.0f, -r0) : ObjectAnimator.ofFloat(view, "translationX", 0.0f, getMeasuredWidth() - this.f64535a.getMeasuredWidth());
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.addListener(new a());
        objectAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == rz.f.layout_operation) {
            d();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i11;
        int action = motionEvent.getAction();
        int x11 = (int) motionEvent.getX();
        if (action != 0) {
            if (action == 1) {
                if (this.f64541g && Math.abs(x11 - this.f64542i) > 5 && ((x11 > (i11 = this.f64542i) && this.f64536b) || (x11 < i11 && !this.f64536b))) {
                    d();
                }
                this.f64541g = false;
            }
        } else if (x11 > 0 && x11 < this.f64535a.getMeasuredWidth()) {
            this.f64541g = true;
            this.f64542i = x11;
        }
        return super.onTouchEvent(motionEvent);
    }

    public FullScreenControlShowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FullScreenControlShowView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64536b = true;
        this.f64540f = false;
        this.f64541g = false;
        LayoutInflater.from(context).inflate(rz.g.view_full_screen_control_show, (ViewGroup) this, true);
        this.f64535a = findViewById(rz.f.layout_operation);
        this.f64537c = findViewById(rz.f.view_open);
        this.f64538d = findViewById(rz.f.view_close);
        this.f64539e = findViewById(rz.f.iv_right_arrow);
        this.f64535a.setOnClickListener(this);
        post(new Runnable() { // from class: com.tplink.libbaseui.base.widget.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f64837a.e();
            }
        });
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FullScreenControlShowView.this.f64540f = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FullScreenControlShowView.this.f64540f = true;
            FullScreenControlShowView.this.f64539e.animate().setDuration(500L).rotationY(180.0f).start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FullScreenControlShowView.this.f64540f = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FullScreenControlShowView.this.f64540f = true;
            FullScreenControlShowView.this.f64539e.animate().setDuration(500L).rotationY(0.0f).start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
