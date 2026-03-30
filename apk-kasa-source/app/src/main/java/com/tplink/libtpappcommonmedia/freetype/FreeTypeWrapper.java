package com.tplink.libtpappcommonmedia.freetype;

/* JADX INFO: loaded from: classes6.dex */
public class FreeTypeWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f68051a = constructNative();

    static {
        System.loadLibrary("freetype-lib");
    }

    private native long constructNative();

    private native void finalizeNative(long pointer);

    private native boolean initNative(String ttfPath, long pointer);

    private native GlyphBaseBean loadCharacterNative(char character, long pointer);

    private native void releaseNative(long pointer);

    private native void setPixelSizeNative(int pixels, long pointer);

    public boolean a(String ttfPath) {
        return initNative(ttfPath, this.f68051a);
    }

    public GlyphBaseBean b(char character) {
        return loadCharacterNative(character, this.f68051a);
    }

    public void c() {
        releaseNative(this.f68051a);
    }

    public void d(int pixels) {
        setPixelSizeNative(pixels, this.f68051a);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        finalizeNative(this.f68051a);
    }
}
