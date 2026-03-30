package com.tplink.libtpmediakitutility;

/* JADX INFO: loaded from: classes6.dex */
public class GenKey {
    static {
        System.loadLibrary("tpgenkey");
    }

    public static String a() {
        return generateDefaultPsw();
    }

    public static String b() {
        return generateDefaultUsername();
    }

    private static native String generateDefaultPsw();

    private static native String generateDefaultUsername();
}
