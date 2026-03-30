package org.libpag;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGImage {
    long nativeContext;

    static {
        a.d("libpag");
        nativeInit();
    }

    PAGImage(long j11) {
        this.nativeContext = j11;
    }

    public static PAGImage FromAssets(AssetManager assetManager, String str) {
        long jLoadFromAssets = LoadFromAssets(assetManager, str);
        if (jLoadFromAssets == 0) {
            return null;
        }
        return new PAGImage(jLoadFromAssets);
    }

    public static PAGImage FromBitmap(Bitmap bitmap) {
        long jLoadFromBitmap = LoadFromBitmap(bitmap);
        if (jLoadFromBitmap == 0) {
            return null;
        }
        return new PAGImage(jLoadFromBitmap);
    }

    public static PAGImage FromBytes(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        long jLoadFromBytes = LoadFromBytes(bArr, bArr.length);
        if (jLoadFromBytes == 0) {
            return null;
        }
        return new PAGImage(jLoadFromBytes);
    }

    public static PAGImage FromPath(String str) {
        long jLoadFromPath = LoadFromPath(str);
        if (jLoadFromPath == 0) {
            return null;
        }
        return new PAGImage(jLoadFromPath);
    }

    public static PAGImage FromTexture(int i11, int i12, int i13, int i14) {
        return FromTexture(i11, i12, i13, i14, false);
    }

    private static native long LoadFromAssets(AssetManager assetManager, String str);

    private static native long LoadFromBitmap(Bitmap bitmap);

    private static native long LoadFromBytes(byte[] bArr, int i11);

    private static native long LoadFromPath(String str);

    private static native long LoadFromTexture(int i11, int i12, int i13, int i14, boolean z11);

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f11, float f12, float f13, float f14, float f15, float f16);

    protected void finalize() {
        nativeFinalize();
    }

    public native int height();

    public Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public void setMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setScaleMode(int i11);

    public native int width();

    public static PAGImage FromTexture(int i11, int i12, int i13, int i14, boolean z11) {
        long jLoadFromTexture = LoadFromTexture(i11, i12, i13, i14, z11);
        if (jLoadFromTexture == 0) {
            return null;
        }
        return new PAGImage(jLoadFromTexture);
    }
}
