package org.libpag;

import android.graphics.Matrix;
import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class PAGRenderer {
    private PAGSurface pagSurface = null;
    private PAGFile pagFile = null;
    private long nativeContext = 0;

    static {
        a.d("libpag");
        nativeInit();
    }

    @Deprecated
    public PAGRenderer() {
        nativeSetup();
    }

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeReplaceImage(int i11, long j11);

    private native void nativeSetFile(long j11);

    private native void nativeSetMatrix(float f11, float f12, float f13, float f14, float f15, float f16);

    private native void nativeSetSurface(long j11);

    private final native void nativeSetup();

    @Deprecated
    public native boolean cacheEnabled();

    @Deprecated
    public native float cacheScale();

    @Deprecated
    public native void draw();

    protected void finalize() {
        nativeFinalize();
    }

    @Deprecated
    public boolean flush() {
        return flush(false);
    }

    @Deprecated
    public native boolean flush(boolean z11);

    @Deprecated
    public PAGFile getFile() {
        return this.pagFile;
    }

    @Deprecated
    public native PAGLayer[] getLayersUnderPoint(float f11, float f12);

    @Deprecated
    public native double getProgress();

    @Deprecated
    public native PAGComposition getRootComposition();

    @Deprecated
    public PAGSurface getSurface() {
        return this.pagSurface;
    }

    @Deprecated
    public Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    @Deprecated
    public native float maxFrameRate();

    public void release() {
        nativeRelease();
    }

    @Deprecated
    public void replaceImage(int i11, PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImage(i11, 0L);
        } else {
            nativeReplaceImage(i11, pAGImage.nativeContext);
        }
    }

    @Deprecated
    public native void reset();

    @Deprecated
    public native int scaleMode();

    @Deprecated
    public native void setCacheEnabled(boolean z11);

    @Deprecated
    public native void setCacheScale(float f11);

    @Deprecated
    public void setFile(PAGFile pAGFile) {
        this.pagFile = pAGFile;
        if (pAGFile != null) {
            nativeSetFile(pAGFile.nativeContext);
        } else {
            nativeSetFile(0L);
        }
    }

    @Deprecated
    public void setMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    @Deprecated
    public native void setMaxFrameRate(float f11);

    @Deprecated
    public native void setProgress(double d11);

    @Deprecated
    public native void setScaleMode(int i11);

    @Deprecated
    public void setSurface(PAGSurface pAGSurface) {
        this.pagSurface = pAGSurface;
        if (pAGSurface == null) {
            nativeSetSurface(0L);
        } else {
            nativeSetSurface(pAGSurface.nativeSurface);
        }
    }

    @Deprecated
    public native void setTextData(int i11, PAGText pAGText);
}
