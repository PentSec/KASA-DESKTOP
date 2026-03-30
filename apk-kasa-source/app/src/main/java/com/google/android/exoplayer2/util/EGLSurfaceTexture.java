package com.google.android.exoplayer2.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(17)
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f6569g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f6570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f6571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private EGLDisplay f6572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private EGLContext f6573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private EGLSurface f6574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private SurfaceTexture f6575f;

    public static final class GlException extends RuntimeException {
        private GlException(String msg) {
            super(msg);
        }
    }

    public interface b {
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, null);
    }

    private static EGLConfig a(EGLDisplay display) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(display, f6569g, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!zEglChooseConfig || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new GlException(s0.B("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfig;
    }

    private static EGLContext b(EGLDisplay display, EGLConfig config, int secureMode) {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(display, config, EGL14.EGL_NO_CONTEXT, secureMode == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext != null) {
            return eGLContextEglCreateContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    private static EGLSurface c(EGLDisplay display, EGLConfig config, EGLContext context, int secureMode) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (secureMode == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(display, config, secureMode == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new GlException("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(display, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, context)) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new GlException("eglMakeCurrent failed");
    }

    private static void e(int[] textureIdHolder) {
        GLES20.glGenTextures(1, textureIdHolder, 0);
        m.b();
    }

    private static EGLDisplay f() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new GlException("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw new GlException("eglInitialize failed");
    }

    public SurfaceTexture g() {
        return (SurfaceTexture) com.google.android.exoplayer2.util.a.e(this.f6575f);
    }

    public void h(int secureMode) {
        EGLDisplay eGLDisplayF = f();
        this.f6572c = eGLDisplayF;
        EGLConfig eGLConfigA = a(eGLDisplayF);
        EGLContext eGLContextB = b(this.f6572c, eGLConfigA, secureMode);
        this.f6573d = eGLContextB;
        this.f6574e = c(this.f6572c, eGLConfigA, eGLContextB, secureMode);
        e(this.f6571b);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6571b[0]);
        this.f6575f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    public void i() {
        this.f6570a.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f6575f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f6571b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f6572c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f6572c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f6574e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f6572c, this.f6574e);
            }
            EGLContext eGLContext = this.f6573d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f6572c, eGLContext);
            }
            if (s0.f6669a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f6572c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f6572c);
            }
            this.f6572c = null;
            this.f6573d = null;
            this.f6574e = null;
            this.f6575f = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f6570a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        d();
        SurfaceTexture surfaceTexture = this.f6575f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public EGLSurfaceTexture(Handler handler, @Nullable b callback) {
        this.f6570a = handler;
        this.f6571b = new int[1];
    }

    private void d() {
    }
}
