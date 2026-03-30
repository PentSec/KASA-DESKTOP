package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.s;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(17)
public final class DummySurface extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f6733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f6734e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6737c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EGLSurfaceTexture f6738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f6739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Error f6740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private RuntimeException f6741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private DummySurface f6742e;

        public b() {
            super("ExoPlayer:DummySurface");
        }

        private void b(int secureMode) {
            com.google.android.exoplayer2.util.a.e(this.f6738a);
            this.f6738a.h(secureMode);
            this.f6742e = new DummySurface(this, this.f6738a.g(), secureMode != 0);
        }

        private void d() {
            com.google.android.exoplayer2.util.a.e(this.f6738a);
            this.f6738a.i();
        }

        public DummySurface a(int secureMode) {
            boolean z11;
            start();
            this.f6739b = new Handler(getLooper(), this);
            this.f6738a = new EGLSurfaceTexture(this.f6739b);
            synchronized (this) {
                z11 = false;
                this.f6739b.obtainMessage(1, secureMode, 0).sendToTarget();
                while (this.f6742e == null && this.f6741d == null && this.f6740c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z11 = true;
                    }
                }
            }
            if (z11) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f6741d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f6740c;
            if (error == null) {
                return (DummySurface) com.google.android.exoplayer2.util.a.e(this.f6742e);
            }
            throw error;
        }

        public void c() {
            com.google.android.exoplayer2.util.a.e(this.f6739b);
            this.f6739b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            int i11 = msg.what;
            try {
                if (i11 != 1) {
                    if (i11 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(msg.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    s.d("DummySurface", "Failed to initialize dummy surface", e11);
                    this.f6740c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    s.d("DummySurface", "Failed to initialize dummy surface", e12);
                    this.f6741d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    private static int a(Context context) {
        if (m.h(context)) {
            return m.i() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        if (!f6734e) {
            f6733d = a(context);
            f6734e = true;
        }
        return f6733d != 0;
    }

    public static DummySurface c(Context context, boolean secure) {
        com.google.android.exoplayer2.util.a.g(!secure || b(context));
        return new b().a(secure ? f6733d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f6736b) {
            if (!this.f6737c) {
                this.f6736b.c();
                this.f6737c = true;
            }
        }
    }

    private DummySurface(b thread, SurfaceTexture surfaceTexture, boolean secure) {
        super(surfaceTexture);
        this.f6736b = thread;
        this.f6735a = secure;
    }
}
