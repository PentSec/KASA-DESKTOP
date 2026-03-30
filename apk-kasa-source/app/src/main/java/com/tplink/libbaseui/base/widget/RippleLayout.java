package com.tplink.libbaseui.base.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class RippleLayout extends RelativeLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f64713w = rz.d.ripple_color;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f64717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f64718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64720g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64721i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f64722k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f64723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f64724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AnimatorSet f64725q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList<Animator> f64726r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RelativeLayout.LayoutParams f64727s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DisplayMetrics f64728v;

    private class a extends View {
        public a(Context context) {
            super(context);
            setVisibility(4);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            canvas.drawCircle(RippleLayout.this.f64718e, RippleLayout.this.f64718e, RippleLayout.this.f64718e - RippleLayout.this.f64714a, RippleLayout.this.f64724p);
        }
    }

    public RippleLayout(Context context) {
        super(context);
        int iA = z70.t.a(getContext(), 1.5f);
        this.f64714a = iA;
        this.f64715b = 0;
        this.f64717d = iA;
        this.f64718e = 0;
        this.f64719f = 1900;
        this.f64720g = 2;
        this.f64722k = 1.8f;
        this.f64723o = false;
        this.f64724p = new Paint();
        this.f64725q = new AnimatorSet();
        this.f64726r = new ArrayList<>();
        g(context, null);
    }

    private void d(a aVar, int i11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(aVar, "scaleX", 1.0f, this.f64722k);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setStartDelay(this.f64721i * i11);
        objectAnimatorOfFloat.setDuration(this.f64719f);
        this.f64726r.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(aVar, "scaleY", 1.0f, this.f64722k);
        objectAnimatorOfFloat2.setRepeatMode(1);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setStartDelay(this.f64721i * i11);
        objectAnimatorOfFloat2.setDuration(this.f64719f);
        this.f64726r.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(aVar, AppEnvironment.ALPHA, 0.3f, 0.0f);
        objectAnimatorOfFloat3.setRepeatMode(1);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setStartDelay(i11 * this.f64721i);
        objectAnimatorOfFloat3.setDuration(this.f64719f);
        this.f64726r.add(objectAnimatorOfFloat3);
    }

    private void e() {
        this.f64721i = 500;
    }

    private void f() {
        e();
        h();
        for (int i11 = 0; i11 < this.f64720g; i11++) {
            a aVar = new a(getContext());
            addView(aVar, this.f64727s);
            aVar.setAlpha(0.3f);
            d(aVar, i11);
        }
        this.f64725q.playTogether(this.f64726r);
    }

    private void g(Context context, AttributeSet attributeSet) {
        this.f64728v = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(this.f64728v);
        this.f64718e = z70.t.a(getContext(), 27.0f);
        this.f64717d = this.f64714a;
        this.f64716c = getResources().getColor(f64713w);
        if (isInEditMode()) {
            return;
        }
        if (attributeSet != null) {
            k(context, attributeSet);
        }
        i();
        j();
        f();
    }

    private void h() {
        this.f64725q.setDuration(this.f64719f);
        this.f64725q.setInterpolator(new AccelerateDecelerateInterpolator());
    }

    private void i() {
        Paint paint = new Paint();
        this.f64724p = paint;
        paint.setAntiAlias(true);
        this.f64724p.setStyle(Paint.Style.STROKE);
        this.f64724p.setStrokeWidth(this.f64717d);
        this.f64717d = 0.0f;
        this.f64724p.setColor(this.f64716c);
    }

    private void j() {
        int i11 = (int) ((this.f64718e + this.f64717d) * 2.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i11, i11);
        this.f64727s = layoutParams;
        layoutParams.addRule(13, -1);
    }

    private void k(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.RippleLayout);
        this.f64716c = typedArrayObtainStyledAttributes.getColor(rz.k.RippleLayout_colors, getResources().getColor(f64713w));
        this.f64717d = typedArrayObtainStyledAttributes.getDimension(rz.k.RippleLayout_strokeWidth, this.f64714a);
        this.f64718e = typedArrayObtainStyledAttributes.getDimension(rz.k.RippleLayout_speradius, this.f64715b);
        this.f64719f = typedArrayObtainStyledAttributes.getInt(rz.k.RippleLayout_duration, 1900);
        this.f64720g = typedArrayObtainStyledAttributes.getInt(rz.k.RippleLayout_rippleNums, 2);
        this.f64722k = typedArrayObtainStyledAttributes.getFloat(rz.k.RippleLayout_scale, 1.8f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof a) {
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
                childAt.setAlpha(0.3f);
                childAt.setVisibility(4);
            }
        }
    }

    private void n() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof a) {
                childAt.setVisibility(0);
            }
        }
    }

    public boolean l() {
        return this.f64723o;
    }

    public void o() {
        if (l()) {
            return;
        }
        n();
        this.f64725q.start();
        this.f64723o = true;
    }

    public void p() {
        if (l()) {
            m();
            this.f64725q.end();
            this.f64723o = false;
        }
    }

    public void setmRippleColor(int i11) {
        this.f64716c = i11;
    }

    public RippleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int iA = z70.t.a(getContext(), 1.5f);
        this.f64714a = iA;
        this.f64715b = 0;
        this.f64717d = iA;
        this.f64718e = 0;
        this.f64719f = 1900;
        this.f64720g = 2;
        this.f64722k = 1.8f;
        this.f64723o = false;
        this.f64724p = new Paint();
        this.f64725q = new AnimatorSet();
        this.f64726r = new ArrayList<>();
        g(context, attributeSet);
    }

    public RippleLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int iA = z70.t.a(getContext(), 1.5f);
        this.f64714a = iA;
        this.f64715b = 0;
        this.f64717d = iA;
        this.f64718e = 0;
        this.f64719f = 1900;
        this.f64720g = 2;
        this.f64722k = 1.8f;
        this.f64723o = false;
        this.f64724p = new Paint();
        this.f64725q = new AnimatorSet();
        this.f64726r = new ArrayList<>();
        g(context, attributeSet);
    }
}
