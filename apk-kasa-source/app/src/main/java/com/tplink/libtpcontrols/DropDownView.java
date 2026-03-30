package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes6.dex */
public class DropDownView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private View f68114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private View f68115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f68116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearLayout f68117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f68118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f68119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TransitionSet f68120g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TransitionSet f68121i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ObjectAnimator f68122k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f68124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68126r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final View.OnClickListener f68127s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final View.OnClickListener f68128v;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            DropDownView.this.f68119f.setVisibility(8);
            DropDownView.this.f68119f.setAlpha(1.0f);
        }
    }

    class b extends e {
        b() {
        }

        @Override // com.tplink.libtpcontrols.DropDownView.e, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            super.onTransitionEnd(transition);
            DropDownView.this.f68123o = false;
        }

        @Override // com.tplink.libtpcontrols.DropDownView.e, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            super.onTransitionStart(transition);
            DropDownView.this.f68123o = true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DropDownView.this.f68118e) {
                DropDownView.this.h();
            } else {
                DropDownView.this.j();
            }
        }
    }

    public interface d {
        void a();

        void b();
    }

    public DropDownView(Context context) {
        super(context);
        this.f68127s = new c();
        this.f68128v = new View.OnClickListener() { // from class: com.tplink.libtpcontrols.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f68623a.n(view);
            }
        };
        l(context, null);
    }

    @TargetApi(19)
    private void e() {
        this.f68122k.start();
        TransitionManager.beginDelayedTransition(this.f68117d, this.f68121i);
    }

    @TargetApi(19)
    private void f() {
        TransitionManager.beginDelayedTransition(this, this.f68120g);
    }

    private void g() {
        this.f68117d = (LinearLayout) findViewById(i.drop_down_container);
        this.f68119f = findViewById(i.empty_drop_down_space);
        this.f68116c = (ViewGroup) findViewById(i.drop_down_header);
    }

    @TargetApi(19)
    private TransitionSet i() {
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.addTarget(this.f68117d);
        Fade fade = new Fade();
        fade.addTarget(this.f68119f);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(changeBounds);
        transitionSet.addTransition(fade);
        transitionSet.setInterpolator((TimeInterpolator) new AccelerateDecelerateInterpolator());
        transitionSet.addListener((Transition.TransitionListener) new b());
        return transitionSet;
    }

    private void k(Context context, AttributeSet attributeSet) {
        if (context != null && attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, n.DropDownView, 0, 0);
            try {
                this.f68125q = typedArrayObtainStyledAttributes.getColor(n.DropDownView_containerBackgroundColor, ContextCompat.getColor(context, f.dDVColorPrimary));
                this.f68126r = typedArrayObtainStyledAttributes.getColor(n.DropDownView_overlayColor, ContextCompat.getColor(context, f.dDVTransparentGray));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        if (this.f68125q == 0) {
            this.f68125q = ContextCompat.getColor(context, f.dDVColorPrimary);
        }
        if (this.f68126r == 0) {
            this.f68126r = ContextCompat.getColor(context, f.dDVTransparentGray);
        }
    }

    private void l(Context context, AttributeSet attributeSet) {
        k(context, attributeSet);
        View.inflate(getContext(), j.view_ddv_drop_down, this);
        g();
        p();
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        h();
    }

    private void o() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f68119f, (Property<View, Float>) View.ALPHA, 0.0f);
        this.f68122k = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f68122k.setInterpolator(new AccelerateInterpolator());
        this.f68122k.addListener(new a());
        this.f68120g = i();
        TransitionSet transitionSetI = i();
        this.f68121i = transitionSetI;
        transitionSetI.setDuration(250L);
    }

    private void p() {
        this.f68119f.setOnClickListener(this.f68128v);
        this.f68116c.setOnClickListener(this.f68127s);
        this.f68117d.setBackgroundColor(this.f68125q);
        this.f68116c.setBackgroundColor(this.f68125q);
        this.f68119f.setBackgroundColor(this.f68126r);
    }

    @Nullable
    public d getDropDownListener() {
        return this.f68124p;
    }

    public void h() {
        if (!this.f68118e || this.f68123o || this.f68114a == null) {
            return;
        }
        e();
        this.f68114a.setVisibility(8);
        d dVar = this.f68124p;
        if (dVar != null) {
            dVar.b();
        }
        this.f68118e = false;
    }

    public void j() {
        if (this.f68118e || this.f68123o || this.f68114a == null) {
            return;
        }
        f();
        d dVar = this.f68124p;
        if (dVar != null) {
            dVar.a();
        }
        this.f68119f.setVisibility(0);
        this.f68114a.setVisibility(0);
        this.f68118e = true;
    }

    public boolean m() {
        return this.f68118e;
    }

    public void setDropDownListener(d dVar) {
        this.f68124p = dVar;
    }

    public void setExpandedView(@NonNull View view) {
        this.f68114a = view;
        if (this.f68117d.getChildCount() > 1) {
            for (int i11 = 1; i11 < this.f68117d.getChildCount(); i11++) {
                this.f68117d.removeViewAt(i11);
            }
        }
        this.f68117d.addView(view);
        view.setVisibility(this.f68118e ? 0 : 8);
    }

    public void setHeaderView(@NonNull View view) {
        this.f68115b = view;
        if (this.f68116c.getChildCount() > 0) {
            for (int i11 = 0; i11 < this.f68116c.getChildCount(); i11++) {
                this.f68116c.removeViewAt(i11);
            }
        }
        this.f68116c.addView(view);
    }

    public DropDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68127s = new c();
        this.f68128v = new View.OnClickListener() { // from class: com.tplink.libtpcontrols.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f68623a.n(view);
            }
        };
        l(context, attributeSet);
    }

    public DropDownView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68127s = new c();
        this.f68128v = new View.OnClickListener() { // from class: com.tplink.libtpcontrols.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f68623a.n(view);
            }
        };
        l(context, attributeSet);
    }

    @TargetApi(19)
    static class e implements Transition.TransitionListener {
        e() {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
