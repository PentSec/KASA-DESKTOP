package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class TPRippleBackground extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68516g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68517i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f68518k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AnimatorSet f68520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<Animator> f68521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RelativeLayout.LayoutParams f68522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<a> f68523s;

    private class a extends View {
        public a(Context context) {
            super(context);
            setVisibility(4);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float fMin = Math.min(getWidth(), getHeight()) / 2;
            canvas.drawCircle(fMin, fMin, fMin - TPRippleBackground.this.f68511b, TPRippleBackground.this.f68518k);
        }
    }

    public TPRippleBackground(Context context) {
        super(context);
        this.f68519o = false;
        this.f68523s = new ArrayList<>();
    }

    private void c(Context context, AttributeSet attributeSet) {
        if (isInEditMode()) {
            return;
        }
        if (attributeSet == null) {
            throw new IllegalArgumentException("Attributes should be provided to this view,");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPRippleBackground);
        this.f68510a = typedArrayObtainStyledAttributes.getColor(n.TPRippleBackground_rb_color, getResources().getColor(f.tp_rippelColor));
        this.f68511b = typedArrayObtainStyledAttributes.getDimension(n.TPRippleBackground_rb_strokeWidth, getResources().getDimension(g.tp_rippleStrokeWidth));
        this.f68512c = typedArrayObtainStyledAttributes.getDimension(n.TPRippleBackground_rb_radius, getResources().getDimension(g.tp_rippleRadius));
        this.f68513d = typedArrayObtainStyledAttributes.getInt(n.TPRippleBackground_rb_duration, 3000);
        this.f68514e = typedArrayObtainStyledAttributes.getInt(n.TPRippleBackground_rb_rippleAmount, 6);
        this.f68516g = typedArrayObtainStyledAttributes.getFloat(n.TPRippleBackground_rb_scale, 6.0f);
        this.f68517i = typedArrayObtainStyledAttributes.getInt(n.TPRippleBackground_rb_type, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f68515f = this.f68513d / this.f68514e;
        Paint paint = new Paint();
        this.f68518k = paint;
        paint.setAntiAlias(true);
        if (this.f68517i == 0) {
            this.f68511b = 0.0f;
            this.f68518k.setStyle(Paint.Style.FILL);
        } else {
            this.f68518k.setStyle(Paint.Style.STROKE);
        }
        this.f68518k.setColor(this.f68510a);
        float f11 = this.f68512c;
        float f12 = this.f68511b;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) ((f11 + f12) * 2.0f), (int) ((f11 + f12) * 2.0f));
        this.f68522r = layoutParams;
        layoutParams.addRule(13, -1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f68520p = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f68521q = new ArrayList<>();
        for (int i11 = 0; i11 < this.f68514e; i11++) {
            a aVar = new a(getContext());
            addView(aVar, this.f68522r);
            this.f68523s.add(aVar);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(aVar, "ScaleX", 1.0f, this.f68516g);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setStartDelay(this.f68515f * i11);
            objectAnimatorOfFloat.setDuration(this.f68513d);
            this.f68521q.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(aVar, "ScaleY", 1.0f, this.f68516g);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            objectAnimatorOfFloat2.setRepeatMode(1);
            objectAnimatorOfFloat2.setStartDelay(this.f68515f * i11);
            objectAnimatorOfFloat2.setDuration(this.f68513d);
            this.f68521q.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(aVar, "Alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat3.setRepeatCount(-1);
            objectAnimatorOfFloat3.setRepeatMode(1);
            objectAnimatorOfFloat3.setStartDelay(this.f68515f * i11);
            objectAnimatorOfFloat3.setDuration(this.f68513d);
            this.f68521q.add(objectAnimatorOfFloat3);
        }
        this.f68520p.playTogether(this.f68521q);
    }

    public boolean d() {
        return this.f68519o;
    }

    public void e() {
        if (d()) {
            return;
        }
        Iterator<a> it = this.f68523s.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(0);
        }
        this.f68520p.start();
        this.f68519o = true;
    }

    public void f() {
        if (d()) {
            Iterator<a> it = this.f68523s.iterator();
            while (it.hasNext()) {
                it.next().setVisibility(4);
            }
            this.f68520p.end();
            this.f68519o = false;
        }
    }

    public TPRippleBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68519o = false;
        this.f68523s = new ArrayList<>();
        c(context, attributeSet);
    }

    public TPRippleBackground(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68519o = false;
        this.f68523s = new ArrayList<>();
        c(context, attributeSet);
    }
}
