package com.felipecsl.gifimageview.library;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class GifImageView extends ImageView implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.felipecsl.gifimageview.library.a f3605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f3606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f3607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread f3610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3611g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f3612i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f3613k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GifImageView.this.f3606b == null || GifImageView.this.f3606b.isRecycled()) {
                return;
            }
            GifImageView gifImageView = GifImageView.this;
            gifImageView.setImageBitmap(gifImageView.f3606b);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GifImageView.this.f3606b = null;
            GifImageView.this.f3605a = null;
            GifImageView.this.f3610f = null;
            GifImageView.this.f3609e = false;
        }
    }

    public interface c {
    }

    public interface d {
    }

    public GifImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3607c = new Handler(Looper.getMainLooper());
        this.f3611g = -1L;
        this.f3612i = new a();
        this.f3613k = new b();
    }

    private boolean f() {
        return this.f3608d && this.f3605a != null && this.f3610f == null;
    }

    public void g() {
        this.f3608d = false;
        this.f3609e = true;
        i();
        this.f3607c.post(this.f3613k);
    }

    public long getFramesDisplayDuration() {
        return this.f3611g;
    }

    public int getGifHeight() {
        return this.f3605a.g();
    }

    public int getGifWidth() {
        return this.f3605a.k();
    }

    public c getOnAnimationStop() {
        return null;
    }

    public d getOnFrameAvailable() {
        return null;
    }

    public void h() {
        this.f3608d = true;
        if (f()) {
            Thread thread = new Thread(this);
            this.f3610f = thread;
            thread.start();
        }
    }

    public void i() {
        this.f3608d = false;
        Thread thread = this.f3610f;
        if (thread != null) {
            thread.interrupt();
            this.f3610f = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jNanoTime;
        if (this.f3609e) {
            this.f3607c.post(this.f3613k);
            return;
        }
        int iE = this.f3605a.e();
        do {
            for (int i11 = 0; i11 < iE && this.f3608d; i11++) {
                try {
                    long jNanoTime2 = System.nanoTime();
                    this.f3606b = this.f3605a.j();
                    jNanoTime = (System.nanoTime() - jNanoTime2) / 1000000;
                    try {
                    } catch (ArrayIndexOutOfBoundsException e11) {
                        e = e11;
                        Log.w("GifDecoderView", e);
                    } catch (IllegalArgumentException e12) {
                        e = e12;
                        Log.w("GifDecoderView", e);
                    }
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e13) {
                    e = e13;
                    jNanoTime = 0;
                }
                if (!this.f3608d) {
                    break;
                }
                this.f3607c.post(this.f3612i);
                if (!this.f3608d) {
                    break;
                }
                this.f3605a.a();
                try {
                    int i12 = (int) (((long) this.f3605a.i()) - jNanoTime);
                    if (i12 > 0) {
                        long j11 = this.f3611g;
                        if (j11 <= 0) {
                            j11 = i12;
                        }
                        Thread.sleep(j11);
                    }
                } catch (Exception unused) {
                }
            }
        } while (this.f3608d);
    }

    public void setBytes(byte[] bArr) {
        com.felipecsl.gifimageview.library.a aVar = new com.felipecsl.gifimageview.library.a();
        this.f3605a = aVar;
        try {
            aVar.l(bArr);
            this.f3605a.a();
            if (f()) {
                Thread thread = new Thread(this);
                this.f3610f = thread;
                thread.start();
            }
        } catch (OutOfMemoryError e11) {
            this.f3605a = null;
            Log.e("GifDecoderView", e11.getMessage(), e11);
        }
    }

    public void setFramesDisplayDuration(long j11) {
        this.f3611g = j11;
    }

    public GifImageView(Context context) {
        super(context);
        this.f3607c = new Handler(Looper.getMainLooper());
        this.f3611g = -1L;
        this.f3612i = new a();
        this.f3613k = new b();
    }

    public void setOnAnimationStop(c cVar) {
    }

    public void setOnFrameAvailable(d dVar) {
    }
}
