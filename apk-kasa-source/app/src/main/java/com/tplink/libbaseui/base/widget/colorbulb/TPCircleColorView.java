package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import df0.g;
import java.util.concurrent.TimeUnit;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleColorView extends View {
    private boolean A;
    private boolean B;
    private io.reactivex.disposables.b H;
    private boolean I;
    private int L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f65022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f65023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f65024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f65025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f65026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PointF f65027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f65028g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f65029i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f65030k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private t50.b f65031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f65032p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f65033q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f65034r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f65035s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f65036v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f65037w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f65038x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float[] f65039y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f65040z;

    class a implements g<Long> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            int iS = TPCircleColorView.this.s();
            if (iS != TPCircleColorView.this.L || l11.longValue() == 0) {
                if (TPCircleColorView.this.f65029i != null) {
                    TPCircleColorView.this.f65029i.H8(iS);
                }
                if (TPCircleColorView.this.f65030k != null) {
                    c cVar = TPCircleColorView.this.f65030k;
                    TPCircleColorView tPCircleColorView = TPCircleColorView.this;
                    int iRound = Math.round(tPCircleColorView.q(tPCircleColorView.f65027f.x, TPCircleColorView.this.f65027f.y));
                    TPCircleColorView tPCircleColorView2 = TPCircleColorView.this;
                    cVar.m8(iRound, Math.round(tPCircleColorView2.r(tPCircleColorView2.f65027f.x, TPCircleColorView.this.f65027f.y) * 100.0f));
                }
            }
            TPCircleColorView.this.L = iS;
            if (!TPCircleColorView.this.I || TPCircleColorView.this.H == null) {
                return;
            }
            TPCircleColorView.this.H.dispose();
        }
    }

    public interface b {
        void H8(int i11);

        void o3();

        void u5(int i11, boolean z11);
    }

    public interface c {
        void m8(int i11, int i12);
    }

    public TPCircleColorView(Context context) {
        this(context, null);
    }

    private PointF k(PointF pointF) {
        PointF pointF2 = new PointF();
        pointF2.set(pointF.x, pointF.y);
        float f11 = (float) (((double) this.f65033q) / 2.0d);
        float fSqrt = (float) Math.sqrt(Math.pow(pointF2.x - f11, 2.0d) + Math.pow(pointF2.y - f11, 2.0d));
        float f12 = f11 - (this.f65032p * 2.0f);
        if (fSqrt > f12) {
            pointF2.set((((pointF2.x - f11) / fSqrt) * f12) + f11, (f12 * ((pointF2.y - f11) / fSqrt)) + f11);
        }
        return pointF2;
    }

    private boolean l(PointF pointF, float f11, float f12, boolean z11) {
        float fMin = Math.min(f11, this.f65033q);
        float fMin2 = Math.min(f12, this.f65034r);
        float f13 = (this.f65033q / 2) - fMin;
        float f14 = (this.f65034r / 2) - fMin2;
        float fSqrt = (float) Math.sqrt((f13 * f13) + (f14 * f14));
        boolean z12 = fSqrt > ((float) (this.f65033q / 2));
        if (!z12 || !z11) {
            if (z12) {
                fMin = (r3 / 2) - ((f13 * (r3 / 2)) / fSqrt);
                fMin2 = (r3 / 2) - ((f14 * (r3 / 2)) / fSqrt);
            }
            pointF.set(fMin, fMin2);
        }
        return !z12;
    }

    public static int m(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private Bitmap o(int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        int[] iArr = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        for (int i13 = 0; i13 < 13; i13++) {
            fArr[0] = (i13 * 30) % 360;
            iArr[i13] = Color.HSVToColor(fArr);
        }
        iArr[12] = iArr[0];
        float f11 = i11 / 2;
        float f12 = i12 / 2;
        this.f65022a.setShader(new ComposeShader(new SweepGradient(f11, f12, iArr, (float[]) null), new RadialGradient(f11, f12, f11, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        new Canvas(bitmapCreateBitmap).drawCircle(f11, f12, f11, this.f65022a);
        return bitmapCreateBitmap;
    }

    private void p() {
        this.B = true;
        b bVar = this.f65029i;
        if (bVar != null) {
            bVar.o3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q(float f11, float f12) {
        double d11 = this.f65035s / 2;
        double d12 = this.f65033q / 2;
        return (float) (((Math.atan2((d12 - ((double) f12)) / d11, (d12 - ((double) f11)) / d11) * 360.0d) / 6.283185307179586d) + 180.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float r(float f11, float f12) {
        double d11 = this.f65035s / 2;
        double d12 = this.f65033q / 2;
        double d13 = (d12 - ((double) f11)) / d11;
        double d14 = (d12 - ((double) f12)) / d11;
        return (float) Math.sqrt((d13 * d13) + (d14 * d14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int s() {
        PointF pointF = this.f65027f;
        PointF pointF2 = this.f65027f;
        return Color.HSVToColor(new float[]{q(pointF.x, pointF.y), r(pointF2.x, pointF2.y), 1.0f}) & 16777215;
    }

    private void t(float f11, float f12) {
        double d11 = this.f65035s / 2;
        double d12 = this.f65033q / 2;
        double d13 = d11 * ((double) f12);
        double d14 = ((((double) f11) - 180.0d) / 360.0d) * 3.141592653589793d * 2.0d;
        this.f65027f.set((float) (d12 - (Math.cos(d14) * d13)), (float) (d12 - (d13 * Math.sin(d14))));
    }

    private void u() {
        io.reactivex.disposables.b bVar = this.H;
        if (bVar != null) {
            bVar.dispose();
        }
        this.I = false;
        this.L = s();
        this.H = q.c0(0L, 500L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).M0(new a());
    }

    private void v() {
        float[] fArr = this.f65039y;
        PointF pointF = this.f65027f;
        fArr[0] = q(pointF.x, pointF.y);
        float[] fArr2 = this.f65039y;
        PointF pointF2 = this.f65027f;
        fArr2[1] = r(pointF2.x, pointF2.y);
        float[] fArr3 = this.f65039y;
        fArr3[2] = 1.0f;
        w(Color.HSVToColor(fArr3));
    }

    private void w(int i11) {
        this.f65023b.setColor(i11);
        b bVar = this.f65029i;
        if (bVar != null) {
            bVar.u5(i11 & 16777215, this.f65040z);
        }
        this.A = true;
        this.f65040z = false;
        invalidate();
    }

    public boolean n() {
        return this.B;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f65028g;
        int i11 = this.f65037w;
        int i12 = this.f65038x;
        canvas.drawBitmap(bitmap, i11 + i12, i11 + i12, (Paint) null);
        if (this.B) {
            canvas.drawPath(this.f65026e, this.f65023b);
            canvas.save();
            canvas.clipPath(this.f65026e);
            PointF pointFK = k(this.f65027f);
            canvas.translate(pointFK.x, pointFK.y);
            canvas.drawPath(this.f65025d, this.f65024c);
            canvas.restore();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode == 0) {
            size = size2;
        } else if (mode2 != 0) {
            size = Math.min(size, size2);
        }
        int iMax = Math.max(size, this.f65036v);
        setMeasuredDimension(iMax, iMax);
        this.f65033q = iMax;
        this.f65034r = iMax;
        this.f65026e.reset();
        Path path = this.f65026e;
        int i13 = this.f65033q;
        path.addCircle(i13 / 2, this.f65034r / 2, (i13 / 2) - this.f65037w, Path.Direction.CW);
        if (this.f65028g == null) {
            int i14 = this.f65033q - ((this.f65037w + this.f65038x) * 2);
            this.f65035s = i14;
            this.f65028g = o(i14, i14);
        }
        float[] fArr = this.f65039y;
        t(fArr[0], fArr[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L44
            if (r0 == r2) goto L34
            r3 = 2
            if (r0 == r3) goto L11
            r3 = 3
            if (r0 == r3) goto L34
            goto L3d
        L11:
            r4.f65040z = r2
            r4.A = r1
            android.graphics.PointF r0 = r4.f65027f
            float r3 = r5.getX()
            float r5 = r5.getY()
            r4.l(r0, r3, r5, r1)
            r4.v()
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r2)
            t50.b r5 = r4.f65031o
            if (r5 == 0) goto L33
            r5.a(r1)
        L33:
            return r2
        L34:
            r4.I = r2
            t50.b r0 = r4.f65031o
            if (r0 == 0) goto L3d
            r0.a(r2)
        L3d:
            r4.A = r1
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L44:
            r4.f65040z = r2
            r4.A = r1
            r4.I = r1
            r4.p()
            android.graphics.PointF r0 = r4.f65027f
            float r3 = r5.getX()
            float r5 = r5.getY()
            boolean r5 = r4.l(r0, r3, r5, r2)
            if (r5 == 0) goto L67
            r4.v()
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L67:
            t50.b r0 = r4.f65031o
            if (r0 == 0) goto L6e
            r0.a(r1)
        L6e:
            r4.u()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setColor(int i11) {
        if (i11 > 16777215) {
            i11 = 16777215;
        } else if (i11 < 0) {
            i11 = 0;
        }
        Color.colorToHSV(i11 | ViewCompat.MEASURED_STATE_MASK, this.f65039y);
        float[] fArr = this.f65039y;
        int i12 = (int) fArr[0];
        int i13 = (int) (fArr[1] * 100.0f);
        fArr[0] = (float) (((double) i12) * 1.0d);
        fArr[1] = (float) ((((double) i13) * 1.0d) / 100.0d);
        fArr[2] = 1.0f;
        p();
        float[] fArr2 = this.f65039y;
        t(fArr2[0], fArr2[1]);
        w(Color.HSVToColor(this.f65039y));
        if (this.A) {
            return;
        }
        this.f65040z = false;
    }

    public void setOnColorListener(b bVar) {
        this.f65029i = bVar;
    }

    public void setOnColorSampleListener(c cVar) {
        this.f65030k = cVar;
    }

    public void setOnTouchCancelListener(t50.b bVar) {
        this.f65031o = bVar;
    }

    public void setSelectedStatus(boolean z11) {
        if (this.B != z11) {
            this.B = z11;
            invalidate();
        }
    }

    public TPCircleColorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65027f = new PointF();
        this.f65029i = null;
        this.f65030k = null;
        this.f65039y = new float[]{0.0f, 0.0f, 1.0f};
        this.f65040z = false;
        this.A = false;
        this.B = false;
        this.I = true;
        this.f65036v = m(context, 200.0f);
        this.f65038x = m(context, 6.0f);
        this.f65037w = m(context, 3.0f);
        Paint paint = new Paint();
        this.f65022a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f65023b = paint2;
        paint2.setColor(-1);
        paint2.setStrokeWidth(this.f65037w);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f65024c = paint3;
        paint3.setColor(-1);
        paint3.setStrokeWidth(m(context, 3.0f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        Path path = new Path();
        this.f65025d = path;
        float fM = m(context, 9.0f);
        this.f65032p = fM;
        path.addCircle(0.0f, 0.0f, fM, Path.Direction.CW);
        this.f65026e = new Path();
    }

    public void setColor(int i11, int i12) {
        float[] fArr = this.f65039y;
        fArr[0] = (float) (((double) i11) * 1.0d);
        fArr[1] = (float) ((((double) i12) * 1.0d) / 100.0d);
        fArr[2] = 1.0f;
        p();
        float[] fArr2 = this.f65039y;
        t(fArr2[0], fArr2[1]);
        w(Color.HSVToColor(this.f65039y));
        if (this.A) {
            return;
        }
        this.f65040z = false;
    }
}
