package com.tplink.libtpcontrols.colorpicker;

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
import t50.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleColorView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f68668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f68669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f68670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f68671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f68672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PointF f68673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f68674g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f68675i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68676k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68677o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68678p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68679q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68680r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float[] f68681s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f68682v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f68683w;

    public interface a {
    }

    public TPCircleColorView(Context context) {
        this(context, null);
    }

    private boolean a(PointF pointF, float f11, float f12, boolean z11) {
        float fMin = Math.min(f11, this.f68676k);
        float fMin2 = Math.min(f12, this.f68677o);
        float f13 = (this.f68676k / 2.0f) - fMin;
        float f14 = (this.f68677o / 2.0f) - fMin2;
        float fSqrt = (float) Math.sqrt((f13 * f13) + (f14 * f14));
        int i11 = this.f68676k;
        boolean z12 = fSqrt > ((float) i11) / 2.0f;
        if (!z12 || !z11) {
            if (z12) {
                fMin = (i11 / 2.0f) - ((f13 * (i11 / 2.0f)) / fSqrt);
                fMin2 = (i11 / 2.0f) - ((f14 * (i11 / 2.0f)) / fSqrt);
            }
            pointF.set(fMin, fMin2);
        }
        return !z12;
    }

    public static int b(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private Bitmap c(int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        int[] iArr = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        for (int i13 = 0; i13 < 13; i13++) {
            fArr[0] = (i13 * 30) % 360;
            iArr[i13] = Color.HSVToColor(fArr);
        }
        iArr[12] = iArr[0];
        float f11 = i11 / 2.0f;
        float f12 = i12 / 2.0f;
        this.f68668a.setShader(new ComposeShader(new SweepGradient(f11, f12, iArr, (float[]) null), new RadialGradient(f11, f12, f11, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        new Canvas(bitmapCreateBitmap).drawCircle(f11, f12, f11, this.f68668a);
        return bitmapCreateBitmap;
    }

    private float d(float f11, float f12) {
        double d11 = this.f68676k / 2.0f;
        return (float) (((Math.atan2((d11 - ((double) f12)) / d11, (d11 - ((double) f11)) / d11) * 360.0d) / 6.283185307179586d) + 180.0d);
    }

    private float e(float f11, float f12) {
        double d11 = this.f68676k / 2.0f;
        double d12 = (d11 - ((double) f11)) / d11;
        double d13 = (d11 - ((double) f12)) / d11;
        return (float) Math.sqrt((d12 * d12) + (d13 * d13));
    }

    private void f(float f11, float f12) {
        double d11 = this.f68676k / 2.0f;
        double d12 = ((double) f12) * d11;
        double d13 = ((((double) f11) - 180.0d) / 360.0d) * 3.141592653589793d * 2.0d;
        this.f68673f.set((float) (d11 - (Math.cos(d13) * d12)), (float) (d11 - (d12 * Math.sin(d13))));
    }

    private void g() {
        float[] fArr = this.f68681s;
        PointF pointF = this.f68673f;
        fArr[0] = d(pointF.x, pointF.y);
        float[] fArr2 = this.f68681s;
        PointF pointF2 = this.f68673f;
        fArr2[1] = e(pointF2.x, pointF2.y);
        float[] fArr3 = this.f68681s;
        fArr3[2] = 1.0f;
        h(Color.HSVToColor(fArr3));
    }

    private void h(int i11) {
        this.f68669b.setColor(i11);
        this.f68683w = true;
        this.f68682v = false;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f68674g;
        int i11 = this.f68679q;
        int i12 = this.f68680r;
        canvas.drawBitmap(bitmap, i11 + i12, i11 + i12, (Paint) null);
        canvas.drawPath(this.f68672e, this.f68669b);
        canvas.save();
        canvas.clipPath(this.f68672e);
        PointF pointF = this.f68673f;
        canvas.translate(pointF.x, pointF.y);
        canvas.drawPath(this.f68671d, this.f68670c);
        canvas.restore();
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
        int iMax = Math.max(size, this.f68678p);
        setMeasuredDimension(iMax, iMax);
        this.f68676k = iMax;
        this.f68677o = iMax;
        this.f68672e.reset();
        Path path = this.f68672e;
        int i13 = this.f68676k;
        path.addCircle(i13 / 2.0f, this.f68677o / 2.0f, (i13 / 2.0f) - this.f68679q, Path.Direction.CW);
        if (this.f68674g == null) {
            int i14 = this.f68676k;
            int i15 = this.f68679q;
            int i16 = this.f68680r;
            this.f68674g = c(i14 - ((i15 + i16) * 2), i14 - ((i15 + i16) * 2));
        }
        float[] fArr = this.f68681s;
        f(fArr[0], fArr[1]);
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
            if (r0 == 0) goto L42
            if (r0 == r2) goto L34
            r3 = 2
            if (r0 == r3) goto L11
            r3 = 3
            if (r0 == r3) goto L34
            goto L3b
        L11:
            r4.f68682v = r2
            r4.f68683w = r1
            android.graphics.PointF r0 = r4.f68673f
            float r3 = r5.getX()
            float r5 = r5.getY()
            r4.a(r0, r3, r5, r1)
            r4.g()
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r2)
            t50.b r5 = r4.f68675i
            if (r5 == 0) goto L33
            r5.a(r1)
        L33:
            return r2
        L34:
            t50.b r0 = r4.f68675i
            if (r0 == 0) goto L3b
            r0.a(r2)
        L3b:
            r4.f68683w = r1
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L42:
            r4.f68682v = r2
            r4.f68683w = r1
            android.graphics.PointF r0 = r4.f68673f
            float r3 = r5.getX()
            float r5 = r5.getY()
            boolean r5 = r4.a(r0, r3, r5, r2)
            if (r5 == 0) goto L60
            r4.g()
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L60:
            t50.b r0 = r4.f68675i
            if (r0 == 0) goto L67
            r0.a(r1)
        L67:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.colorpicker.TPCircleColorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setColor(int i11) {
        if (i11 > 16777215) {
            i11 = 16777215;
        } else if (i11 < 0) {
            i11 = 0;
        }
        Color.colorToHSV(i11 | ViewCompat.MEASURED_STATE_MASK, this.f68681s);
        float[] fArr = this.f68681s;
        fArr[2] = 1.0f;
        f(fArr[0], fArr[1]);
        h(Color.HSVToColor(this.f68681s));
        if (this.f68683w) {
            return;
        }
        this.f68682v = false;
    }

    public void setOnTouchCancelListener(b bVar) {
        this.f68675i = bVar;
    }

    public TPCircleColorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68673f = new PointF();
        this.f68681s = new float[]{0.0f, 0.0f, 1.0f};
        this.f68682v = false;
        this.f68683w = false;
        this.f68678p = b(context, 200.0f);
        this.f68680r = b(context, 6.0f);
        this.f68679q = b(context, 3.0f);
        Paint paint = new Paint();
        this.f68668a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f68669b = paint2;
        paint2.setColor(-1);
        paint2.setStrokeWidth(this.f68679q);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f68670c = paint3;
        paint3.setColor(-1);
        paint3.setStrokeWidth(b(context, 3.0f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        Path path = new Path();
        this.f68671d = path;
        path.addCircle(0.0f, 0.0f, b(context, 16.0f), Path.Direction.CW);
        this.f68672e = new Path();
    }

    public void setOnColorListener(a aVar) {
    }
}
