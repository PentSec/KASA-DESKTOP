package org.libpag;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes8.dex */
public class VideoSurface implements SurfaceTexture.OnFrameAvailableListener {
    private static int HandlerThreadCount;
    private static final Object handlerLock = new Object();
    private static HandlerThread handlerThread;
    private Surface outputSurface;
    private SurfaceTexture surfaceTexture;
    private int width = 0;
    private int height = 0;
    private final Object frameSyncObject = new Object();
    private boolean frameAvailable = false;
    private boolean released = false;

    private static VideoSurface Make(int i11, int i12) {
        VideoSurface videoSurface = new VideoSurface();
        videoSurface.width = i11;
        videoSurface.height = i12;
        synchronized (handlerLock) {
            StartHandlerThread();
            if (Build.VERSION.SDK_INT >= 26) {
                videoSurface.surfaceTexture = new SurfaceTexture(false);
            } else {
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                videoSurface.surfaceTexture = surfaceTexture;
                surfaceTexture.detachFromGLContext();
            }
            videoSurface.surfaceTexture.setOnFrameAvailableListener(videoSurface, new Handler(handlerThread.getLooper()));
        }
        videoSurface.outputSurface = new Surface(videoSurface.surfaceTexture);
        return videoSurface;
    }

    private static synchronized void StartHandlerThread() {
        HandlerThreadCount++;
        if (handlerThread == null) {
            HandlerThread handlerThread2 = new HandlerThread("libpag_VideoSurface");
            handlerThread = handlerThread2;
            handlerThread2.start();
        }
    }

    private boolean attachToGLContext(int i11) {
        try {
            this.surfaceTexture.attachToGLContext(i11);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private Surface getOutputSurface() {
        return this.outputSurface;
    }

    private void onRelease() {
        if (this.released) {
            return;
        }
        this.released = true;
        synchronized (handlerLock) {
            int i11 = HandlerThreadCount - 1;
            HandlerThreadCount = i11;
            if (i11 == 0) {
                handlerThread.quit();
                handlerThread = null;
            }
        }
        Surface surface = this.outputSurface;
        if (surface != null) {
            surface.release();
            this.outputSurface = null;
        }
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.surfaceTexture = null;
        }
    }

    private void reflectLooper() {
        Class<?> cls;
        Class<?>[] declaredClasses = SurfaceTexture.class.getDeclaredClasses();
        int length = declaredClasses.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                cls = null;
                break;
            }
            cls = declaredClasses[i11];
            if (cls.getName().toLowerCase().contains("handler")) {
                break;
            } else {
                i11++;
            }
        }
        if (cls == null) {
            return;
        }
        try {
            Object objNewInstance = cls.getConstructor(SurfaceTexture.class, Looper.class).newInstance(this.surfaceTexture, handlerThread.getLooper());
            Field declaredField = this.surfaceTexture.getClass().getDeclaredField("mEventHandler");
            declaredField.setAccessible(true);
            declaredField.set(this.surfaceTexture, objNewInstance);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private boolean updateTexImage() {
        synchronized (this.frameSyncObject) {
            int i11 = 10;
            while (!this.frameAvailable && i11 > 0) {
                i11--;
                try {
                    this.frameSyncObject.wait(50L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
            this.frameAvailable = false;
            if (i11 == 0) {
                return false;
            }
            try {
                this.surfaceTexture.updateTexImage();
                return true;
            } catch (Exception e12) {
                e12.printStackTrace();
                return false;
            }
        }
    }

    private int videoHeight() {
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        float fAbs = Math.abs(fArr[5]);
        return fAbs > 0.0f ? Math.round(this.height / (fAbs + ((fArr[13] - fAbs) * 2.0f))) : this.height;
    }

    private int videoWidth() {
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        float fAbs = Math.abs(fArr[0]);
        return fAbs > 0.0f ? Math.round(this.width / (fAbs + (fArr[12] * 2.0f))) : this.width;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.frameSyncObject) {
            if (this.frameAvailable) {
                new RuntimeException("frameAvailable already set, frame could be dropped").printStackTrace();
            } else {
                this.frameAvailable = true;
                this.frameSyncObject.notifyAll();
            }
        }
    }
}
