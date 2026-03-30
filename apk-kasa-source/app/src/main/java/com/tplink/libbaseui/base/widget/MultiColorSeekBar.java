package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class MultiColorSeekBar extends View {
    int A;
    float B;
    private Paint H;
    int I;
    boolean L;
    boolean M;
    private Paint P;
    int Q;
    int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64636b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    int f64637b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f64639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f64642g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f64643i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    int f64644i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f64645k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f64646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f64647p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f64648p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    float f64649p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f64650q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f64651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f64652s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f64653v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    RectF f64654v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f64655w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f64656x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    Paint f64657x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f64658y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private a f64659y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f64660z;

    public interface a {
        void E(int i11);

        void a(boolean z11);
    }

    public MultiColorSeekBar(Context context) {
        super(context);
        this.f64638c = 0;
        this.f64639d = 0.0f;
        this.f64640e = 100;
        this.f64641f = 0;
        this.f64655w = 60;
        this.f64656x = 0.6f;
        this.I = -1;
        this.L = true;
        this.M = false;
        this.f64654v1 = new RectF();
        this.f64657x1 = new Paint();
        c(null);
    }

    private int a(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void b(Canvas canvas, float f11, float f12, float f13, float f14, int i11) {
        float f15 = f13 - (f14 / 2.0f);
        RectF rectF = this.f64654v1;
        rectF.top = f12 - f15;
        rectF.bottom = f12 + f15;
        rectF.left = f11 - f15;
        rectF.right = f11 + f15;
        this.f64657x1.setStrokeWidth(f14);
        this.f64657x1.setColor(i11);
        canvas.drawArc(this.f64654v1, 0.0f, 360.0f, false, this.f64657x1);
    }

    private void c(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, rz.k.MultiColorSeekBar);
            this.f64648p0 = (int) typedArrayObtainStyledAttributes.getDimension(rz.k.MultiColorSeekBar_dotRadius, a(getContext(), 9.0f));
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(rz.k.MultiColorSeekBar_dotFringeWidth, a(getContext(), 4.0f));
            this.f64644i1 = dimension;
            this.f64637b1 = this.f64648p0 - dimension;
            this.Q = typedArrayObtainStyledAttributes.getColor(rz.k.MultiColorSeekBar_dotColor, -1);
            this.f64642g = (int) typedArrayObtainStyledAttributes.getDimension(rz.k.MultiColorSeekBar_progressHeight, a(getContext(), 4.0f));
            this.f64643i = typedArrayObtainStyledAttributes.getColor(rz.k.MultiColorSeekBar_progressColor, -1);
            this.f64645k = typedArrayObtainStyledAttributes.getColor(rz.k.MultiColorSeekBar_progressExcessiveColor, -1618884);
            this.f64646o = typedArrayObtainStyledAttributes.getColor(rz.k.MultiColorSeekBar_progressBackgroundColor, 1738119577);
            this.f64640e = typedArrayObtainStyledAttributes.getInt(rz.k.MultiColorSeekBar_maxProgress, 100);
            this.f64660z = a(getContext(), 2.0f);
            this.A = (int) typedArrayObtainStyledAttributes.getDimension(rz.k.MultiColorSeekBar_criticalLineWidth, a(getContext(), 0.5f));
            int i11 = typedArrayObtainStyledAttributes.getInt(rz.k.MultiColorSeekBar_criticalProgress, 60);
            this.f64655w = i11;
            this.f64656x = i11 / this.f64640e;
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.f64652s = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f64652s.setAntiAlias(true);
        this.f64652s.setStrokeWidth(this.f64642g);
        this.f64652s.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f64653v = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f64653v.setAntiAlias(true);
        this.f64653v.setStrokeWidth(this.f64642g);
        this.f64653v.setStrokeCap(Paint.Cap.BUTT);
        this.f64653v.setColor(this.f64645k);
        Paint paint3 = new Paint();
        this.H = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.H.setAntiAlias(true);
        this.H.setStrokeCap(Paint.Cap.BUTT);
        this.H.setColor(this.I);
        Paint paint4 = new Paint();
        this.P = paint4;
        paint4.setAntiAlias(true);
        this.P.setColor(this.Q);
        this.f64657x1.setStyle(Paint.Style.STROKE);
        this.f64657x1.setAntiAlias(true);
    }

    public boolean d() {
        return this.L;
    }

    public int getProgress() {
        return this.f64641f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f11 = this.f64639d;
        this.f64649p1 = f11;
        float f12 = this.f64650q;
        if (f11 < f12) {
            this.f64649p1 = f12;
        } else {
            int i11 = this.f64635a;
            int i12 = this.f64648p0;
            if (f11 > i11 - i12) {
                this.f64649p1 = i11 - i12;
            }
        }
        int i13 = (int) (((this.f64649p1 - f12) * this.f64640e) / ((this.f64635a - this.f64648p0) - f12));
        this.f64641f = i13;
        a aVar = this.f64659y1;
        if (aVar != null) {
            aVar.E(i13);
        }
        this.f64652s.setColor(this.f64646o);
        float f13 = this.f64650q;
        float f14 = this.f64647p;
        canvas.drawLine(f13, f14, this.f64651r, f14, this.f64652s);
        this.f64652s.setColor(this.f64643i);
        float f15 = this.f64649p1;
        float f16 = this.f64658y;
        if (f15 > f16) {
            float f17 = this.f64650q;
            float f18 = this.f64647p;
            canvas.drawLine(f17, f18, f16, f18, this.f64652s);
            float f19 = this.f64658y;
            float f21 = this.f64647p;
            canvas.drawLine(f19, f21, this.f64649p1, f21, this.f64653v);
        } else {
            float f22 = this.f64650q;
            float f23 = this.f64647p;
            canvas.drawLine(f22, f23, f15, f23, this.f64652s);
        }
        if (!this.M) {
            if (this.f64641f >= 60) {
                if (!this.L) {
                    this.L = true;
                    this.f64659y1.a(true);
                }
                this.H.setStrokeWidth(this.f64660z);
                float f24 = this.f64658y;
                float f25 = this.B;
                canvas.drawLine(f24 - this.A, f25, f24, f25, this.H);
                this.H.setStrokeWidth(this.f64642g);
                float f26 = this.f64658y;
                float f27 = this.f64647p;
                canvas.drawLine(f26 - this.A, f27, f26, f27, this.H);
            } else if (this.L) {
                this.L = false;
                this.f64659y1.a(false);
            }
        }
        int i14 = this.Q;
        this.W = (((int) (((double) ((-16777216) & i14)) * 0.4d)) << 24) + (16777215 & i14);
        this.P.setColor(i14);
        canvas.drawCircle(this.f64649p1, this.f64647p, this.f64637b1, this.P);
        b(canvas, this.f64649p1, this.f64647p, this.f64648p0, this.f64644i1, this.W);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            int i15 = this.f64638c;
            int i16 = this.f64648p0;
            float f11 = i15 + i16;
            this.f64647p = f11;
            this.f64650q = i16;
            float f12 = this.f64635a - i16;
            this.f64651r = f12;
            this.f64658y = (f12 * this.f64656x) + (i16 / 2.0f);
            float f13 = this.f64660z;
            this.B = (f11 - (this.f64642g / 2.0f)) - (f13 / 2.0f);
            this.H.setStrokeWidth(f13);
            int i17 = this.f64641f;
            int i18 = this.f64635a;
            int i19 = this.f64648p0;
            this.f64639d = ((float) ((((double) (i17 * (i18 - (i19 * 2)))) * 1.0d) / ((double) this.f64640e))) + i19;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f64635a = View.MeasureSpec.getSize(i11);
        this.f64636b = View.MeasureSpec.getSize(i12);
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int i13 = this.f64636b;
        int i14 = this.f64648p0;
        int i15 = this.f64638c;
        if (i13 < (i14 * 2) + i15) {
            this.f64636b = (i14 * 2) + i15;
        }
        if (mode == Integer.MIN_VALUE) {
            this.f64635a = a(getContext(), 200.0f);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.f64636b = (this.f64648p0 * 2) + this.f64638c;
        }
        setMeasuredDimension(this.f64635a, this.f64636b);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            float r0 = r3.getX()
            r2.f64639d = r0
            int r3 = r3.getAction()
            r0 = 1
            if (r3 == 0) goto L1b
            if (r3 == r0) goto L16
            r1 = 2
            if (r3 == r1) goto L25
            r1 = 3
            if (r3 == r1) goto L16
            goto L28
        L16:
            r3 = 0
            r2.setPressed(r3)
            goto L28
        L1b:
            android.view.ViewParent r3 = r2.getParent()
            r3.requestDisallowInterceptTouchEvent(r0)
            r2.setPressed(r0)
        L25:
            r2.invalidate()
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.MultiColorSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setHideCriticalLine(boolean z11) {
        this.M = z11;
    }

    public void setMaxProgress(int i11) {
        this.f64640e = i11;
        this.f64655w = (int) (i11 * this.f64656x);
    }

    public void setProgress(int i11) {
        if (isPressed() || this.f64641f == i11) {
            return;
        }
        this.f64641f = i11;
        int i12 = this.f64635a;
        int i13 = this.f64648p0;
        this.f64639d = ((float) ((((double) (i11 * (i12 - (i13 * 2)))) * 1.0d) / ((double) this.f64640e))) + i13;
        invalidate();
    }

    public void setSeekbarAttrsChangedListener(a aVar) {
        this.f64659y1 = aVar;
    }

    public MultiColorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64638c = 0;
        this.f64639d = 0.0f;
        this.f64640e = 100;
        this.f64641f = 0;
        this.f64655w = 60;
        this.f64656x = 0.6f;
        this.I = -1;
        this.L = true;
        this.M = false;
        this.f64654v1 = new RectF();
        this.f64657x1 = new Paint();
        c(attributeSet);
    }

    public MultiColorSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64638c = 0;
        this.f64639d = 0.0f;
        this.f64640e = 100;
        this.f64641f = 0;
        this.f64655w = 60;
        this.f64656x = 0.6f;
        this.I = -1;
        this.L = true;
        this.M = false;
        this.f64654v1 = new RectF();
        this.f64657x1 = new Paint();
        c(attributeSet);
    }
}
