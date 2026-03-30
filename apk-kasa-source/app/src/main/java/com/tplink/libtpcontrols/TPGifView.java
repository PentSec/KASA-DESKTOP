package com.tplink.libtpcontrols;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class TPGifView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Movie f68370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f68371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f68373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f68374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68375g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68376i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68377k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f68380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f68381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f68382s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f68383v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f68384w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f68385x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f68386y;

    public interface a {
    }

    public TPGifView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas) {
        this.f68370b.setTime(this.f68372d);
        canvas.save();
        float f11 = this.f68376i;
        canvas.scale(f11, f11);
        Movie movie = this.f68370b;
        float f12 = this.f68374f;
        float f13 = this.f68376i;
        movie.draw(canvas, f12 / f13, this.f68375g / f13);
        canvas.restore();
    }

    @SuppressLint({"NewApi"})
    private void b() {
        if (this.f68379p) {
            postInvalidateOnAnimation();
        }
    }

    private void c() {
        this.f68380q = false;
        this.f68381r = false;
        this.f68371c = 0L;
        this.f68372d = 0;
        this.f68373e = 0L;
        this.f68386y = 0;
        this.f68379p = true;
    }

    @SuppressLint({"NewApi"})
    private void d(Context context, AttributeSet attributeSet, int i11) {
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPGifView, i11, 0);
        this.f68369a = typedArrayObtainStyledAttributes.getResourceId(n.TPGifView_gif, -1);
        this.f68380q = typedArrayObtainStyledAttributes.getBoolean(n.TPGifView_paused, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f68369a != -1) {
            this.f68370b = Movie.decodeStream(getResources().openRawResource(this.f68369a));
        }
    }

    private void e() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f68371c == 0) {
            this.f68371c = jUptimeMillis;
        }
        int iDuration = this.f68370b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        int i11 = this.f68385x;
        if (i11 <= 0) {
            this.f68372d = (int) ((jUptimeMillis - this.f68371c) % ((long) iDuration));
            return;
        }
        long j11 = this.f68371c;
        long j12 = jUptimeMillis - j11;
        int i12 = this.f68386y;
        if (j12 <= (i12 + 1) * iDuration) {
            this.f68372d = (int) ((jUptimeMillis - j11) % ((long) iDuration));
            return;
        }
        int i13 = i12 + 1;
        this.f68386y = i13;
        if (i13 < i11) {
            this.f68372d = (int) ((jUptimeMillis - j11) % ((long) iDuration));
        } else {
            this.f68380q = true;
            this.f68381r = true;
        }
    }

    private void f() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f68371c == 0) {
            this.f68371c = jUptimeMillis;
        }
        int iDuration = this.f68370b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.f68373e == 0) {
            this.f68373e = this.f68372d;
        }
        long j11 = (jUptimeMillis - this.f68371c) % ((long) iDuration);
        long j12 = this.f68373e;
        int i11 = ((int) (j11 + j12)) % iDuration;
        this.f68372d = i11;
        if (i11 < j12) {
            this.f68373e = 0L;
            this.f68380q = true;
            this.f68381r = true;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68370b != null) {
            if (this.f68382s) {
                a(canvas);
                return;
            }
            if (this.f68380q) {
                boolean z11 = this.f68381r;
                a(canvas);
                return;
            }
            if (this.f68383v) {
                e();
            } else if (this.f68384w) {
                f();
            }
            a(canvas);
            b();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f68374f = (getWidth() - this.f68377k) / 2.0f;
        this.f68375g = (getHeight() - this.f68378o) / 2.0f;
        this.f68379p = getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        Movie movie = this.f68370b;
        if (movie == null) {
            setMeasuredDimension(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f68370b.height();
        int size = View.MeasureSpec.getSize(i11);
        float f11 = 1.0f / (iWidth / size);
        this.f68376i = f11;
        this.f68377k = size;
        int i13 = (int) (iHeight * f11);
        this.f68378o = i13;
        setMeasuredDimension(size, i13);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i11) {
        super.onScreenStateChanged(i11);
        this.f68379p = i11 == 1;
        b();
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        super.onVisibilityChanged(view, i11);
        this.f68379p = i11 == 0;
        b();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        this.f68379p = i11 == 0;
        b();
    }

    public void setFrameMoveProgress(int i11) {
        this.f68382s = true;
        setProgress(i11);
    }

    public void setFrameMovieResource(int i11) {
        this.f68369a = i11;
        this.f68382s = true;
        this.f68383v = false;
        this.f68384w = false;
        this.f68370b = Movie.decodeStream(getResources().openRawResource(this.f68369a));
        c();
        requestLayout();
    }

    public void setMovie(Movie movie) {
        this.f68370b = movie;
        c();
        requestLayout();
    }

    public void setMovieProgress(int i11) {
        this.f68382s = false;
        this.f68383v = false;
        this.f68384w = true;
        this.f68380q = false;
        setProgress(i11);
    }

    public void setMovieResource(int i11) {
        this.f68369a = i11;
        this.f68370b = Movie.decodeStream(getResources().openRawResource(this.f68369a));
        c();
        requestLayout();
    }

    public void setMovieTime(int i11) {
        this.f68382s = false;
        this.f68383v = false;
        this.f68384w = true;
        this.f68372d = i11;
        invalidate();
    }

    public void setPaused(boolean z11) {
        this.f68380q = z11;
        if (!z11) {
            this.f68371c = SystemClock.uptimeMillis() - ((long) this.f68372d);
        }
        invalidate();
    }

    public void setProgress(int i11) {
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > 100) {
            i11 = 100;
        }
        int iDuration = this.f68370b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        this.f68372d = (i11 * iDuration) / 100;
        invalidate();
    }

    public void setTimes(int i11) {
        this.f68385x = i11;
    }

    public TPGifView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPGifView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68379p = true;
        this.f68380q = false;
        this.f68381r = false;
        this.f68382s = false;
        this.f68383v = true;
        this.f68384w = false;
        this.f68385x = 0;
        this.f68386y = 0;
        d(context, attributeSet, i11);
    }

    public void setOnCompletedListener(a aVar) {
    }
}
