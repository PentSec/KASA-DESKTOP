package com.tplink.iot.devicefeature.tss.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import java.util.ArrayList;
import java.util.List;
import mg0.b;

/* JADX INFO: loaded from: classes4.dex */
public class ScaleCircleNavigator extends View implements ng0.a, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f39583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f39584g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<PointF> f39585i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SparseArray<Float> f39586k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f39587o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f39588p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f39589q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f39590r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f39591s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f39592v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f39593w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Interpolator f39594x;

    public interface a {
        void a(int i11);
    }

    public ScaleCircleNavigator(Context context) {
        super(context);
        this.f39580c = -3355444;
        this.f39581d = -7829368;
        this.f39584g = new Paint(1);
        this.f39585i = new ArrayList();
        this.f39586k = new SparseArray<>();
        this.f39592v = true;
        this.f39593w = new b();
        this.f39594x = new LinearInterpolator();
        g(context);
    }

    private void g(Context context) {
        this.f39591s = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f39578a = og0.b.a(context, 3.0d);
        this.f39579b = og0.b.a(context, 4.0d);
        this.f39582e = og0.b.a(context, 12.0d);
        this.f39593w.k(this);
        this.f39593w.l(true);
    }

    private int h(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f39579b * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    private int i(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        int i12 = this.f39583f;
        if (i12 <= 0) {
            return getPaddingLeft() + getPaddingRight();
        }
        return getPaddingRight() + ((i12 - 1) * this.f39578a * 2) + (this.f39579b * 2) + ((i12 - 1) * this.f39582e) + getPaddingLeft();
    }

    private void k() {
        this.f39585i.clear();
        if (this.f39583f > 0) {
            int iRound = Math.round(getHeight() / 2.0f);
            int i11 = (this.f39578a * 2) + this.f39582e;
            int paddingLeft = this.f39579b + getPaddingLeft();
            for (int i12 = 0; i12 < this.f39583f; i12++) {
                this.f39585i.add(new PointF(paddingLeft, iRound));
                paddingLeft += i11;
            }
        }
    }

    @Override // mg0.b.a
    public void a(int i11, int i12, float f11, boolean z11) {
        if (this.f39592v) {
            this.f39586k.put(i11, Float.valueOf(this.f39578a + ((this.f39579b - r3) * this.f39594x.getInterpolation(f11))));
            invalidate();
        }
    }

    @Override // mg0.b.a
    public void b(int i11, int i12) {
        if (this.f39592v) {
            return;
        }
        this.f39586k.put(i11, Float.valueOf(this.f39578a));
        invalidate();
    }

    @Override // mg0.b.a
    public void c(int i11, int i12) {
        if (this.f39592v) {
            return;
        }
        this.f39586k.put(i11, Float.valueOf(this.f39579b));
        invalidate();
    }

    @Override // mg0.b.a
    public void d(int i11, int i12, float f11, boolean z11) {
        if (this.f39592v) {
            this.f39586k.put(i11, Float.valueOf(this.f39579b + ((this.f39578a - r3) * this.f39594x.getInterpolation(f11))));
            invalidate();
        }
    }

    public void j() {
        k();
        requestLayout();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int size = this.f39585i.size();
        for (int i11 = 0; i11 < size; i11++) {
            PointF pointF = this.f39585i.get(i11);
            float fFloatValue = this.f39586k.get(i11, Float.valueOf(this.f39578a)).floatValue();
            this.f39584g.setColor(og0.a.a((fFloatValue - this.f39578a) / (this.f39579b - r5), this.f39580c, this.f39581d));
            canvas.drawCircle(pointF.x, getHeight() / 2.0f, fFloatValue, this.f39584g);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        k();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(i(i11), h(i12));
    }

    @Override // ng0.a
    public void onPageScrollStateChanged(int i11) {
        this.f39593w.h(i11);
    }

    @Override // ng0.a
    public void onPageScrolled(int i11, float f11, int i12) {
        this.f39593w.i(i11, f11, i12);
    }

    @Override // ng0.a
    public void onPageSelected(int i11) {
        this.f39593w.j(i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f39588p != null && Math.abs(x11 - this.f39589q) <= this.f39591s && Math.abs(y11 - this.f39590r) <= this.f39591s) {
                float f11 = Float.MAX_VALUE;
                int i11 = 0;
                for (int i12 = 0; i12 < this.f39585i.size(); i12++) {
                    float fAbs = Math.abs(this.f39585i.get(i12).x - x11);
                    if (fAbs < f11) {
                        i11 = i12;
                        f11 = fAbs;
                    }
                }
                this.f39588p.a(i11);
            }
        } else if (this.f39587o) {
            this.f39589q = x11;
            this.f39590r = y11;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(a aVar) {
        if (!this.f39587o) {
            this.f39587o = true;
        }
        this.f39588p = aVar;
    }

    public void setCircleCount(int i11) {
        this.f39583f = i11;
        this.f39593w.m(i11);
    }

    public void setCircleSpacing(int i11) {
        this.f39582e = i11;
        k();
        invalidate();
    }

    public void setFollowTouch(boolean z11) {
        this.f39592v = z11;
    }

    public void setMaxRadius(int i11) {
        this.f39579b = i11;
        k();
        invalidate();
    }

    public void setMinRadius(int i11) {
        this.f39578a = i11;
        k();
        invalidate();
    }

    public void setNormalCircleColor(@ColorInt int i11) {
        this.f39580c = i11;
        invalidate();
    }

    public void setSelectedCircleColor(@ColorInt int i11) {
        this.f39581d = i11;
        invalidate();
    }

    public void setSkimOver(boolean z11) {
        this.f39593w.l(z11);
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f39594x = interpolator;
        if (interpolator == null) {
            this.f39594x = new LinearInterpolator();
        }
    }

    public void setTouchable(boolean z11) {
        this.f39587o = z11;
    }

    @Override // ng0.a
    public void e() {
    }

    @Override // ng0.a
    public void f() {
    }
}
