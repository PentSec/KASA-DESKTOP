package com.tplink.libtpcontrols.tppulltorefresh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcontrols.f;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f69276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f69277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f69278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f69280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f69281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f69282g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f69283i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f69284k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f69285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f69286p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f69287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f69288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f69289s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f69290v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f69291w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69292x;

    public TPCircleProgressBar(Context context) {
        this(context, null, -1);
    }

    private int a(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void b(Canvas canvas) {
        canvas.save();
        canvas.rotate(this.f69280e + 20.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawCircle(getWidth() - (this.f69279d / 2.0f), getHeight() / 2.0f, this.f69279d / 2.0f, this.f69276a);
        canvas.restore();
    }

    private void c(Canvas canvas) {
        this.f69276a.setStrokeWidth(this.f69279d);
        this.f69276a.setStyle(Paint.Style.STROKE);
        int i11 = this.f69279d;
        RectF rectF = new RectF(i11 / 2.0f, i11 / 2.0f, getWidth() - (this.f69279d / 2.0f), getHeight() - (this.f69279d / 2.0f));
        float f11 = this.f69281f;
        canvas.drawArc(rectF, f11, ((this.f69280e + 360.0f) - f11) % 360.0f, false, this.f69276a);
        this.f69276a.setStrokeWidth(0.0f);
        this.f69276a.setStyle(Paint.Style.FILL);
        canvas.save();
        canvas.rotate(this.f69281f, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawCircle(getWidth() - (this.f69279d / 2.0f), getHeight() / 2.0f, this.f69279d / 2.0f, this.f69276a);
        canvas.restore();
        canvas.save();
        canvas.rotate(this.f69280e, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawCircle(getWidth() - (this.f69279d / 2.0f), getHeight() / 2.0f, this.f69279d / 2.0f, this.f69276a);
        canvas.restore();
    }

    private void d(Context context) {
        this.f69279d = a(2.0f);
        Paint paint = new Paint();
        this.f69276a = paint;
        paint.setColor(ContextCompat.getColor(context, f.common_tplink_yellow));
        this.f69276a.setAntiAlias(true);
    }

    private void j(long j11) {
        if (this.f69289s) {
            long j12 = this.f69286p + j11;
            this.f69286p = j12;
            long j13 = this.f69284k;
            if (j12 >= j13) {
                this.f69286p = j13;
                this.f69289s = false;
                this.f69287q = 0L;
            }
            if (this.f69285o) {
                float f11 = this.f69281f + ((this.f69282g / 1000.0f) * j11);
                this.f69281f = f11;
                long j14 = this.f69286p;
                if (j14 <= j13) {
                    float f12 = this.f69277b;
                    float f13 = this.f69278c;
                    this.f69280e = f11 + f13 + (((f12 - f13) / j13) * j14);
                } else {
                    this.f69280e = f11 + this.f69277b;
                }
            } else {
                float f14 = this.f69280e + ((this.f69282g / 1000.0f) * j11);
                this.f69280e = f14;
                long j15 = this.f69286p;
                if (j15 <= j13) {
                    float f15 = this.f69277b;
                    this.f69281f = (f14 + 360.0f) - (f15 - (((f15 - this.f69278c) / j13) * j15));
                } else {
                    this.f69281f = (f14 + 360.0f) - this.f69278c;
                }
            }
        } else {
            long j16 = this.f69287q + j11;
            this.f69287q = j16;
            long j17 = this.f69283i;
            if (j16 >= j17) {
                this.f69287q = j17;
                this.f69289s = true;
                this.f69286p = 0L;
                this.f69285o = true ^ this.f69285o;
            }
            float f16 = this.f69280e;
            float f17 = this.f69282g;
            float f18 = j11;
            this.f69280e = f16 + ((f17 / 1000.0f) * f18);
            this.f69281f += (f17 / 1000.0f) * f18;
        }
        this.f69280e %= 360.0f;
        this.f69281f %= 360.0f;
    }

    public boolean e() {
        return this.f69288r;
    }

    public void f() {
        this.f69289s = true;
        this.f69285o = true;
        this.f69286p = 0L;
        this.f69287q = 0L;
        this.f69281f = 0.0f;
        this.f69280e = this.f69278c;
        invalidate();
    }

    public void g() {
        this.f69288r = true;
        this.f69290v = SystemClock.uptimeMillis();
        invalidate();
    }

    public void h() {
        this.f69288r = true;
        f();
        invalidate();
    }

    public void i() {
        this.f69288r = false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f69276a.setStyle(Paint.Style.STROKE);
        this.f69276a.setStrokeWidth(this.f69279d);
        c(canvas);
        b(canvas);
        if (this.f69288r) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            j(jUptimeMillis - this.f69290v);
            invalidate();
            this.f69290v = jUptimeMillis;
        }
    }

    public void setProgress(float f11) {
        if (f11 < 0.0f) {
            this.f69291w = 0.0f;
        } else if (f11 > 1.0f) {
            this.f69291w = 1.0f;
        } else {
            this.f69291w = f11;
        }
        if (this.f69288r) {
            this.f69288r = false;
        }
        this.f69289s = true;
        this.f69285o = true;
        float f12 = this.f69284k;
        float f13 = this.f69291w;
        this.f69286p = (long) (f12 * f13);
        this.f69281f = 0.0f;
        float f14 = this.f69277b;
        float f15 = this.f69278c;
        this.f69280e = ((f14 - f15) * f13) + f15;
        invalidate();
    }

    public void setProgressBarColor(int i11) {
        this.f69292x = i11;
        this.f69276a.setColor(i11);
    }

    public TPCircleProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public TPCircleProgressBar(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69277b = 270.0f;
        this.f69278c = 16.0f;
        this.f69280e = 270.0f;
        this.f69281f = 0.0f;
        this.f69282g = 360.0f;
        this.f69283i = 200L;
        this.f69284k = 460L;
        this.f69285o = false;
        this.f69286p = 0L;
        this.f69287q = 0L;
        this.f69288r = false;
        this.f69289s = false;
        this.f69290v = 0L;
        this.f69292x = -1;
        d(context);
    }
}
