package org.libpag;

import android.content.res.AssetManager;
import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGFile extends PAGComposition {
    static {
        a.d("libpag");
        nativeInit();
    }

    private PAGFile(long j11) {
        super(j11);
    }

    public static PAGFile Load(String str) {
        return LoadFromPath(str);
    }

    private static native PAGFile LoadFromAssets(AssetManager assetManager, String str);

    private static native PAGFile LoadFromBytes(byte[] bArr, int i11);

    private static native PAGFile LoadFromPath(String str);

    public static native int MaxSupportedTagLevel();

    private static final native void nativeInit();

    public native PAGFile copyOriginal();

    public native PAGLayer[] getLayersByEditableIndex(int i11, int i12);

    public native PAGText getTextData(int i11);

    public native void nativeReplaceImage(int i11, long j11);

    public native int numImages();

    public native int numTexts();

    public native int numVideos();

    public native String path();

    public void replaceImage(int i11, PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImage(i11, 0L);
        } else {
            nativeReplaceImage(i11, pAGImage.nativeContext);
        }
    }

    public native void replaceText(int i11, PAGText pAGText);

    public native void setDuration(long j11);

    public native void setTimeStretchMode(int i11);

    public native int tagLevel();

    public native int timeStretchMode();

    public static PAGFile Load(byte[] bArr) {
        return LoadFromBytes(bArr, bArr.length);
    }

    public static PAGFile Load(AssetManager assetManager, String str) {
        return LoadFromAssets(assetManager, str);
    }
}
