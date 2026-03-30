package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f9168a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f9169b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f9170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteBuffer f9171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f9172e;

    /* JADX INFO: compiled from: Internal.java */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface b<T extends a> {
    }

    static {
        byte[] bArr = new byte[0];
        f9170c = bArr;
        f9171d = ByteBuffer.wrap(bArr);
        f9172e = k.j(bArr);
    }

    static <T> T a(T t11) {
        t11.getClass();
        return t11;
    }

    static <T> T b(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    public static <T extends f0> T c(Class<T> cls) {
        try {
            java.lang.reflect.Method method = cls.getMethod("getDefaultInstance", new Class[0]);
            return (T) method.invoke(method, new Object[0]);
        } catch (Exception e11) {
            throw new RuntimeException("Failed to get default instance for " + cls, e11);
        }
    }

    public static int d(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    public static int e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    static int f(byte[] bArr, int i11, int i12) {
        int iK = k(i12, bArr, i11, i12);
        if (iK == 0) {
            return 1;
        }
        return iK;
    }

    public static int g(a aVar) {
        return aVar.getNumber();
    }

    public static int h(List<? extends a> list) {
        Iterator<? extends a> it = list.iterator();
        int iG = 1;
        while (it.hasNext()) {
            iG = (iG * 31) + g(it.next());
        }
        return iG;
    }

    public static int i(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    public static boolean j(byte[] bArr) {
        return Utf8.q(bArr);
    }

    static int k(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    public static String l(byte[] bArr) {
        return new String(bArr, f9168a);
    }
}
