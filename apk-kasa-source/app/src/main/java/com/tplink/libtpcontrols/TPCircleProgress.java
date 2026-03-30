package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleProgress extends View {
    private float A;
    private ObjectAnimator B;
    private ObjectAnimator H;
    private ObjectAnimator I;
    private ObjectAnimator L;
    private boolean M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f68252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68253g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Point f68254i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68255k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RectF f68256o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f68257p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f68258q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f68259r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Point f68260s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Point f68261v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Point f68262w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f68263x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f68264y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f68265z;

    static class ProgressSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<ProgressSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f68266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f68267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f68269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f68270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f68271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f68272g;

        static class a implements Parcelable.Creator<ProgressSavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ProgressSavedState createFromParcel(Parcel parcel) {
                return new ProgressSavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ProgressSavedState[] newArray(int i11) {
                return new ProgressSavedState[i11];
            }
        }

        /* synthetic */ ProgressSavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeByte(this.f68266a ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f68267b ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f68268c);
            parcel.writeFloat(this.f68269d);
            parcel.writeFloat(this.f68270e);
            parcel.writeFloat(this.f68271f);
            parcel.writeFloat(this.f68272g);
        }

        ProgressSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private ProgressSavedState(Parcel parcel) {
            super(parcel);
            this.f68266a = parcel.readByte() != 0;
            this.f68267b = parcel.readByte() != 0;
            this.f68268c = parcel.readInt();
            this.f68269d = parcel.readFloat();
            this.f68270e = parcel.readFloat();
            this.f68271f = parcel.readFloat();
            this.f68272g = parcel.readFloat();
        }
    }

    public interface d {
    }

    public TPCircleProgress(Context context) {
        super(context);
        this.f68247a = 0;
        this.f68248b = -90.0f;
        this.f68249c = ViewCompat.MEASURED_STATE_MASK;
        this.f68250d = ViewCompat.MEASURED_STATE_MASK;
        this.f68251e = ViewCompat.MEASURED_STATE_MASK;
        this.f68252f = 2.0f;
        this.f68253g = 4.0f;
        this.f68255k = 0;
        this.M = false;
        this.P = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.M = false;
        this.P = false;
        this.f68247a = 0;
    }

    private void g() {
        Context context = getContext();
        int i11 = f.common_tplink_teal;
        this.f68251e = ContextCompat.getColor(context, i11);
        this.f68249c = ContextCompat.getColor(getContext(), i11);
        this.f68250d = ContextCompat.getColor(getContext(), f.white);
        j();
        i();
        h();
    }

    private ObjectAnimator getArcAnimator() {
        if (this.B == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "arcFraction", this.f68248b, 270.0f);
            this.B = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1200L);
            this.B.setInterpolator(new LinearInterpolator());
            this.B.setRepeatCount(-1);
        }
        return this.B;
    }

    private ObjectAnimator getCircleAnimator() {
        if (this.H == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleFraction", 0.0f, 1.0f);
            this.H = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.H.addListener(new a());
        }
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getDismissAnimator() {
        if (this.L == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "dismissFraction", 1.0f, 0.0f);
            this.L = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(800L);
            this.L.addListener(new c());
        }
        return this.L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getHookAnimator() {
        if (this.I == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "hookFraction", 0.0f, 20.0f);
            this.I = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(600L);
            this.I.addListener(new b());
        }
        return this.I;
    }

    private void h() {
        float fCos = (float) (((double) this.f68255k) * 0.5d * Math.cos(Math.toRadians(10.0d)));
        float fSin = (float) (((double) this.f68255k) * 0.5d * Math.sin(Math.toRadians(10.0d)));
        float fSin2 = (float) (((double) this.f68255k) * 0.45d * Math.sin(Math.toRadians(16.0d)));
        float fCos2 = (float) (((double) this.f68255k) * 0.45d * Math.cos(Math.toRadians(16.0d)));
        float fCos3 = (float) (((double) this.f68255k) * 0.7d * Math.cos(Math.toRadians(24.0d)));
        float fSin3 = (float) (((double) this.f68255k) * 0.7d * Math.sin(Math.toRadians(24.0d)));
        Point point = this.f68254i;
        this.f68260s = new Point((int) (point.x - fCos), (int) (point.y - fSin));
        Point point2 = this.f68254i;
        this.f68261v = new Point((int) (point2.x - fSin2), (int) (point2.y + fCos2));
        Point point3 = this.f68254i;
        this.f68262w = new Point((int) (point3.x + fCos3), (int) (point3.y - fSin3));
    }

    private void i() {
        Paint paint = new Paint();
        this.f68257p = paint;
        paint.setFlags(1);
        this.f68257p.setColor(this.f68249c);
        this.f68257p.setStyle(Paint.Style.STROKE);
        this.f68257p.setStrokeWidth(this.f68252f);
        Paint paint2 = new Paint();
        this.f68258q = paint2;
        paint2.setFlags(1);
        this.f68258q.setColor(this.f68250d);
        this.f68258q.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f68259r = paint3;
        paint3.setFlags(1);
        this.f68259r.setColor(this.f68251e);
        this.f68259r.setStyle(Paint.Style.STROKE);
        this.f68259r.setStrokeWidth(this.f68253g);
    }

    private void j() {
        int iE = e(getContext(), 5.0f);
        this.f68252f = e(getContext(), 2.0f);
        this.f68253g = e(getContext(), 4.0f);
        Point point = new Point();
        this.f68254i = point;
        point.x = getPaddingLeft() + (getWidth() / 2);
        this.f68254i.y = getPaddingTop() + (getHeight() / 2);
        this.f68255k = Math.min(getWidth() / 2, getHeight() / 2) - iE;
        int width = getWidth();
        int height = getHeight();
        RectF rectF = new RectF();
        this.f68256o = rectF;
        Point point2 = this.f68254i;
        float f11 = width;
        float f12 = this.f68252f;
        rectF.left = (point2.x - (f11 / 2.0f)) + (f12 / 2.0f);
        rectF.right = f11 - (f12 / 2.0f);
        float f13 = height;
        rectF.top = (point2.y - (f13 / 2.0f)) + (f12 / 2.0f);
        rectF.bottom = f13 - (f12 / 2.0f);
    }

    private void k(Canvas canvas) {
        float f11 = this.f68265z;
        if (f11 < 8.0f) {
            Point point = this.f68260s;
            int i11 = point.x;
            float f12 = this.f68261v.x;
            float f13 = this.f68253g;
            canvas.drawLine(i11, point.y, (int) (i11 + ((((f12 + (f13 / 3.0f)) - i11) * f11) / 12.0f)), (int) (r1 + ((((r6.y + (f13 / 3.0f)) - r1) * f11) / 12.0f)), this.f68259r);
            return;
        }
        Point point2 = this.f68261v;
        int i12 = point2.x;
        Point point3 = this.f68262w;
        int i13 = point2.y;
        canvas.drawLine(i12, i13, (int) (i12 + (((point3.x - i12) * (f11 - 8.0f)) / 12.0f)), (int) (i13 + (((point3.y - i13) * (f11 - 8.0f)) / 12.0f)), this.f68259r);
        Point point4 = this.f68260s;
        float f14 = point4.x;
        float f15 = point4.y;
        float f16 = this.f68261v.x;
        float f17 = this.f68253g;
        canvas.drawLine(f14, f15, f16 + (f17 / 3.0f), r0.y + (f17 / 3.0f), this.f68259r);
    }

    public int e(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public float getArcFraction() {
        return this.f68263x;
    }

    public float getCircleFraction() {
        return this.f68264y;
    }

    public float getDismissFraction() {
        return this.A;
    }

    public float getHookFraction() {
        return this.f68265z;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.M) {
            int i11 = this.f68247a;
            if (i11 == 2) {
                canvas.drawArc(this.f68256o, this.f68263x, 270.0f, false, this.f68257p);
            } else if (i11 == 4) {
                canvas.drawArc(this.f68256o, this.f68248b, 360.0f, false, this.f68257p);
                this.f68258q.setAlpha((int) (this.f68264y * 178.0f));
                Point point = this.f68254i;
                canvas.drawCircle(point.x, point.y, this.f68255k, this.f68258q);
            } else if (i11 == 5) {
                canvas.drawArc(this.f68256o, this.f68248b, 360.0f, false, this.f68257p);
                this.f68258q.setAlpha(BR.screenSetting);
                Point point2 = this.f68254i;
                canvas.drawCircle(point2.x, point2.y, this.f68255k, this.f68258q);
                k(canvas);
            } else if (i11 == 6) {
                float f11 = this.A;
                if (f11 < 0.5f) {
                    this.f68257p.setAlpha((int) (f11 * 255.0f));
                    this.f68258q.setAlpha((int) (this.A * 255.0f));
                    this.f68259r.setAlpha((int) (this.A * 255.0f));
                }
                canvas.drawArc(this.f68256o, this.f68248b, 360.0f, false, this.f68257p);
                Point point3 = this.f68254i;
                canvas.drawCircle(point3.x, point3.y, this.f68255k, this.f68258q);
                Point point4 = this.f68260s;
                float f12 = point4.x;
                float f13 = point4.y;
                float f14 = this.f68261v.x;
                float f15 = this.f68253g;
                canvas.drawLine(f12, f13, f14 + (f15 / 3.0f), r0.y + (f15 / 3.0f), this.f68259r);
                Point point5 = this.f68261v;
                float f16 = point5.x;
                float f17 = point5.y;
                Point point6 = this.f68262w;
                canvas.drawLine(f16, f17, point6.x, point6.y, this.f68259r);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        g();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ProgressSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ProgressSavedState progressSavedState = (ProgressSavedState) parcelable;
        super.onRestoreInstanceState(progressSavedState.getSuperState());
        this.M = progressSavedState.f68266a;
        this.P = progressSavedState.f68267b;
        this.f68247a = progressSavedState.f68268c;
        this.f68263x = progressSavedState.f68269d;
        this.f68264y = progressSavedState.f68270e;
        this.f68265z = progressSavedState.f68271f;
        this.A = progressSavedState.f68272g;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ProgressSavedState progressSavedState = new ProgressSavedState(super.onSaveInstanceState());
        progressSavedState.f68266a = this.M;
        progressSavedState.f68267b = this.P;
        progressSavedState.f68268c = this.f68247a;
        progressSavedState.f68269d = this.f68263x;
        progressSavedState.f68270e = this.f68264y;
        progressSavedState.f68271f = this.f68265z;
        progressSavedState.f68272g = this.A;
        return progressSavedState;
    }

    public void setArcFraction(float f11) {
        this.f68263x = f11;
        postInvalidate();
    }

    public void setCircleFraction(float f11) {
        this.f68264y = f11;
        postInvalidate();
    }

    public void setDismissFraction(float f11) {
        this.A = f11;
        postInvalidate();
    }

    public void setHookFraction(float f11) {
        this.f68265z = f11;
        postInvalidate();
    }

    public TPCircleProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68247a = 0;
        this.f68248b = -90.0f;
        this.f68249c = ViewCompat.MEASURED_STATE_MASK;
        this.f68250d = ViewCompat.MEASURED_STATE_MASK;
        this.f68251e = ViewCompat.MEASURED_STATE_MASK;
        this.f68252f = 2.0f;
        this.f68253g = 4.0f;
        this.f68255k = 0;
        this.M = false;
        this.P = false;
        g();
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPCircleProgress.this.f68247a = 5;
            TPCircleProgress.this.getHookAnimator().start();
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
            TPCircleProgress.this.getDismissAnimator().start();
            TPCircleProgress.this.f68247a = 6;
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
            TPCircleProgress.this.f();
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

    public void setOnAnimCompleteListener(d dVar) {
    }

    public TPCircleProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68247a = 0;
        this.f68248b = -90.0f;
        this.f68249c = ViewCompat.MEASURED_STATE_MASK;
        this.f68250d = ViewCompat.MEASURED_STATE_MASK;
        this.f68251e = ViewCompat.MEASURED_STATE_MASK;
        this.f68252f = 2.0f;
        this.f68253g = 4.0f;
        this.f68255k = 0;
        this.M = false;
        this.P = false;
        g();
    }
}
