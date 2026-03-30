package org.libpag;

import java.nio.ByteBuffer;
import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGComposition extends PAGLayer {
    static {
        a.d("libpag");
        nativeInit();
    }

    public PAGComposition(long j11) {
        super(j11);
    }

    public static native PAGComposition Make(int i11, int i12);

    private static native void nativeInit();

    public native void addLayer(PAGLayer pAGLayer);

    public native void addLayerAt(PAGLayer pAGLayer, int i11);

    public native ByteBuffer audioBytes();

    public native PAGMarker[] audioMarkers();

    public native long audioStartTime();

    public native boolean contains(PAGLayer pAGLayer);

    public native PAGLayer getLayerAt(int i11);

    public native int getLayerIndex(PAGLayer pAGLayer);

    public native PAGLayer[] getLayersByName(String str);

    public native PAGLayer[] getLayersUnderPoint(float f11, float f12);

    public native int height();

    public native int numChildren();

    @Deprecated
    public int numLayers() {
        return numChildren();
    }

    public native void removeAllLayers();

    public native PAGLayer removeLayer(PAGLayer pAGLayer);

    public native PAGLayer removeLayerAt(int i11);

    public native void setContentSize(int i11, int i12);

    public native void setLayerIndex(PAGLayer pAGLayer, int i11);

    public native void swapLayer(PAGLayer pAGLayer, PAGLayer pAGLayer2);

    public native void swapLayerAt(int i11, int i12);

    public native int width();
}
