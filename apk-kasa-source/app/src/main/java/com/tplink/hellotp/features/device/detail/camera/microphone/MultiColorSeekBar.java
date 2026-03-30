package com.tplink.hellotp.features.device.detail.camera.microphone;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class MultiColorSeekBar extends View {
    int A;
    float B;
    private Paint H;
    int I;
    boolean L;
    private Paint M;
    int P;
    int Q;
    int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13131b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    float f13132b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f13134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f13137g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f13138i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    RectF f13139i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f13140k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f13141o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f13142p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f13143p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    Paint f13144p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f13145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f13146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f13147s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f13148v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f13149v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f13150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f13151x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private a f13152x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f13153y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f13154z;

    public interface a {
        void E(int i11);

        void F(int i11);
    }

    public MultiColorSeekBar(Context context) {
        super(context);
        this.f13133c = 0;
        this.f13134d = 0.0f;
        this.f13135e = 100;
        this.f13136f = 0;
        this.f13150w = 60;
        this.f13151x = 0.6f;
        this.I = -1;
        this.L = true;
        this.f13139i1 = new RectF();
        this.f13144p1 = new Paint();
        this.f13149v1 = true;
        b(null);
    }

    private int a(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.MultiColorSeekBar);
            this.Q = (int) typedArrayObtainStyledAttributes.getDimension(r.MultiColorSeekBar_dotRadius, a(getContext(), 9.0f));
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(r.MultiColorSeekBar_dotFringeWidth, a(getContext(), 4.0f));
            this.f13143p0 = dimension;
            this.W = this.Q - dimension;
            this.P = typedArrayObtainStyledAttributes.getColor(r.MultiColorSeekBar_dotColor, -1);
            this.f13137g = (int) typedArrayObtainStyledAttributes.getDimension(r.MultiColorSeekBar_progressHeight, a(getContext(), 4.0f));
            this.f13138i = typedArrayObtainStyledAttributes.getColor(r.MultiColorSeekBar_progressColor, -1);
            this.f13140k = typedArrayObtainStyledAttributes.getColor(r.MultiColorSeekBar_progressExcessiveColor, -1618884);
            this.f13141o = typedArrayObtainStyledAttributes.getColor(r.MultiColorSeekBar_progressBackgroundColor, 1738119577);
            this.f13135e = typedArrayObtainStyledAttributes.getInt(r.MultiColorSeekBar_maxProgress, 100);
            this.f13154z = a(getContext(), 2.0f);
            this.A = (int) typedArrayObtainStyledAttributes.getDimension(r.MultiColorSeekBar_criticalLineWidth, a(getContext(), 0.5f));
            int i11 = typedArrayObtainStyledAttributes.getInt(r.MultiColorSeekBar_criticalProgress, 60);
            this.f13150w = i11;
            this.f13151x = i11 / this.f13135e;
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.f13147s = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f13147s.setAntiAlias(true);
        this.f13147s.setStrokeWidth(this.f13137g);
        this.f13147s.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f13148v = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f13148v.setAntiAlias(true);
        this.f13148v.setStrokeWidth(this.f13137g);
        this.f13148v.setStrokeCap(Paint.Cap.BUTT);
        this.f13148v.setColor(this.f13140k);
        Paint paint3 = new Paint();
        this.H = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.H.setAntiAlias(true);
        this.H.setStrokeCap(Paint.Cap.BUTT);
        this.H.setColor(this.I);
        Paint paint4 = new Paint();
        this.M = paint4;
        paint4.setAntiAlias(true);
        this.M.setColor(this.P);
        this.f13144p1.setStyle(Paint.Style.STROKE);
        this.f13144p1.setAntiAlias(true);
    }

    public int getProgress() {
        return this.f13136f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f11 = this.f13134d;
        this.f13132b1 = f11;
        float f12 = this.f13145q;
        if (f11 < f12) {
            this.f13132b1 = f12;
        } else {
            int i11 = this.f13130a;
            int i12 = this.Q;
            if (f11 > i11 - i12) {
                this.f13132b1 = i11 - i12;
            }
        }
        int i13 = (int) (((this.f13132b1 - f12) * this.f13135e) / ((this.f13130a - this.Q) - f12));
        this.f13136f = i13;
        a aVar = this.f13152x1;
        if (aVar != null && !this.f13149v1) {
            aVar.E(i13);
        }
        this.f13147s.setColor(this.f13141o);
        float f13 = this.f13145q;
        float f14 = this.f13142p;
        canvas.drawLine(f13, f14, this.f13146r, f14, this.f13147s);
        this.f13147s.setColor(this.f13138i);
        float f15 = this.f13145q;
        float f16 = this.f13142p;
        canvas.drawLine(f15, f16, this.f13132b1, f16, this.f13147s);
        this.M.setColor(this.P);
        canvas.drawCircle(this.f13132b1, this.f13142p, this.Q, this.M);
        this.f13149v1 = false;
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            int i15 = this.f13133c;
            int i16 = this.Q;
            float f11 = i15 + i16;
            this.f13142p = f11;
            this.f13145q = i16;
            float f12 = this.f13130a - i16;
            this.f13146r = f12;
            this.f13153y = (f12 * this.f13151x) + (i16 / 2.0f);
            float f13 = this.f13154z;
            this.B = (f11 - (this.f13137g / 2.0f)) - (f13 / 2.0f);
            this.H.setStrokeWidth(f13);
            int i17 = this.f13136f;
            int i18 = this.f13130a;
            int i19 = this.Q;
            this.f13134d = ((float) ((((double) (i17 * (i18 - (i19 * 2)))) * 1.0d) / ((double) this.f13135e))) + i19;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f13130a = View.MeasureSpec.getSize(i11);
        this.f13131b = View.MeasureSpec.getSize(i12);
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int i13 = this.f13131b;
        int i14 = this.Q;
        int i15 = this.f13133c;
        if (i13 < (i14 * 2) + i15) {
            this.f13131b = (i14 * 2) + i15;
        }
        if (mode == Integer.MIN_VALUE) {
            this.f13130a = a(getContext(), 200.0f);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.f13131b = (this.Q * 2) + this.f13133c;
        }
        setMeasuredDimension(this.f13130a, this.f13131b);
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
            r2.f13134d = r0
            int r3 = r3.getAction()
            r0 = 1
            if (r3 == 0) goto L24
            if (r3 == r0) goto L16
            r1 = 2
            if (r3 == r1) goto L2e
            r1 = 3
            if (r3 == r1) goto L16
            goto L31
        L16:
            com.tplink.hellotp.features.device.detail.camera.microphone.MultiColorSeekBar$a r3 = r2.f13152x1
            if (r3 == 0) goto L1f
            int r1 = r2.f13136f
            r3.F(r1)
        L1f:
            r3 = 0
            r2.setPressed(r3)
            goto L31
        L24:
            android.view.ViewParent r3 = r2.getParent()
            r3.requestDisallowInterceptTouchEvent(r0)
            r2.setPressed(r0)
        L2e:
            r2.invalidate()
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.camera.microphone.MultiColorSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMaxProgress(int i11) {
        this.f13135e = i11;
        this.f13150w = (int) (i11 * this.f13151x);
    }

    public void setProgress(int i11) {
        if (isPressed() || this.f13136f == i11) {
            return;
        }
        this.f13136f = i11;
        int i12 = this.f13130a;
        int i13 = this.Q;
        this.f13134d = ((float) ((((double) (i11 * (i12 - (i13 * 2)))) * 1.0d) / ((double) this.f13135e))) + i13;
        invalidate();
    }

    public void setSeekbarAttrsChangedListener(a aVar) {
        this.f13152x1 = aVar;
    }

    public MultiColorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13133c = 0;
        this.f13134d = 0.0f;
        this.f13135e = 100;
        this.f13136f = 0;
        this.f13150w = 60;
        this.f13151x = 0.6f;
        this.I = -1;
        this.L = true;
        this.f13139i1 = new RectF();
        this.f13144p1 = new Paint();
        this.f13149v1 = true;
        b(attributeSet);
    }

    public MultiColorSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13133c = 0;
        this.f13134d = 0.0f;
        this.f13135e = 100;
        this.f13136f = 0;
        this.f13150w = 60;
        this.f13151x = 0.6f;
        this.I = -1;
        this.L = true;
        this.f13139i1 = new RectF();
        this.f13144p1 = new Paint();
        this.f13149v1 = true;
        b(attributeSet);
    }
}
