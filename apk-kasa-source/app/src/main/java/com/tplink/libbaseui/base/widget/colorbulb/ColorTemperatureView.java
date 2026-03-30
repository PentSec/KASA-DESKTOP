package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.utils.h0;
import df0.g;
import java.util.concurrent.TimeUnit;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class ColorTemperatureView extends View {
    private int A;
    private b B;
    private io.reactivex.disposables.b H;
    private boolean I;
    int L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64994g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f64995i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f64996k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f64997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearGradient f64998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RectF f64999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RectF f65000r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f65001s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f65002v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f65003w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f65004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f65005y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f65006z;

    class a implements g<Long> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            int i11 = ColorTemperatureView.this.f65004x;
            if ((i11 != ColorTemperatureView.this.L || l11.longValue() == 0) && ColorTemperatureView.this.B != null) {
                ColorTemperatureView.this.B.f8(i11);
            }
            ColorTemperatureView colorTemperatureView = ColorTemperatureView.this;
            colorTemperatureView.L = i11;
            if (!colorTemperatureView.I || ColorTemperatureView.this.H == null) {
                return;
            }
            ColorTemperatureView.this.H.dispose();
        }
    }

    public interface b {
        void L9();

        void f8(int i11);

        void h1(int i11);
    }

    public ColorTemperatureView(Context context) {
        this(context, null);
    }

    private float e(int i11) {
        return (float) (((((double) (i11 - this.f64988a)) * 1.0d) * ((double) this.f64992e)) / ((double) this.f64990c));
    }

    private boolean f(float f11) {
        RectF rectF = this.f64999q;
        return f11 >= rectF.left && f11 <= rectF.right;
    }

    private boolean g(int i11) {
        return i11 == 2700 || i11 == 4500 || i11 == 5500;
    }

    private void i() {
        this.f65005y = true;
        b bVar = this.B;
        if (bVar != null) {
            bVar.L9();
        }
    }

    private int j(int i11) {
        int i12 = this.f64988a;
        return i11 < i12 ? i12 : Math.min(i11, this.f64989b);
    }

    private int k(float f11) {
        return (j((int) (((double) this.f64988a) + (((((double) f11) * 1.0d) / ((double) this.f64992e)) * ((double) this.f64990c)))) / 5) * 5;
    }

    private void l() {
        io.reactivex.disposables.b bVar = this.H;
        if (bVar != null) {
            bVar.dispose();
        }
        this.I = false;
        this.L = this.f65004x;
        this.H = q.c0(0L, 500L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).M0(new a());
    }

    private void m(int i11, int i12) {
        qb0.a.f("colorTemp", "currentColorTemp=" + i11 + ", lastMoveColorTemp=" + i12);
        if (!g(i12) && g(i11)) {
            h0.d(getContext(), 100L);
        }
    }

    private void setInnerSetColorTemp(int i11) {
        this.f65004x = i11;
        invalidate();
    }

    public int getColorTemp() {
        if (this.f65005y) {
            return this.f65004x;
        }
        return 0;
    }

    public boolean h() {
        return this.f65005y;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f64996k.setShader(this.f64998p);
        this.f64999q.set((getWidth() / 2) - (this.f64993f / 2), 0.0f, (getWidth() / 2) + (this.f64993f / 2), this.f64994g);
        RectF rectF = this.f64999q;
        int i11 = this.f65001s;
        canvas.drawRoundRect(rectF, i11, i11, this.f64996k);
        this.f64996k.setXfermode(null);
        if (this.f65005y) {
            float fE = e(this.f65004x);
            if (fE < 24.0f) {
                fE = 24.0f;
            } else {
                int i12 = this.f64992e;
                if (fE > i12 - 24) {
                    fE = i12 - 24;
                }
            }
            RectF rectF2 = this.f65000r;
            int i13 = this.f64991d;
            int i14 = this.f64993f;
            rectF2.set(((i13 - i14) / 2) - 10, fE - 20.0f, ((i13 + i14) / 2) + 10, fE + 20.0f);
            canvas.drawRoundRect(this.f65000r, 10.0f, 10.0f, this.f64997o);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        if (size < og0.b.a(getContext(), 74.0d)) {
            size = og0.b.a(getContext(), 74.0d);
        }
        setMeasuredDimension(size, this.A);
        this.f64991d = getMeasuredWidth();
        this.f64992e = getMeasuredHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            float r0 = r6.getX()
            float r1 = r6.getY()
            int r2 = r6.getAction()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L43
            r0 = 2
            if (r2 == r0) goto L19
            r0 = 3
            if (r2 == r0) goto L43
            goto L80
        L19:
            boolean r0 = r5.f65003w
            if (r0 == 0) goto L80
            float r6 = r5.f65002v
            float r1 = r1 - r6
            int r0 = (int) r1
            float r0 = (float) r0
            float r6 = r6 + r0
            int r6 = r5.k(r6)
            int r0 = r5.f65006z
            r5.m(r6, r0)
            r5.f65006z = r6
            r5.setInnerSetColorTemp(r6)
            com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView$b r0 = r5.B
            if (r0 == 0) goto L38
            r0.h1(r6)
        L38:
            r5.invalidate()
            android.view.ViewParent r6 = r5.getParent()
            r6.requestDisallowInterceptTouchEvent(r4)
            return r4
        L43:
            r5.f65003w = r3
            r5.I = r4
            goto L80
        L48:
            boolean r0 = r5.f(r0)
            if (r0 == 0) goto L7e
            r5.f65002v = r1
            r5.f65003w = r4
            r5.i()
            int r6 = r5.k(r1)
            int r0 = r5.f65006z
            r5.m(r6, r0)
            r5.f65006z = r6
            r5.setInnerSetColorTemp(r6)
            com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView$b r0 = r5.B
            if (r0 == 0) goto L6a
            r0.h1(r6)
        L6a:
            com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView$b r6 = r5.B
            if (r6 == 0) goto L71
            r6.L9()
        L71:
            android.view.ViewParent r6 = r5.getParent()
            r6.requestDisallowInterceptTouchEvent(r4)
            r5.I = r3
            r5.l()
            return r4
        L7e:
            r5.I = r4
        L80:
            boolean r6 = super.onTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setColorTemp(int i11) {
        this.f65004x = i11;
        i();
        invalidate();
    }

    public void setColorTempRange(int i11, int i12) {
        if (i11 > i12) {
            return;
        }
        this.f64988a = i11;
        this.f64989b = i12;
        this.f64990c = i12 - i11;
        if (i11 == i12) {
            this.f64990c = 1;
        }
        this.f65004x = j(this.f65004x);
        invalidate();
    }

    public void setOnColorTemperatureListener(b bVar) {
        this.B = bVar;
    }

    public void setSelectRectColor(int i11) {
        this.f64997o.setColor(i11);
    }

    public void setSelectedStatus(boolean z11) {
        if (this.f65005y != z11) {
            this.f65005y = z11;
            invalidate();
        }
    }

    public void setWidthAndHeight(int i11, int i12) {
        this.f64993f = i11;
        this.f64994g = i12;
        this.A = i12;
    }

    public ColorTemperatureView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorTemperatureView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64988a = 2500;
        this.f64989b = 6500;
        this.f64990c = 4000;
        this.f65003w = false;
        this.f65004x = 2700;
        this.f65005y = false;
        this.f65006z = 2700;
        this.I = true;
        this.f64993f = og0.b.a(context, 60.0d);
        this.f64994g = og0.b.a(context, 240.0d);
        this.f64998p = new LinearGradient(0.0f, 0.0f, 0.0f, this.f64994g, new int[]{-15821, -657931, -9124865}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.f64995i = paint;
        paint.setColor(-1717986919);
        this.f64995i.setStrokeWidth(2.0f);
        this.f64995i.setPathEffect(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f));
        this.f64996k = new Paint(1);
        this.f64999q = new RectF();
        Paint paint2 = new Paint(1);
        this.f64997o = paint2;
        paint2.setColor(Color.parseColor("#F2F2F2"));
        this.f64997o.setStyle(Paint.Style.STROKE);
        this.f64997o.setStrokeWidth(12.0f);
        this.f65000r = new RectF();
        this.f65001s = og0.b.a(context, 10.0d);
        this.A = og0.b.a(context, 240.0d);
    }
}
