package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes6.dex */
public class TPSpeedTestLine extends AppCompatImageView {
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f68549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f68551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ObjectAnimator f68552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ObjectAnimator f68553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ObjectAnimator f68554g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68555i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68556k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68557o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f68558p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f68559q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f68560r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f68561s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f68562v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f68563w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f68564x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f68565y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f68566z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPSpeedTestLine.this.f68563w = true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPSpeedTestLine.this.b();
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPSpeedTestLine.this.b();
        }
    }

    public TPSpeedTestLine(Context context) {
        super(context);
        this.f68550c = -40.0f;
        this.f68551d = -20.0f;
        this.f68555i = -40.0f;
        this.f68563w = false;
        this.f68564x = false;
        this.f68565y = false;
        this.f68566z = false;
        this.A = false;
    }

    private void c() {
        Paint paint = new Paint(1);
        this.f68548a = paint;
        Context context = getContext();
        int i11 = f.common_tplink_green;
        paint.setColor(ContextCompat.getColor(context, i11));
        Paint paint2 = new Paint(1);
        this.f68549b = paint2;
        paint2.setColor(ContextCompat.getColor(getContext(), i11));
        this.f68549b.setStrokeWidth(this.f68560r);
        this.A = true;
    }

    private ObjectAnimator getDownAnimator() {
        if (this.f68553f == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "cyPoint", this.f68555i, this.f68556k);
            this.f68553f = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(800L);
            this.f68553f.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f68553f.setRepeatCount(-1);
            this.f68553f.addListener(new b());
        }
        return this.f68553f;
    }

    private ObjectAnimator getLineAnimator() {
        if (this.f68552e == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "cyLine", this.f68555i, this.f68556k);
            this.f68552e = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1000L);
            this.f68552e.setInterpolator(new LinearInterpolator());
            this.f68552e.addListener(new a());
        }
        return this.f68552e;
    }

    private ObjectAnimator getUpAnimator() {
        if (this.f68554g == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "cyPoint", this.f68556k, this.f68555i);
            this.f68554g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(800L);
            this.f68554g.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f68554g.setRepeatCount(-1);
            this.f68554g.addListener(new c());
        }
        return this.f68554g;
    }

    public void b() {
        this.f68550c = this.f68556k * 2.0f;
        postInvalidate();
    }

    public float getCyLine() {
        return this.f68551d;
    }

    public float getCyPoint() {
        return this.f68550c;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        float left = getLeft() + (this.f68557o / 2.0f);
        if (this.f68566z) {
            return;
        }
        if (this.f68565y) {
            canvas.drawCircle(left, this.f68556k * 2.0f, this.f68562v, this.f68548a);
        } else {
            canvas.drawCircle(left, this.f68550c, this.f68562v, this.f68548a);
        }
        if (this.f68564x) {
            canvas.drawLine(left, 0.0f, left, this.f68558p, this.f68549b);
        } else if (this.f68563w) {
            canvas.drawLine(left, 0.0f, left, this.f68558p, this.f68549b);
        } else {
            canvas.drawLine(left, 0.0f, left, this.f68551d, this.f68549b);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        c();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        qb0.a.d("widthSize ", size + "");
        setMeasuredDimension(size, size2);
        this.f68557o = (float) size;
        float f11 = (float) size2;
        this.f68558p = f11;
        this.f68556k = (-this.f68555i) + f11;
    }

    public void setCyLine(float f11) {
        this.f68551d = f11;
        postInvalidate();
    }

    public void setCyPoint(float f11) {
        this.f68550c = f11;
        postInvalidate();
    }

    public void setLineDrawed(boolean z11) {
        this.f68563w = z11;
        invalidate();
    }

    public void setLineFocusDrawed(boolean z11) {
        this.f68564x = z11;
        invalidate();
    }

    public void setPointFocusStop(boolean z11) {
        this.f68565y = z11;
        if (z11) {
            this.f68550c = this.f68556k * 2.0f;
            invalidate();
        }
    }

    public void setStopDrawing(boolean z11) {
        this.f68566z = z11;
    }

    public TPSpeedTestLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68550c = -40.0f;
        this.f68551d = -20.0f;
        this.f68555i = -40.0f;
        this.f68563w = false;
        this.f68564x = false;
        this.f68565y = false;
        this.f68566z = false;
        this.A = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPSpeedTestLine);
        int i11 = n.TPSpeedTestLine_sp_line_color;
        int i12 = f.common_tplink_green;
        this.f68559q = typedArrayObtainStyledAttributes.getColor(i11, ContextCompat.getColor(context, i12));
        this.f68561s = typedArrayObtainStyledAttributes.getColor(n.TPSpeedTestLine_sp_point_color, ContextCompat.getColor(context, i12));
        this.f68560r = typedArrayObtainStyledAttributes.getDimension(n.TPSpeedTestLine_sp_line_width, 10.0f);
        this.f68562v = typedArrayObtainStyledAttributes.getDimension(n.TPSpeedTestLine_sp_point_radius, 20.0f);
        typedArrayObtainStyledAttributes.recycle();
        float f11 = this.f68562v;
        this.f68550c = 0.0f - (f11 * 2.5f);
        this.f68551d = 0.0f - (this.f68560r * 2.5f);
        this.f68555i = 0.0f - (f11 * 2.5f);
    }
}
