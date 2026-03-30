package com.tplink.libtpcontrols.colorpicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class TPArcColorView extends View {
    private int A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int P;
    private int Q;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68644b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f68645b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f68648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f68649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f68650g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f68651i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f68652i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f68653k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f68654o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f68655p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f68656p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f68657p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f68658q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f68659r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f68660s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Path f68661v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private a f68662v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final RectF f68663w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final PointF f68664x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private b f68665x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int[] f68666y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f68667z;

    public interface a {
        void a(int i11, boolean z11);
    }

    public interface b {
        void a(float f11, boolean z11);
    }

    public TPArcColorView(Context context) {
        super(context);
        this.f68663w = new RectF();
        this.f68664x = new PointF();
        this.f68657p1 = false;
        this.f68662v1 = null;
        this.f68665x1 = null;
        e(context, null);
    }

    private int a(float f11) {
        int i11;
        int i12;
        double d11 = f11;
        if (d11 < 0.5d) {
            return (((int) (((this.P * f11) * 2.0f) + this.A)) << 16) + (((int) (((this.W * f11) * 2.0f) + this.H)) << 8) + ((int) ((this.Q * f11 * 2.0f) + this.B)) + ViewCompat.MEASURED_STATE_MASK;
        }
        if (d11 == 0.5d) {
            i11 = (this.I << 16) + (this.M << 8);
            i12 = this.L;
        } else {
            double d12 = d11 - 0.5d;
            i11 = (((int) ((((double) (this.f68656p0 * 2)) * d12) + ((double) this.I))) << 16) + (((int) ((((double) (this.f68652i1 * 2)) * d12) + ((double) this.M))) << 8);
            i12 = (int) ((((double) (this.f68645b1 * 2)) * d12) + ((double) this.L));
        }
        return i11 + i12 + ViewCompat.MEASURED_STATE_MASK;
    }

    private void b() {
        b bVar = this.f68665x1;
        if (bVar != null) {
            bVar.a(getProgress(), this.f68657p1);
        }
        a aVar = this.f68662v1;
        if (aVar != null) {
            aVar.a(getPickColor(), this.f68657p1);
        }
        this.f68657p1 = false;
    }

    private static int c(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean d(android.graphics.PointF r20, float r21, float r22) {
        /*
            r19 = this;
            r0 = r19
            int r1 = r0.f68643a
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r1 = r1 - r21
            int r3 = r0.f68644b
            float r3 = (float) r3
            float r3 = r3 / r2
            float r3 = r3 - r22
            float r4 = r1 * r1
            float r5 = r3 * r3
            float r4 = r4 + r5
            double r4 = (double) r4
            double r4 = java.lang.Math.sqrt(r4)
            float r4 = (float) r4
            int r5 = r0.f68643a
            int r6 = r5 / 2
            int r7 = r0.f68646c
            int r6 = r6 - r7
            int r8 = r0.f68647d
            int r9 = r8 / 2
            int r6 = r6 - r9
            float r9 = (float) r7
            float r10 = (float) r8
            float r10 = r10 / r2
            float r9 = r9 + r10
            float r10 = r0.f68648e
            double r11 = (double) r10
            r13 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            r12 = 0
            r15 = 0
            r16 = 1
            if (r11 < 0) goto L3c
            int r11 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r11 < 0) goto L45
        L3c:
            double r10 = (double) r10
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 >= 0) goto L48
            int r10 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r10 <= 0) goto L48
        L45:
            r10 = r16
            goto L49
        L48:
            r10 = r15
        L49:
            float r11 = (float) r5
            float r11 = r11 / r2
            int r11 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r11 <= 0) goto L52
            r11 = r16
            goto L53
        L52:
            r11 = r15
        L53:
            float r5 = (float) r5
            float r5 = r5 / r2
            int r7 = r7 * 2
            float r7 = (float) r7
            float r5 = r5 - r7
            float r7 = (float) r8
            float r5 = r5 - r7
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 >= 0) goto L62
            r5 = r16
            goto L63
        L62:
            r5 = r15
        L63:
            if (r10 == 0) goto L97
            float r7 = r1 / r3
            float r7 = java.lang.Math.abs(r7)
            double r7 = (double) r7
            float r10 = r0.f68648e
            double r12 = (double) r10
            double r9 = (double) r9
            r17 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            r21 = r3
            double r2 = (double) r6
            double r2 = r2 * r17
            double r9 = r9 / r2
            double r12 = r12 + r9
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 - r12
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = r2 / r9
            r9 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r2 * r9
            double r2 = java.lang.Math.toRadians(r2)
            double r2 = java.lang.Math.tan(r2)
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 >= 0) goto L99
            r2 = r16
            goto L9a
        L97:
            r21 = r3
        L99:
            r2 = r15
        L9a:
            if (r11 != 0) goto La0
            if (r5 != 0) goto La0
            if (r2 == 0) goto La2
        La0:
            r15 = r16
        La2:
            if (r15 != 0) goto Lbe
            float r2 = (float) r6
            float r1 = r1 * r2
            float r1 = r1 / r4
            float r3 = r21 * r2
            float r3 = r3 / r4
            int r2 = r0.f68643a
            float r2 = (float) r2
            r4 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r4
            float r2 = r2 - r1
            int r1 = r0.f68644b
            float r1 = (float) r1
            float r1 = r1 / r4
            float r1 = r1 - r3
            r3 = r20
            r3.set(r2, r1)
            r19.b()
        Lbe:
            r1 = r15 ^ 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.colorpicker.TPArcColorView.d(android.graphics.PointF, float, float):boolean");
    }

    private void e(Context context, AttributeSet attributeSet) {
        int iC = c(context, 10.0f);
        if (attributeSet == null) {
            this.f68647d = iC;
            this.f68648e = 0.66f;
            this.f68649f = ContextCompat.getColor(context, R.color.holo_orange_light);
            this.f68650g = ContextCompat.getColor(context, R.color.white);
            this.f68651i = ContextCompat.getColor(context, R.color.holo_blue_light);
            this.f68653k = ContextCompat.getColor(context, R.color.transparent);
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPArcColorView);
            this.f68647d = (int) typedArrayObtainStyledAttributes.getDimension(n.TPArcColorView_tp_stroke_width, iC);
            this.f68648e = typedArrayObtainStyledAttributes.getFloat(n.TPArcColorView_tp_percent, 0.66f);
            this.f68649f = typedArrayObtainStyledAttributes.getColor(n.TPArcColorView_tp_start_color, ContextCompat.getColor(context, R.color.holo_orange_light));
            this.f68650g = typedArrayObtainStyledAttributes.getColor(n.TPArcColorView_tp_middle_color, ContextCompat.getColor(context, R.color.white));
            this.f68651i = typedArrayObtainStyledAttributes.getColor(n.TPArcColorView_tp_end_color, ContextCompat.getColor(context, R.color.holo_blue_light));
            this.f68653k = typedArrayObtainStyledAttributes.getColor(n.TPArcColorView_tp_default_color, ContextCompat.getColor(context, R.color.transparent));
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.f68659r = paint;
        paint.setColor(ContextCompat.getColor(context, R.color.white));
        this.f68659r.setStyle(Paint.Style.FILL);
        this.f68659r.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f68660s = paint2;
        paint2.setColor(-1184275);
        this.f68660s.setStrokeWidth(c(context, 1.0f));
        this.f68660s.setStyle(Paint.Style.STROKE);
        this.f68660s.setAntiAlias(true);
        this.f68661v = new Path();
        int iC2 = c(context, 14.0f);
        this.f68661v.addCircle(0.0f, 0.0f, iC2, Path.Direction.CW);
        this.f68646c = iC2 - (this.f68647d / 2);
        Paint paint3 = new Paint();
        this.f68654o = paint3;
        paint3.setAntiAlias(true);
        this.f68654o.setStrokeWidth(this.f68647d);
        this.f68654o.setStyle(Paint.Style.STROKE);
        this.f68654o.setStrokeJoin(Paint.Join.ROUND);
        this.f68654o.setStrokeCap(Paint.Cap.ROUND);
        Paint paint4 = new Paint();
        this.f68655p = paint4;
        paint4.setColor(this.f68649f);
        this.f68655p.setAntiAlias(true);
        this.f68655p.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f68658q = paint5;
        paint5.setColor(this.f68651i);
        this.f68658q.setAntiAlias(true);
        this.f68658q.setStyle(Paint.Style.FILL);
        int i11 = this.f68653k;
        this.f68666y = new int[]{this.f68649f, this.f68650g, this.f68651i, i11, i11};
        this.f68667z = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        g();
    }

    private boolean f(PointF pointF, float f11, float f12) {
        float f13 = (this.f68643a / 2.0f) - f11;
        float f14 = (this.f68644b / 2.0f) - f12;
        float fSqrt = (float) Math.sqrt((f13 * f13) + (f14 * f14));
        float f15 = this.f68648e;
        boolean z11 = false;
        if (((((double) f15) >= 0.5d && f14 < 0.0f) || (((double) f15) < 0.5d && f14 > 0.0f)) && Math.abs(f13 / f14) < Math.tan(Math.toRadians(((1.0f - this.f68648e) / 2.0f) * 360.0f))) {
            z11 = true;
        }
        if (!z11 && fSqrt > 0.0f) {
            int i11 = this.f68643a;
            float f16 = ((i11 / 2) - this.f68646c) - (this.f68647d / 2);
            pointF.set((i11 / 2.0f) - ((f13 / fSqrt) * f16), (this.f68644b / 2.0f) - ((f14 / fSqrt) * f16));
            b();
        }
        return !z11;
    }

    private void g() {
        int i11 = this.f68649f;
        int i12 = (i11 & 16711680) >> 16;
        this.A = i12;
        int i13 = (i11 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        this.H = i13;
        int i14 = i11 & 255;
        this.B = i14;
        int i15 = this.f68650g;
        int i16 = (i15 & 16711680) >> 16;
        this.I = i16;
        int i17 = (i15 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        this.M = i17;
        int i18 = i15 & 255;
        this.L = i18;
        int i19 = this.f68651i;
        this.P = i16 - i12;
        this.W = i17 - i13;
        this.Q = i18 - i14;
        this.f68656p0 = ((16711680 & i19) >> 16) - i16;
        this.f68652i1 = ((65280 & i19) >> 8) - i17;
        this.f68645b1 = (i19 & 255) - i18;
    }

    private int getPickColor() {
        return a(getProgress());
    }

    public float getProgress() {
        double dAtan2;
        PointF pointF = this.f68664x;
        float f11 = pointF.x;
        float f12 = f11 - (this.f68643a / 2.0f);
        float f13 = pointF.y - (this.f68644b / 2.0f);
        if (f12 < 0.0f && f13 > 0.0f) {
            dAtan2 = -Math.atan2(Math.abs(f13), Math.abs(f12));
        } else if (f12 >= 0.0f || f13 >= 0.0f) {
            dAtan2 = ((f12 <= 0.0f || f13 >= 0.0f) ? Math.atan2(f13, f12) : -Math.atan2(Math.abs(f13), Math.abs(f12))) + 3.141592653589793d;
        } else {
            dAtan2 = Math.atan2(Math.abs(f13), Math.abs(f12));
        }
        float f14 = this.f68648e;
        float f15 = ((float) ((dAtan2 / 6.283185307179586d) + ((((double) f14) - 0.5d) / 2.0d))) / f14;
        double d11 = f15;
        if (d11 > 0.99d) {
            return 1.0f;
        }
        if (d11 < 0.01d) {
            return 0.0f;
        }
        return f15;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iSave = canvas.save();
        int i11 = this.f68643a;
        int i12 = i11 / 2;
        int i13 = this.f68644b / 2;
        int i14 = ((i11 / 2) - (this.f68647d / 2)) - this.f68646c;
        float f11 = this.f68648e;
        if (f11 > 0.97d && f11 < 1.0f) {
            f11 = 0.97f;
        }
        float f12 = f11;
        canvas.save();
        float f13 = f12 * 0.5f;
        float f14 = i12;
        float f15 = i13;
        canvas.rotate((0.75f - f13) * 360.0f, f14, f15);
        float[] fArr = this.f68667z;
        fArr[1] = f13;
        fArr[2] = f12;
        fArr[3] = f12;
        this.f68654o.setShader(new SweepGradient(f14, f15, this.f68666y, this.f68667z));
        canvas.drawCircle(f14, f15, i14, this.f68654o);
        canvas.restore();
        if (f12 > 0.0f) {
            if (f12 < 1.0f) {
                canvas.save();
                canvas.rotate(((int) Math.floor((f12 * 360.0f) / 2.0f)) - 0.5f, f14, f15);
                canvas.drawArc(this.f68663w, -90.0f, 180.0f, true, this.f68658q);
                canvas.restore();
            }
            canvas.save();
            canvas.rotate(((int) Math.floor((1.0f - (f12 / 2.0f)) * 360.0f)) + 0.5f, f14, f15);
            canvas.drawArc(this.f68663w, 90.0f, 180.0f, true, this.f68655p);
            canvas.restore();
        }
        canvas.save();
        PointF pointF = this.f68664x;
        canvas.translate(pointF.x, pointF.y);
        canvas.drawPath(this.f68661v, this.f68659r);
        canvas.drawPath(this.f68661v, this.f68660s);
        canvas.restore();
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f68643a = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f68644b = measuredHeight;
        RectF rectF = this.f68663w;
        int i13 = this.f68643a;
        int i14 = this.f68647d;
        rectF.left = (i13 / 2.0f) - (i14 / 2.0f);
        int i15 = this.f68646c;
        rectF.top = i15;
        rectF.right = (measuredHeight / 2.0f) + (i14 / 2.0f);
        rectF.bottom = i14 + i15;
        this.f68664x.set(i13 / 2.0f, i15 + (i14 / 2.0f));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f68657p1 = true;
            if (!d(this.f68664x, motionEvent.getX(), motionEvent.getY())) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            invalidate();
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                this.f68657p1 = true;
                if (f(this.f68664x, motionEvent.getX(), motionEvent.getY())) {
                    invalidate();
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (action != 3) {
                return true;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        return false;
    }

    public void setDefaultColor(int i11) {
        this.f68653k = i11;
        g();
        invalidate();
    }

    public void setEndColor(int i11) {
        this.f68651i = i11;
        g();
        invalidate();
    }

    public void setMiddleColor(int i11) {
        this.f68650g = i11;
        g();
        invalidate();
    }

    public void setOnColorChangedListener(a aVar) {
        this.f68662v1 = aVar;
    }

    public void setOnProgressListener(b bVar) {
        this.f68665x1 = bVar;
    }

    public void setProgress(float f11) {
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        float f12 = this.f68648e;
        double d11 = ((((double) f12) + 0.5d) * 3.141592653589793d) - (((double) ((f11 * f12) * 2.0f)) * 3.141592653589793d);
        double d12 = ((this.f68643a / 2.0f) - this.f68646c) - (this.f68647d / 2.0f);
        this.f68664x.set((float) ((Math.cos(d11) * d12) + ((double) (this.f68643a / 2))), (float) (((double) (this.f68644b / 2)) - (d12 * Math.sin(d11))));
        b();
        invalidate();
    }

    public void setStartColor(int i11) {
        this.f68649f = i11;
        g();
        invalidate();
    }

    public TPArcColorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68663w = new RectF();
        this.f68664x = new PointF();
        this.f68657p1 = false;
        this.f68662v1 = null;
        this.f68665x1 = null;
        e(context, attributeSet);
    }

    public TPArcColorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68663w = new RectF();
        this.f68664x = new PointF();
        this.f68657p1 = false;
        this.f68662v1 = null;
        this.f68665x1 = null;
        e(context, attributeSet);
    }
}
