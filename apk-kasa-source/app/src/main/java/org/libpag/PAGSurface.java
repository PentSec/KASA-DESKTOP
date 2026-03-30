package org.libpag;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.view.Surface;
import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGSurface {
    long nativeSurface;
    private Surface surface = null;
    private int textureID = 0;

    static {
        a.d("libpag");
        nativeInit();
    }

    private PAGSurface(long j11) {
        this.nativeSurface = j11;
    }

    public static PAGSurface FromSurface(Surface surface) {
        return FromSurface(surface, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture) {
        return FromSurfaceTexture(surfaceTexture, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromTexture(int i11, int i12, int i13) {
        return FromTexture(i11, i12, i13, false);
    }

    public static PAGSurface FromTextureForAsyncThread(int i11, int i12, int i13) {
        return FromTextureForAsyncThread(i11, i12, i13, false);
    }

    private static native long SetupFromSurfaceWithGLContext(Surface surface, long j11);

    public static native long SetupFromTexture(int i11, int i12, int i13, boolean z11, boolean z12);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean clearAll();

    protected void finalize() {
        nativeFinalize();
    }

    public native void freeCache();

    public native int height();

    @Deprecated
    public native boolean present();

    public void release() {
        nativeRelease();
    }

    public native void updateSize();

    public native int width();

    public static PAGSurface FromSurface(Surface surface, EGLContext eGLContext) {
        if (surface == null) {
            return null;
        }
        long jSetupFromSurfaceWithGLContext = SetupFromSurfaceWithGLContext(surface, (eGLContext == null || eGLContext == EGL14.EGL_NO_CONTEXT) ? 0L : eGLContext.getNativeHandle());
        if (jSetupFromSurfaceWithGLContext == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromSurfaceWithGLContext);
        pAGSurface.surface = surface;
        return pAGSurface;
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture, EGLContext eGLContext) {
        if (surfaceTexture == null) {
            return null;
        }
        return FromSurface(new Surface(surfaceTexture), eGLContext);
    }

    public static PAGSurface FromTexture(int i11, int i12, int i13, boolean z11) {
        long jSetupFromTexture = SetupFromTexture(i11, i12, i13, z11, false);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.textureID = i11;
        return pAGSurface;
    }

    public static PAGSurface FromTextureForAsyncThread(int i11, int i12, int i13, boolean z11) {
        long jSetupFromTexture = SetupFromTexture(i11, i12, i13, z11, true);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.textureID = i11;
        return pAGSurface;
    }
}
