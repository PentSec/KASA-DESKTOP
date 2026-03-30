package org.libpag;

import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGTextLayer extends PAGLayer {
    static {
        a.d("libpag");
        nativeInit();
    }

    public PAGTextLayer(long j11) {
        super(j11);
    }

    private static native void nativeInit();

    private native void setFont(String str, String str2);

    public native int fillColor();

    public native PAGFont font();

    public native float fontSize();

    public native void setFillColor(int i11);

    public void setFont(PAGFont pAGFont) {
        setFont(pAGFont.fontFamily, pAGFont.fontStyle);
    }

    public native void setFontSize(float f11);

    public native void setStrokeColor(int i11);

    public native void setText(String str);

    public native int strokeColor();

    public native String text();
}
