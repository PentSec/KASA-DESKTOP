package com.tplink.libtpcontrols.tpcountview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.DrawableRes;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpcontrols.f;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleProgressImageView extends View {
    private Paint A;
    private Paint B;
    private boolean H;
    private Point I;
    private Point L;
    private Point M;
    private boolean M1;
    private float P;
    private float Q;
    private boolean V1;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f69237b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private float f69238b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private d f69239b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f69243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f69244g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f69245i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private float f69246i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f69247k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f69248o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f69249p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f69250p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private ObjectAnimator f69251p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Point f69252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RectF f69253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f69254s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f69255v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ObjectAnimator f69256v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Paint f69257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Bitmap f69258x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private ObjectAnimator f69259x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f69260y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private ObjectAnimator f69261y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f69262z;

    public interface d {
        void a(boolean z11);
    }

    public TPCircleProgressImageView(Context context) {
        super(context);
        this.f69236a = 0;
        this.f69237b = -90.0f;
        this.f69240c = ViewCompat.MEASURED_STATE_MASK;
        this.f69241d = ViewCompat.MEASURED_STATE_MASK;
        this.f69242e = ViewCompat.MEASURED_STATE_MASK;
        this.f69243f = 2.0f;
        this.f69244g = 2.0f;
        this.f69245i = 0;
        this.f69247k = false;
        this.f69262z = -1;
        this.H = false;
        this.M1 = false;
        this.V1 = false;
        this.f69239b2 = null;
    }

    private int e(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        d dVar = this.f69239b2;
        if (dVar != null) {
            dVar.a(!this.V1);
        }
        this.M1 = false;
        this.V1 = false;
        this.f69236a = 0;
    }

    private Bitmap g(@DrawableRes int i11) {
        if (i11 == -1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), i11, options);
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(getResources(), i11, options);
    }

    private ObjectAnimator getArcAnimator() {
        if (this.f69251p1 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "arcFraction", this.f69237b, 270.0f);
            this.f69251p1 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1200L);
            this.f69251p1.setInterpolator(new LinearInterpolator());
            this.f69251p1.setRepeatCount(-1);
        }
        return this.f69251p1;
    }

    private ObjectAnimator getCircleAnimator() {
        if (this.f69256v1 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleFraction", 0.0f, 1.0f);
            this.f69256v1 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f69256v1.addListener(new a());
        }
        return this.f69256v1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getDismissAnimator() {
        if (this.f69261y1 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "dismissFraction", 1.0f, 0.0f);
            this.f69261y1 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(900L);
            this.f69261y1.addListener(new c());
        }
        return this.f69261y1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getHookAnimator() {
        if (this.f69259x1 == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "hookFraction", 0.0f, 20.0f);
            this.f69259x1 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(600L);
            this.f69259x1.addListener(new b());
        }
        return this.f69259x1;
    }

    private int h(float f11) {
        return (int) (f11 + 0.5f);
    }

    private void i() {
        m();
        l();
        k();
    }

    private void j(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPCircleProgressImageView);
        this.f69260y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPCircleProgressImageView_icon_center_size, -1);
        this.f69262z = typedArrayObtainStyledAttributes.getColor(n.TPCircleProgressImageView_bur_center_color, ContextCompat.getColor(context, f.common_tplink_white_transparent_90));
        int i11 = n.TPCircleProgressImageView_hook_color;
        Context context2 = getContext();
        int i12 = f.common_tplink_teal;
        this.f69242e = typedArrayObtainStyledAttributes.getColor(i11, ContextCompat.getColor(context2, i12));
        this.f69240c = typedArrayObtainStyledAttributes.getColor(n.TPCircleProgressImageView_arc_color, ContextCompat.getColor(getContext(), i12));
        this.f69241d = typedArrayObtainStyledAttributes.getColor(n.TPCircleProgressImageView_circle_color, ContextCompat.getColor(getContext(), f.white));
        this.f69244g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPCircleProgressImageView_hook_width, e(getContext(), 2.0f));
        this.f69243f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.TPCircleProgressImageView_arc_width, e(getContext(), 2.0f));
        int i13 = n.TPCircleProgressImageView_circle_padding;
        this.f69248o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i13, e(getContext(), 5.0f));
        this.f69249p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i13, e(getContext(), 6.0f));
        this.f69247k = typedArrayObtainStyledAttributes.getBoolean(n.TPCircleProgressImageView_inner_arc, false);
        i();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void k() {
        double d11 = (int) (this.f69245i - this.f69249p);
        double d12 = 0.5d * d11;
        float fCos = (float) (Math.cos(Math.toRadians(10.0d)) * d12);
        float fSin = (float) (d12 * Math.sin(Math.toRadians(10.0d)));
        double d13 = 0.45d * d11;
        float fSin2 = (float) (Math.sin(Math.toRadians(16.0d)) * d13);
        float fCos2 = (float) (d13 * Math.cos(Math.toRadians(16.0d)));
        double d14 = d11 * 0.7d;
        float fCos3 = (float) (Math.cos(Math.toRadians(24.0d)) * d14);
        float fSin3 = (float) (d14 * Math.sin(Math.toRadians(24.0d)));
        Point point = this.f69252q;
        this.I = new Point((int) (point.x - fCos), (int) (point.y - fSin));
        Point point2 = this.f69252q;
        this.L = new Point((int) (point2.x - fSin2), (int) (point2.y + fCos2));
        Point point3 = this.f69252q;
        this.M = new Point((int) (point3.x + fCos3), (int) (point3.y - fSin3));
    }

    private void l() {
        Paint paint = new Paint();
        this.f69254s = paint;
        paint.setFlags(1);
        this.f69254s.setColor(this.f69240c);
        this.f69254s.setStyle(Paint.Style.STROKE);
        this.f69254s.setStrokeWidth(this.f69243f);
        Paint paint2 = new Paint();
        this.f69255v = paint2;
        paint2.setFlags(1);
        this.f69255v.setColor(this.f69241d);
        this.f69255v.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f69257w = paint3;
        paint3.setFlags(1);
        this.f69257w.setColor(this.f69242e);
        this.f69257w.setStyle(Paint.Style.STROKE);
        this.f69257w.setStrokeWidth(this.f69244g);
        this.A = new Paint(1);
        Paint paint4 = new Paint(1);
        this.B = paint4;
        paint4.setColor(this.f69262z);
        this.B.setStyle(Paint.Style.FILL);
    }

    private void m() {
        int width = getWidth();
        int height = getHeight();
        int i11 = width / 2;
        int i12 = height / 2;
        Point point = new Point();
        this.f69252q = point;
        point.x = getPaddingLeft() + i11;
        this.f69252q.y = getPaddingTop() + i12;
        int iMin = Math.min(i11, i12);
        this.f69245i = iMin;
        if (!this.f69247k) {
            this.f69245i = (int) (iMin - this.f69248o);
        }
        if (this.f69260y == -1) {
            this.f69260y = this.f69245i;
        }
        RectF rectF = new RectF();
        this.f69253r = rectF;
        if (this.f69247k) {
            rectF.left = (this.f69252q.x - i11) + this.f69248o + h(this.f69243f / 2.0f);
            this.f69253r.right = (width - this.f69248o) - h(this.f69243f / 2.0f);
            this.f69253r.top = (this.f69252q.y - i12) + this.f69248o + h(this.f69243f / 2.0f);
            this.f69253r.bottom = (height - this.f69248o) - h(this.f69243f / 2.0f);
            return;
        }
        rectF.left = (this.f69252q.x - i11) + h(this.f69243f / 2.0f);
        this.f69253r.right = width - h(this.f69243f / 2.0f);
        this.f69253r.top = (this.f69252q.y - i12) + h(this.f69243f / 2.0f);
        this.f69253r.bottom = height - h(this.f69243f / 2.0f);
    }

    private Bitmap n(Bitmap bitmap, int i11, int i12) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i11 / width, i12 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private void p(Canvas canvas) {
        float f11 = this.f69238b1;
        if (f11 < 8.0f) {
            Point point = this.I;
            int i11 = point.x;
            float f12 = this.L.x;
            float f13 = this.f69244g;
            canvas.drawLine(i11, point.y, (int) (i11 + ((((f12 + (f13 / 3.0f)) - i11) * f11) / 12.0f)), (int) (r1 + ((((r6.y + (f13 / 3.0f)) - r1) * f11) / 12.0f)), this.f69257w);
            return;
        }
        Point point2 = this.L;
        int i12 = point2.x;
        Point point3 = this.M;
        int i13 = point2.y;
        canvas.drawLine(i12, i13, (int) (i12 + (((point3.x - i12) * (f11 - 8.0f)) / 12.0f)), (int) (i13 + (((point3.y - i13) * (f11 - 8.0f)) / 12.0f)), this.f69257w);
        Point point4 = this.I;
        float f14 = point4.x;
        float f15 = point4.y;
        float f16 = this.L.x;
        float f17 = this.f69244g;
        canvas.drawLine(f14, f15, f16 + (f17 / 3.0f), r0.y + (f17 / 3.0f), this.f69257w);
    }

    public float getAngleFraction() {
        return this.P;
    }

    public float getArcFraction() {
        return this.Q;
    }

    public float getArcToCircleFraction() {
        return this.W;
    }

    public float getCircleFraction() {
        return this.f69250p0;
    }

    public float getDismissFraction() {
        return this.f69246i1;
    }

    public float getHookFraction() {
        return this.f69238b1;
    }

    public void o() {
        this.M1 = true;
        this.f69236a = 0;
        this.f69254s.setAlpha(255);
        this.f69255v.setAlpha(255);
        this.f69257w.setAlpha(255);
        getArcAnimator().cancel();
        getCircleAnimator().cancel();
        getHookAnimator().cancel();
        getDismissAnimator().cancel();
        postInvalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f69258x;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.f69252q.x - h(this.f69260y / 2.0f), this.f69252q.y - h(this.f69260y / 2.0f), this.A);
        }
        if (this.H) {
            Point point = this.f69252q;
            canvas.drawCircle(point.x, point.y, h(this.f69260y / 2.0f), this.B);
        }
        if (!this.M1 && !this.H) {
            int i11 = this.f69236a;
            if (i11 == 2) {
                Point point2 = this.f69252q;
                canvas.drawCircle(point2.x, point2.y, h(this.f69260y / 2.0f), this.B);
                canvas.drawArc(this.f69253r, this.Q, 270.0f, false, this.f69254s);
            } else if (i11 == 4) {
                this.f69255v.setAlpha(BR.screenSetting);
                Point point3 = this.f69252q;
                canvas.drawCircle(point3.x, point3.y, this.f69245i, this.f69255v);
            } else if (i11 == 5) {
                this.f69255v.setAlpha(BR.screenSetting);
                Point point4 = this.f69252q;
                canvas.drawCircle(point4.x, point4.y, this.f69245i, this.f69255v);
                p(canvas);
            } else if (i11 == 6) {
                float f11 = this.f69246i1;
                if (f11 < 0.1f) {
                    this.f69254s.setAlpha((int) (f11 * 255.0f));
                    this.f69255v.setAlpha((int) (this.f69246i1 * 255.0f));
                    this.f69257w.setAlpha((int) (this.f69246i1 * 255.0f));
                }
                Point point5 = this.f69252q;
                canvas.drawCircle(point5.x, point5.y, this.f69245i, this.f69255v);
                Point point6 = this.I;
                float f12 = point6.x;
                float f13 = point6.y;
                float f14 = this.L.x;
                float f15 = this.f69244g;
                canvas.drawLine(f12, f13, f14 + (f15 / 3.0f), r0.y + (f15 / 3.0f), this.f69257w);
                Point point7 = this.L;
                float f16 = point7.x;
                float f17 = point7.y;
                Point point8 = this.M;
                canvas.drawLine(f16, f17, point8.x, point8.y, this.f69257w);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        i();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
    }

    public void setAngleFraction(float f11) {
        this.P = f11;
        postInvalidate();
    }

    public void setArcColor(int i11) {
        this.f69240c = i11;
    }

    @Keep
    public void setArcFraction(float f11) {
        this.Q = f11;
        postInvalidate();
    }

    public void setArcToCircleFraction(float f11) {
        this.W = f11;
        postInvalidate();
    }

    public void setArcWidth(float f11) {
        this.f69243f = f11;
    }

    public void setBurCenterColor(int i11) {
        this.f69262z = i11;
    }

    public void setCenterImageResource(int i11) {
        Bitmap bitmapG = g(i11);
        int i12 = this.f69260y;
        this.f69258x = n(bitmapG, i12, i12);
        postInvalidate();
    }

    public void setCircleColor(int i11) {
        this.f69241d = i11;
    }

    @Keep
    public void setCircleFraction(float f11) {
        this.f69250p0 = f11;
        postInvalidate();
    }

    public void setCirclePadding(float f11) {
        this.f69248o = f11;
        i();
    }

    public void setDisableView(boolean z11) {
        this.H = z11;
        postInvalidate();
    }

    @Keep
    public void setDismissFraction(float f11) {
        this.f69246i1 = f11;
        postInvalidate();
    }

    public void setHookColor(int i11) {
        this.f69242e = i11;
    }

    @Keep
    public void setHookFraction(float f11) {
        this.f69238b1 = f11;
        postInvalidate();
    }

    public void setHookPadding(float f11) {
        this.f69249p = f11;
        i();
    }

    public void setHookWidth(float f11) {
        this.f69244g = f11;
    }

    public void setIconCenterSize(int i11) {
        this.f69260y = i11;
    }

    public void setInnerArc(boolean z11) {
        this.f69247k = z11;
        i();
    }

    public void setOnAnimCompleteListener(d dVar) {
        this.f69239b2 = dVar;
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPCircleProgressImageView.this.f69236a = 5;
            TPCircleProgressImageView.this.getHookAnimator().start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPCircleProgressImageView.this.getDismissAnimator().start();
            TPCircleProgressImageView.this.f69236a = 6;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class c implements Animator.AnimatorListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPCircleProgressImageView.this.f();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public TPCircleProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69236a = 0;
        this.f69237b = -90.0f;
        this.f69240c = ViewCompat.MEASURED_STATE_MASK;
        this.f69241d = ViewCompat.MEASURED_STATE_MASK;
        this.f69242e = ViewCompat.MEASURED_STATE_MASK;
        this.f69243f = 2.0f;
        this.f69244g = 2.0f;
        this.f69245i = 0;
        this.f69247k = false;
        this.f69262z = -1;
        this.H = false;
        this.M1 = false;
        this.V1 = false;
        this.f69239b2 = null;
        j(context, attributeSet);
    }

    public TPCircleProgressImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69236a = 0;
        this.f69237b = -90.0f;
        this.f69240c = ViewCompat.MEASURED_STATE_MASK;
        this.f69241d = ViewCompat.MEASURED_STATE_MASK;
        this.f69242e = ViewCompat.MEASURED_STATE_MASK;
        this.f69243f = 2.0f;
        this.f69244g = 2.0f;
        this.f69245i = 0;
        this.f69247k = false;
        this.f69262z = -1;
        this.H = false;
        this.M1 = false;
        this.V1 = false;
        this.f69239b2 = null;
        j(context, attributeSet);
    }
}
