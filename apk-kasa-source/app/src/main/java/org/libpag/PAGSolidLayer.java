package org.libpag;

import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGSolidLayer extends PAGLayer {
    static {
        a.d("libpag");
        nativeInit();
    }

    public PAGSolidLayer(long j11) {
        super(j11);
    }

    private static native void nativeInit();

    public native void setSolidColor(int i11);

    public native int solidColor();
}
