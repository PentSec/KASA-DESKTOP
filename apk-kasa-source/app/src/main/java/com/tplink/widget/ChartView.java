package com.tplink.widget;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.tplink.common.j;
import com.tplink.libtpmediastatistics.SSLClient;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;
import u7.f;

/* JADX INFO: loaded from: classes4.dex */
public class ChartView extends View {
    private float A;
    private int B;
    private int H;
    private int I;
    private int L;
    private float M;
    private int M1;
    private int P;
    private int Q;
    private Map<Integer, Float> V1;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f71945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f71946b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f71947b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f71948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f71949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f71950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f71951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f71952g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f71953i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Bitmap f71954i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f71955k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f71956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f71957p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f71958p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Bitmap f71959p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f71960q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f71961r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Rect f71962s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f71963v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f71964v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Rect f71965w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f71966x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f71967x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f71968y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f71969y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f71970z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChartView.this.invalidate();
        }
    }

    private int a(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void b(Canvas canvas, Rect rect, int i11) {
        this.f71946b.setColor(i11);
        this.f71946b.setStyle(Paint.Style.FILL);
        this.f71946b.setStrokeWidth(1.0f);
        canvas.drawRect(this.f71962s, this.f71946b);
    }

    private void c(Canvas canvas, int i11) {
        float f11;
        if (this.P == -1) {
            return;
        }
        float fK = k(this.V1, this.B + i11);
        if (fK < 0.0f) {
            return;
        }
        Rect rect = this.f71965w;
        float f12 = rect.left + (this.f71960q * i11);
        float f13 = rect.bottom - (this.M * fK);
        this.f71954i1.getHeight();
        String str = new DecimalFormat("0.00").format(fK);
        if (!this.f71963v.equals("")) {
            str = str + SSLClient.WHITE_SPACE + this.f71963v;
        }
        this.f71949d.setColor(-1);
        Paint.FontMetrics fontMetrics = this.f71949d.getFontMetrics();
        float fMeasureText = this.f71949d.measureText(str);
        float f14 = fontMetrics.bottom;
        float f15 = fontMetrics.top;
        int i12 = ((int) fMeasureText) + 20 + 10;
        int i13 = (int) f12;
        int i14 = i13 + 8;
        int i15 = (int) (f13 - (r6 / 2));
        int i16 = i14 + i12;
        int i17 = ((int) (f14 - f15)) + 10 + i15;
        float f16 = (f13 + ((f14 - f15) / 2.0f)) - fontMetrics.descent;
        if (i16 < this.f71965w.right) {
            canvas.drawBitmap(this.f71954i1, (Rect) null, new Rect(i14, i15, i16, i17), (Paint) null);
            f11 = i14 + 20;
        } else {
            int i18 = i13 - 8;
            int i19 = i18 - i12;
            canvas.drawBitmap(this.f71959p1, (Rect) null, new Rect(i19, i15, i18, i17), (Paint) null);
            f11 = i19 + 10;
        }
        canvas.drawText(str, f11, f16, this.f71949d);
    }

    private void d(Canvas canvas, float f11, float f12, float f13, float f14) {
        Path path = new Path();
        path.moveTo(f11, f12);
        path.lineTo(f13, f14);
        canvas.drawPath(path, this.f71948c);
    }

    private void e(Canvas canvas) {
        l();
        for (int i11 = 0; i11 < this.f71955k + 1; i11++) {
            float f11 = this.f71966x;
            int i12 = this.f71965w.bottom;
            float f12 = i11;
            float f13 = this.f71961r;
            d(canvas, f11, i12 - (f12 * f13), r2.left + this.f71970z, i12 - (f12 * f13));
        }
        for (int i13 = 0; i13 < this.f71953i + 1; i13++) {
            float f14 = this.f71966x;
            float f15 = i13;
            float f16 = this.f71960q;
            int i14 = this.f71965w.bottom;
            d(canvas, f14 + (f15 * f16), i14 - this.A, f14 + (f15 * f16), i14);
        }
    }

    private void f(Canvas canvas, int i11, boolean z11) {
        String strValueOf = String.valueOf(this.B + i11);
        Paint.FontMetrics fontMetrics = this.f71949d.getFontMetrics();
        float f11 = fontMetrics.bottom - fontMetrics.top;
        float fMeasureText = this.f71949d.measureText(strValueOf);
        float f12 = this.f71965w.bottom + (this.f71957p[3] / 2);
        float f13 = this.f71960q;
        float f14 = fMeasureText / 2.0f;
        float f15 = ((r4.left + (i11 * f13)) - f14) + ((this.H / 10.0f) * f13);
        float f16 = f11 / 2.0f;
        float f17 = (f12 + f16) - fontMetrics.descent;
        if (z11) {
            this.f71949d.setColor(-1);
            this.f71952g.setColor(getResources().getColor(f.chart_label_orange));
            canvas.drawCircle(f14 + f15, f12, f16 + 2.0f, this.f71952g);
        } else {
            this.f71949d.setColor(this.M1);
        }
        canvas.drawText(strValueOf, f15, f17, this.f71949d);
    }

    private void g(Canvas canvas, int i11, boolean z11) {
        float fK = k(this.V1, this.B + i11);
        if (fK < 0.0f) {
            return;
        }
        float f11 = this.f71960q;
        Rect rect = this.f71965w;
        float f12 = rect.left + (f11 * i11) + ((this.H / 10.0f) * f11);
        float f13 = rect.bottom - (fK * this.M);
        if (f12 > rect.right) {
            return;
        }
        this.f71952g.setStyle(Paint.Style.FILL);
        this.f71952g.setStrokeWidth(1.0f);
        if (!z11) {
            this.f71952g.setColor(this.f71964v1);
            canvas.drawCircle(f12, f13, a(4.0f), this.f71952g);
            this.f71952g.setColor(-1);
            canvas.drawCircle(f12, f13, a(2.0f), this.f71952g);
            return;
        }
        this.f71952g.setColor(getResources().getColor(f.chart_point_out_yellow));
        this.f71952g.setAlpha(100);
        canvas.drawCircle(f12, f13, a(8.0f), this.f71952g);
        this.f71952g.setColor(getResources().getColor(f.chart_point_in_yellow));
        this.f71952g.setAlpha(100);
        canvas.drawCircle(f12, f13, a(4.0f), this.f71952g);
        this.f71952g.setColor(-1);
        canvas.drawCircle(f12, f13, a(2.0f), this.f71952g);
    }

    private void h(Canvas canvas) {
        float f11;
        float f12;
        int i11;
        Iterator<Map.Entry<Integer, Float>> it = this.V1.entrySet().iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            Float value = it.next().getValue();
            if (value.floatValue() > fFloatValue) {
                fFloatValue = value.floatValue();
            }
        }
        float f13 = fFloatValue + 1.0f;
        this.M = (float) ((((double) this.A) * 0.8d) / ((double) f13));
        j.a("ChartView", "scaleInY:" + this.M + ", maxValue: " + f13);
        Rect rect = this.f71965w;
        float f14 = (float) rect.left;
        float f15 = (float) rect.bottom;
        Path path = new Path();
        path.moveTo(f14, f15);
        int i12 = this.H;
        float f16 = (i12 / 10.0f) * this.f71960q;
        if (i12 == 0) {
            int i13 = 0;
            float f17 = f15;
            float f18 = f14;
            while (i13 <= this.f71953i) {
                float fJ = j(k(this.V1, this.B + i13));
                Rect rect2 = this.f71965w;
                float f19 = rect2.left + (this.f71960q * i13);
                float f21 = rect2.bottom - (fJ * this.M);
                canvas.drawLine(f18, f17, f19, f21, this.f71950e);
                path.lineTo(f19, f21);
                i13++;
                f17 = f21;
                f18 = f19;
            }
            f12 = f18;
            f11 = f17;
        } else {
            f11 = f15;
            f12 = f14;
            int i14 = -1;
            while (i14 <= this.f71953i) {
                float fJ2 = j(k(this.V1, this.B + i14));
                if (i14 == -1) {
                    i11 = this.f71965w.left;
                    float fJ3 = j(k(this.V1, this.B));
                    fJ2 = (int) (fJ3 + ((this.H / 10.0f) * (fJ2 - fJ3)));
                } else {
                    if (i14 == this.f71953i) {
                        int i15 = this.f71965w.right;
                        fJ2 = (int) (fJ2 + ((this.H / 10.0f) * (j(k(this.V1, (this.B + r6) - 1)) - fJ2)));
                        i11 = i15;
                    } else {
                        i11 = (int) ((i14 * this.f71960q) + f16 + this.f71965w.left);
                    }
                }
                float f22 = i11;
                float f23 = this.f71965w.bottom - (fJ2 * this.M);
                canvas.drawLine(f12, f11, f22, f23, this.f71950e);
                path.lineTo(f22, f23);
                i14++;
                f11 = f23;
                f12 = f22;
            }
        }
        Rect rect3 = this.f71965w;
        float f24 = rect3.right;
        float f25 = rect3.bottom;
        path.lineTo(f24, f25);
        canvas.drawLine(f12, f11, f24, f25, this.f71950e);
        canvas.drawPath(path, this.f71951f);
    }

    private int i(int i11, int i12) {
        if (this.f71962s.contains(this.Q, this.W)) {
            return (int) (((double) ((this.Q - this.f71965w.left) / this.f71960q)) + 0.5d);
        }
        return -1;
    }

    private float j(float f11) {
        if (f11 < 0.0f) {
            return 0.0f;
        }
        return f11;
    }

    private float k(Map<Integer, Float> map, int i11) {
        Float f11;
        if (map == null || (f11 = map.get(Integer.valueOf(i11))) == null || f11.floatValue() < 0.0f) {
            return -1.0f;
        }
        return f11.floatValue();
    }

    private void l() {
        this.f71960q = this.f71965w.width() / this.f71953i;
        int iHeight = (int) (this.f71965w.height() / this.f71960q);
        this.f71955k = iHeight;
        if (iHeight < 5) {
            this.f71955k = iHeight + 1;
        }
        this.f71961r = this.f71965w.height() / this.f71955k;
        j.a("ChartView", "hGap: " + this.f71960q + ", vGap: " + this.f71961r + "numYLabel: " + this.f71955k);
        Rect rect = this.f71965w;
        this.f71966x = (float) rect.left;
        this.f71970z = this.f71960q * ((float) this.f71953i);
        float f11 = this.f71961r * ((float) this.f71955k);
        this.A = f11;
        this.f71968y = ((float) rect.bottom) - f11;
    }

    public void m() {
        this.f71945a.post(new a());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.f71962s);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.f71965w;
        Rect rect2 = this.f71962s;
        int i11 = rect2.left;
        int[] iArr = this.f71957p;
        rect.left = i11 + iArr[0];
        rect.top = rect2.top + iArr[1];
        rect.right = measuredWidth - iArr[2];
        rect.bottom = measuredHeight - iArr[3];
        b(canvas, rect2, -1);
        e(canvas);
        int i12 = this.H;
        if (i12 < 0) {
            this.B++;
            this.H = i12 + 10;
        }
        h(canvas);
        int i13 = 0;
        while (i13 <= this.f71953i) {
            boolean z11 = this.P == i13;
            f(canvas, i13, z11);
            g(canvas, i13, z11);
            i13++;
        }
        c(canvas, this.P);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i11;
        Log.i("ChartView", "ACTION: " + motionEvent.getAction());
        if (motionEvent.getAction() == 0) {
            this.Q = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.W = y11;
            int i12 = this.P;
            int i13 = i(this.Q, y11);
            this.P = i13;
            if (i12 != i13) {
                m();
            }
        }
        if (motionEvent.getAction() == 2) {
            this.f71958p0 = (int) motionEvent.getX();
            this.f71947b1 = (int) motionEvent.getY();
            int i14 = this.f71958p0 - this.Q;
            Log.i("ChartView", "startX:" + this.B);
            int i15 = (int) ((((float) i14) / this.f71960q) * 10.0f);
            if (Math.abs(i15) >= 1) {
                Log.i("ChartView", "abs(moveX):" + i14);
                int i16 = this.H + i15;
                this.H = i16;
                this.P = -1;
                int i17 = this.B;
                if (i17 != 1 || i16 <= 0) {
                    int i18 = this.f71956o;
                    int i19 = this.f71953i;
                    if (i17 == i18 - i19 && i16 < 0) {
                        this.B = i18 - i19;
                        this.H = 0;
                    } else if (i16 > 9) {
                        this.B = i17 - 1;
                        this.H = 0;
                    } else if (i16 < -9) {
                        this.B = i17 + 1;
                        this.H = 0;
                    }
                } else {
                    this.B = 1;
                    this.H = 0;
                }
                int i21 = this.B;
                if (i21 != this.I || this.H != this.L) {
                    this.I = i21;
                    this.L = this.H;
                    this.Q = this.f71958p0;
                    this.W = this.f71947b1;
                    m();
                }
            }
        } else if (motionEvent.getAction() == 1 && (i11 = this.H) != 0) {
            if (i11 >= 5) {
                this.B--;
                this.H = 0;
            } else if (i11 <= -5) {
                this.B++;
                this.H = 0;
            } else {
                this.H = 0;
            }
            m();
        }
        return true;
    }

    public void setCurrentValueIndex(int i11) {
        int i12 = (i11 - this.f71953i) + 1;
        this.B = i12 > 0 ? i11 >= this.f71956o ? i12 - 1 : i12 : 1;
    }

    public void setData(Map<Integer, Float> map) {
        if (map != null) {
            this.V1 = map;
            int size = map.size();
            this.f71956o = size;
            int i11 = this.f71953i;
            if (size <= i11) {
                this.f71956o = i11 + 1;
            }
        }
    }

    public void setFillColor(int i11) {
        this.f71969y1 = i11;
        this.f71951f.setColor(i11);
    }

    public void setLabelColor(int i11) {
        this.M1 = i11;
        this.f71949d.setColor(i11);
    }

    public void setLineColor(int i11) {
        this.f71967x1 = i11;
        this.f71950e.setColor(i11);
    }

    public void setPointColor(int i11) {
        this.f71964v1 = i11;
    }

    public void setValueUnit(String str) {
        this.f71963v = str;
    }
}
