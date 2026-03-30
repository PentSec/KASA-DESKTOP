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
public class TPV2GifView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Movie f68606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f68607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f68609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f68610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68611g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68612i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68613k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f68616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f68617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f68618s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f68619v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f68620w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f68621x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f68622y;

    public interface a {
    }

    public TPV2GifView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas) {
        this.f68606b.setTime(this.f68608d);
        canvas.save();
        float f11 = this.f68612i;
        canvas.scale(f11, f11);
        Movie movie = this.f68606b;
        float f12 = this.f68610f;
        float f13 = this.f68612i;
        movie.draw(canvas, f12 / f13, this.f68611g / f13);
        canvas.restore();
    }

    private void b() {
        this.f68616q = false;
        this.f68617r = false;
        this.f68607c = 0L;
        this.f68608d = 0;
        this.f68609e = 0L;
        this.f68622y = 0;
        this.f68615p = true;
    }

    @SuppressLint({"NewApi"})
    private void c(Context context, AttributeSet attributeSet, int i11) {
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPGifView, i11, 0);
        this.f68605a = typedArrayObtainStyledAttributes.getResourceId(n.TPGifView_gif, -1);
        this.f68616q = typedArrayObtainStyledAttributes.getBoolean(n.TPGifView_paused, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f68605a != -1) {
            this.f68606b = Movie.decodeStream(getResources().openRawResource(this.f68605a));
        }
    }

    private void d() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f68607c == 0) {
            this.f68607c = jUptimeMillis;
        }
        int iDuration = this.f68606b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        int i11 = this.f68621x;
        if (i11 <= 0) {
            this.f68608d = (int) ((jUptimeMillis - this.f68607c) % ((long) iDuration));
            return;
        }
        long j11 = this.f68607c;
        long j12 = jUptimeMillis - j11;
        int i12 = this.f68622y;
        if (j12 <= (i12 + 1) * iDuration) {
            this.f68608d = (int) ((jUptimeMillis - j11) % ((long) iDuration));
            return;
        }
        int i13 = i12 + 1;
        this.f68622y = i13;
        if (i13 < i11) {
            this.f68608d = (int) ((jUptimeMillis - j11) % ((long) iDuration));
            return;
        }
        this.f68616q = true;
        this.f68617r = true;
        this.f68608d = iDuration - 1;
    }

    private void e() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f68607c == 0) {
            this.f68607c = jUptimeMillis;
        }
        int iDuration = this.f68606b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.f68609e == 0) {
            this.f68609e = this.f68608d;
        }
        long j11 = (jUptimeMillis - this.f68607c) % ((long) iDuration);
        long j12 = this.f68609e;
        int i11 = ((int) (j11 + j12)) % iDuration;
        this.f68608d = i11;
        if (i11 < j12) {
            this.f68609e = 0L;
            this.f68616q = true;
            this.f68617r = true;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68606b != null) {
            if (this.f68618s) {
                a(canvas);
                return;
            }
            if (this.f68616q) {
                boolean z11 = this.f68617r;
                a(canvas);
                return;
            }
            if (this.f68619v) {
                d();
            } else if (this.f68620w) {
                e();
            }
            a(canvas);
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f68610f = (getWidth() - this.f68613k) / 2.0f;
        this.f68611g = (getHeight() - this.f68614o) / 2.0f;
        this.f68615p = getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        Movie movie = this.f68606b;
        if (movie == null) {
            setMeasuredDimension(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f68606b.height();
        int size = View.MeasureSpec.getSize(i11);
        float f11 = 1.0f / (iWidth / size);
        this.f68612i = f11;
        this.f68613k = size;
        int i13 = (int) (iHeight * f11);
        this.f68614o = i13;
        setMeasuredDimension(size, i13);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i11) {
        super.onScreenStateChanged(i11);
        this.f68615p = i11 == 1;
        invalidate();
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        super.onVisibilityChanged(view, i11);
        this.f68615p = i11 == 0;
        invalidate();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        this.f68615p = i11 == 0;
        invalidate();
    }

    public void setFrameMoveProgress(int i11) {
        this.f68618s = true;
        setProgress(i11);
    }

    public void setFrameMovieResource(int i11) {
        this.f68605a = i11;
        this.f68618s = true;
        this.f68619v = false;
        this.f68620w = false;
        this.f68606b = Movie.decodeStream(getResources().openRawResource(this.f68605a));
        b();
        requestLayout();
    }

    public void setMovie(Movie movie) {
        this.f68606b = movie;
        b();
        requestLayout();
    }

    public void setMovieProgress(int i11) {
        this.f68618s = false;
        this.f68619v = false;
        this.f68620w = true;
        this.f68616q = false;
        setProgress(i11);
    }

    public void setMovieResource(int i11) {
        this.f68605a = i11;
        this.f68606b = Movie.decodeStream(getResources().openRawResource(this.f68605a));
        b();
        requestLayout();
    }

    public void setMovieTime(int i11) {
        this.f68618s = false;
        this.f68619v = false;
        this.f68620w = true;
        this.f68608d = i11;
        invalidate();
    }

    public void setPaused(boolean z11) {
        this.f68616q = z11;
        if (!z11) {
            this.f68607c = SystemClock.uptimeMillis() - ((long) this.f68608d);
        }
        invalidate();
    }

    public void setProgress(int i11) {
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > 100) {
            i11 = 100;
        }
        int iDuration = this.f68606b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        this.f68608d = (i11 * iDuration) / 100;
        invalidate();
    }

    public void setTimes(int i11) {
        this.f68621x = i11;
    }

    public TPV2GifView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPV2GifView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68615p = true;
        this.f68616q = false;
        this.f68617r = false;
        this.f68618s = false;
        this.f68619v = true;
        this.f68620w = false;
        this.f68621x = 0;
        this.f68622y = 0;
        c(context, attributeSet, i11);
    }

    public void setOnCompletedListener(a aVar) {
    }
}
