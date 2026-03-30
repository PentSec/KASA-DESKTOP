package io.netty.util.internal;

/* JADX INFO: loaded from: classes7.dex */
final class NativeLibraryUtil {
    private NativeLibraryUtil() {
    }

    public static void loadLibrary(String str, boolean z11) {
        if (z11) {
            System.load(str);
        } else {
            System.loadLibrary(str);
        }
    }
}
