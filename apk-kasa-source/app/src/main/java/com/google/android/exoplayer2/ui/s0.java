package com.google.android.exoplayer2.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
/* JADX INFO: loaded from: classes.dex */
final class s0 {
    private boolean A;
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StyledPlayerControlView f6279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final View f6280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final ViewGroup f6287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final View f6288j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View f6289k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AnimatorSet f6290l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f6291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f6292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f6293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f6294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ValueAnimator f6295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f6296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f6297s = new Runnable() { // from class: com.google.android.exoplayer2.ui.f0
        @Override // java.lang.Runnable
        public final void run() {
            this.f6264a.c0();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f6298t = new Runnable() { // from class: com.google.android.exoplayer2.ui.l0
        @Override // java.lang.Runnable
        public final void run() {
            this.f6272a.D();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f6299u = new Runnable() { // from class: com.google.android.exoplayer2.ui.m0
        @Override // java.lang.Runnable
        public final void run() {
            this.f6273a.H();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f6300v = new Runnable() { // from class: com.google.android.exoplayer2.ui.n0
        @Override // java.lang.Runnable
        public final void run() {
            this.f6274a.G();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f6301w = new Runnable() { // from class: com.google.android.exoplayer2.ui.o0
        @Override // java.lang.Runnable
        public final void run() {
            this.f6275a.E();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View.OnLayoutChangeListener f6302x = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.p0
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f6276a.R(view, i11, i12, i13, i14, i15, i16, i17, i18);
        }
    };
    private boolean C = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6304z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List<View> f6303y = new ArrayList();

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (s0.this.f6280b != null) {
                s0.this.f6280b.setVisibility(4);
            }
            if (s0.this.f6281c != null) {
                s0.this.f6281c.setVisibility(4);
            }
            if (s0.this.f6283e != null) {
                s0.this.f6283e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            if (!(s0.this.f6288j instanceof DefaultTimeBar) || s0.this.A) {
                return;
            }
            ((DefaultTimeBar) s0.this.f6288j).g(250L);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            if (s0.this.f6280b != null) {
                s0.this.f6280b.setVisibility(0);
            }
            if (s0.this.f6281c != null) {
                s0.this.f6281c.setVisibility(0);
            }
            if (s0.this.f6283e != null) {
                s0.this.f6283e.setVisibility(s0.this.A ? 0 : 4);
            }
            if (!(s0.this.f6288j instanceof DefaultTimeBar) || s0.this.A) {
                return;
            }
            ((DefaultTimeBar) s0.this.f6288j).t(250L);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StyledPlayerControlView f6307a;

        c(final StyledPlayerControlView val$styledPlayerControlView) {
            this.f6307a = val$styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s0.this.Z(1);
            if (s0.this.B) {
                this.f6307a.post(s0.this.f6297s);
                s0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s0.this.Z(3);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StyledPlayerControlView f6309a;

        d(final StyledPlayerControlView val$styledPlayerControlView) {
            this.f6309a = val$styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s0.this.Z(2);
            if (s0.this.B) {
                this.f6309a.post(s0.this.f6297s);
                s0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s0.this.Z(3);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StyledPlayerControlView f6311a;

        e(final StyledPlayerControlView val$styledPlayerControlView) {
            this.f6311a = val$styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s0.this.Z(2);
            if (s0.this.B) {
                this.f6311a.post(s0.this.f6297s);
                s0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s0.this.Z(3);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s0.this.Z(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s0.this.Z(4);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s0.this.Z(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s0.this.Z(4);
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (s0.this.f6284f != null) {
                s0.this.f6284f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            if (s0.this.f6286h != null) {
                s0.this.f6286h.setVisibility(0);
                s0.this.f6286h.setTranslationX(s0.this.f6286h.getWidth());
                s0.this.f6286h.scrollTo(s0.this.f6286h.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: StyledPlayerControlViewLayoutManager.java */
    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (s0.this.f6286h != null) {
                s0.this.f6286h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            if (s0.this.f6284f != null) {
                s0.this.f6284f.setVisibility(0);
            }
        }
    }

    public s0(StyledPlayerControlView styledPlayerControlView) {
        this.f6279a = styledPlayerControlView;
        this.f6280b = styledPlayerControlView.findViewById(n.exo_controls_background);
        this.f6281c = (ViewGroup) styledPlayerControlView.findViewById(n.exo_center_controls);
        this.f6283e = (ViewGroup) styledPlayerControlView.findViewById(n.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(n.exo_bottom_bar);
        this.f6282d = viewGroup;
        this.f6287i = (ViewGroup) styledPlayerControlView.findViewById(n.exo_time);
        View viewFindViewById = styledPlayerControlView.findViewById(n.exo_progress);
        this.f6288j = viewFindViewById;
        this.f6284f = (ViewGroup) styledPlayerControlView.findViewById(n.exo_basic_controls);
        this.f6285g = (ViewGroup) styledPlayerControlView.findViewById(n.exo_extra_controls);
        this.f6286h = (ViewGroup) styledPlayerControlView.findViewById(n.exo_extra_controls_scroll_view);
        View viewFindViewById2 = styledPlayerControlView.findViewById(n.exo_overflow_show);
        this.f6289k = viewFindViewById2;
        View viewFindViewById3 = styledPlayerControlView.findViewById(n.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6277a.T(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6277a.T(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.r0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f6278a.J(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.g0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f6266a.K(valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = styledPlayerControlView.getResources();
        int i11 = k.exo_styled_bottom_bar_height;
        float dimension = resources.getDimension(i11) - resources.getDimension(k.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(i11);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f6290l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(styledPlayerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(N(0.0f, dimension, viewFindViewById)).with(N(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f6291m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(styledPlayerControlView));
        animatorSet2.play(N(dimension, dimension2, viewFindViewById)).with(N(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f6292n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(styledPlayerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(N(0.0f, dimension2, viewFindViewById)).with(N(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f6293o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(N(dimension, 0.0f, viewFindViewById)).with(N(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f6294p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(N(dimension2, 0.0f, viewFindViewById)).with(N(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f6295q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.j0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f6270a.L(valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f6296r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.k0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f6271a.M(valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    private static int B(@Nullable View v11) {
        if (v11 == null) {
            return 0;
        }
        int width = v11.getWidth();
        ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f6292n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        Z(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f6290l.start();
        U(this.f6299u, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.f6291m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f6280b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = this.f6281c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = this.f6283e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f6280b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = this.f6281c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = this.f6283e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(ValueAnimator valueAnimator) {
        y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(ValueAnimator valueAnimator) {
        y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private static ObjectAnimator N(float startValue, float endValue, View target) {
        return ObjectAnimator.ofFloat(target, "translationY", startValue, endValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(View v11, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        boolean zE0 = e0();
        if (this.A != zE0) {
            this.A = zE0;
            v11.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6268a.d0();
                }
            });
        }
        boolean z11 = right - left != oldRight - oldLeft;
        if (this.A || !z11) {
            return;
        }
        v11.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6269a.S();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        int i11;
        if (this.f6284f == null || this.f6285g == null) {
            return;
        }
        int width = (this.f6279a.getWidth() - this.f6279a.getPaddingLeft()) - this.f6279a.getPaddingRight();
        while (true) {
            if (this.f6285g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f6285g.getChildCount() - 2;
            View childAt = this.f6285g.getChildAt(childCount);
            this.f6285g.removeViewAt(childCount);
            this.f6284f.addView(childAt, 0);
        }
        View view = this.f6289k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iB = B(this.f6287i);
        int childCount2 = this.f6284f.getChildCount() - 1;
        for (int i12 = 0; i12 < childCount2; i12++) {
            iB += B(this.f6284f.getChildAt(i12));
        }
        if (iB <= width) {
            ViewGroup viewGroup = this.f6286h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f6296r.isStarted()) {
                return;
            }
            this.f6295q.cancel();
            this.f6296r.start();
            return;
        }
        View view2 = this.f6289k;
        if (view2 != null) {
            view2.setVisibility(0);
            iB += B(this.f6289k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = this.f6284f.getChildAt(i13);
            iB -= B(childAt2);
            arrayList.add(childAt2);
            if (iB <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f6284f.removeViews(0, arrayList.size());
        for (i11 = 0; i11 < arrayList.size(); i11++) {
            this.f6285g.addView((View) arrayList.get(i11), this.f6285g.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(View v11) {
        W();
        if (v11.getId() == n.exo_overflow_show) {
            this.f6295q.start();
        } else if (v11.getId() == n.exo_overflow_hide) {
            this.f6296r.start();
        }
    }

    private void U(Runnable runnable, long interval) {
        if (interval >= 0) {
            this.f6279a.postDelayed(runnable, interval);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(int uxState) {
        int i11 = this.f6304z;
        this.f6304z = uxState;
        if (uxState == 2) {
            this.f6279a.setVisibility(8);
        } else if (i11 == 2) {
            this.f6279a.setVisibility(0);
        }
        if (i11 != uxState) {
            this.f6279a.k0();
        }
    }

    private boolean a0(View button) {
        int id2 = button.getId();
        return id2 == n.exo_bottom_bar || id2 == n.exo_prev || id2 == n.exo_next || id2 == n.exo_rew || id2 == n.exo_rew_with_amount || id2 == n.exo_ffwd || id2 == n.exo_ffwd_with_amount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        if (!this.C) {
            Z(0);
            W();
            return;
        }
        int i11 = this.f6304z;
        if (i11 == 1) {
            this.f6293o.start();
        } else if (i11 == 2) {
            this.f6294p.start();
        } else if (i11 == 3) {
            this.B = true;
        } else if (i11 == 4) {
            return;
        }
        W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        ViewGroup viewGroup = this.f6283e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.A ? 0 : 4);
        }
        View view = this.f6288j;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f6279a.getResources().getDimensionPixelSize(k.exo_styled_progress_margin_bottom);
            if (this.A) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f6288j.setLayoutParams(marginLayoutParams);
            View view2 = this.f6288j;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.A) {
                    defaultTimeBar.h(true);
                } else {
                    int i11 = this.f6304z;
                    if (i11 == 1) {
                        defaultTimeBar.h(false);
                    } else if (i11 != 3) {
                        defaultTimeBar.s();
                    }
                }
            }
        }
        for (View view3 : this.f6303y) {
            view3.setVisibility((this.A && a0(view3)) ? 4 : 0);
        }
    }

    private boolean e0() {
        int width = (this.f6279a.getWidth() - this.f6279a.getPaddingLeft()) - this.f6279a.getPaddingRight();
        int height = (this.f6279a.getHeight() - this.f6279a.getPaddingBottom()) - this.f6279a.getPaddingTop();
        int iB = B(this.f6281c);
        ViewGroup viewGroup = this.f6281c;
        int paddingLeft = iB - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f6281c.getPaddingRight() : 0);
        int iZ = z(this.f6281c);
        ViewGroup viewGroup2 = this.f6281c;
        return width <= Math.max(paddingLeft, B(this.f6287i) + B(this.f6289k)) || height <= (iZ - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f6281c.getPaddingBottom() : 0)) + (z(this.f6282d) * 2);
    }

    private void y(float animatedValue) {
        if (this.f6286h != null) {
            this.f6286h.setTranslationX((int) (r0.getWidth() * (1.0f - animatedValue)));
        }
        ViewGroup viewGroup = this.f6287i;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f - animatedValue);
        }
        ViewGroup viewGroup2 = this.f6284f;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - animatedValue);
        }
    }

    private static int z(@Nullable View v11) {
        if (v11 == null) {
            return 0;
        }
        int height = v11.getHeight();
        ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public boolean A(@Nullable View button) {
        return button != null && this.f6303y.contains(button);
    }

    public void C() {
        int i11 = this.f6304z;
        if (i11 == 3 || i11 == 2) {
            return;
        }
        V();
        if (!this.C) {
            E();
        } else if (this.f6304z == 1) {
            H();
        } else {
            D();
        }
    }

    public void F() {
        int i11 = this.f6304z;
        if (i11 == 3 || i11 == 2) {
            return;
        }
        V();
        E();
    }

    public boolean I() {
        return this.f6304z == 0 && this.f6279a.j0();
    }

    public void O() {
        this.f6279a.addOnLayoutChangeListener(this.f6302x);
    }

    public void P() {
        this.f6279a.removeOnLayoutChangeListener(this.f6302x);
    }

    public void Q(boolean changed, int left, int top, int right, int bottom) {
        View view = this.f6280b;
        if (view != null) {
            view.layout(0, 0, right - left, bottom - top);
        }
    }

    public void V() {
        this.f6279a.removeCallbacks(this.f6301w);
        this.f6279a.removeCallbacks(this.f6298t);
        this.f6279a.removeCallbacks(this.f6300v);
        this.f6279a.removeCallbacks(this.f6299u);
    }

    public void W() {
        if (this.f6304z == 3) {
            return;
        }
        V();
        int showTimeoutMs = this.f6279a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.C) {
                U(this.f6301w, showTimeoutMs);
            } else if (this.f6304z == 1) {
                U(this.f6299u, 2000L);
            } else {
                U(this.f6300v, showTimeoutMs);
            }
        }
    }

    public void X(boolean animationEnabled) {
        this.C = animationEnabled;
    }

    public void Y(@Nullable View button, boolean showButton) {
        if (button == null) {
            return;
        }
        if (!showButton) {
            button.setVisibility(8);
            this.f6303y.remove(button);
            return;
        }
        if (this.A && a0(button)) {
            button.setVisibility(4);
        } else {
            button.setVisibility(0);
        }
        this.f6303y.add(button);
    }

    public void b0() {
        if (!this.f6279a.j0()) {
            this.f6279a.setVisibility(0);
            this.f6279a.u0();
            this.f6279a.p0();
        }
        c0();
    }
}
