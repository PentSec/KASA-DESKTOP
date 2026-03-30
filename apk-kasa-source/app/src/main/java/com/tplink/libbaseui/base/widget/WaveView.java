package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WaveView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f64764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f64765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f64766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f64767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Interpolator f64769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<b> f64770g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64771i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f64772k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f64773o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f64774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f64775q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WaveView.this.f64771i) {
                WaveView.this.i();
                WaveView waveView = WaveView.this;
                waveView.postDelayed(waveView.f64775q, WaveView.this.f64768e);
            }
        }
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f64777a = System.currentTimeMillis();

        public b() {
        }

        public int b() {
            return (int) ((1.0f - WaveView.this.f64769f.getInterpolation(((System.currentTimeMillis() - this.f64777a) * 1.0f) / WaveView.this.f64767d)) * 255.0f);
        }

        public float c() {
            return WaveView.this.f64764a + (WaveView.this.f64769f.getInterpolation(((System.currentTimeMillis() - this.f64777a) * 1.0f) / WaveView.this.f64767d) * (WaveView.this.f64766c - WaveView.this.f64764a));
        }
    }

    public WaveView(Context context) {
        super(context);
        this.f64765b = 0.9f;
        this.f64767d = 1500L;
        this.f64768e = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.f64769f = new LinearInterpolator();
        this.f64770g = new ArrayList();
        this.f64775q = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f64774p < this.f64768e) {
            return;
        }
        this.f64770g.add(new b());
        invalidate();
        this.f64774p = jCurrentTimeMillis;
    }

    public void j() {
        if (this.f64771i) {
            return;
        }
        this.f64771i = true;
        this.f64775q.run();
    }

    public void k() {
        this.f64771i = false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Iterator<b> it = this.f64770g.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (System.currentTimeMillis() - next.f64777a < this.f64767d) {
                this.f64773o.setAlpha(next.b());
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, next.c(), this.f64773o);
            } else {
                it.remove();
            }
        }
        if (this.f64770g.size() > 0) {
            postInvalidateDelayed(10L);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        if (this.f64772k) {
            return;
        }
        this.f64766c = (Math.min(i11, i12) * this.f64765b) / 2.0f;
    }

    public void setColor(int i11) {
        this.f64773o.setColor(i11);
    }

    public void setDuration(long j11) {
        this.f64767d = j11;
    }

    public void setInitialRadius(float f11) {
        this.f64764a = f11;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f64769f = interpolator;
        if (interpolator == null) {
            this.f64769f = new LinearInterpolator();
        }
    }

    public void setMaxRadius(float f11) {
        this.f64766c = f11;
        this.f64772k = true;
    }

    public void setMaxRadiusRate(float f11) {
        this.f64765b = f11;
    }

    public void setSpeed(int i11) {
        this.f64768e = i11;
    }

    public void setStyle(Paint.Style style) {
        this.f64773o.setStyle(style);
    }

    public WaveView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64765b = 0.9f;
        this.f64767d = 1500L;
        this.f64768e = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.f64769f = new LinearInterpolator();
        this.f64770g = new ArrayList();
        this.f64775q = new a();
        this.f64773o = new Paint(1);
        setStyle(Paint.Style.FILL);
    }
}
