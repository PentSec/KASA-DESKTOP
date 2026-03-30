package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes8.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Integer f85181a = org.bouncycastle.util.d.b(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Integer f85182b = org.bouncycastle.util.d.b(23);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Integer f85183c = org.bouncycastle.util.d.b(15);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Integer f85184d = org.bouncycastle.util.d.b(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Integer f85185e = org.bouncycastle.util.d.b(21);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f85186f = org.bouncycastle.util.d.b(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer f85187g = org.bouncycastle.util.d.b(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Integer f85188h = org.bouncycastle.util.d.b(4);

    public static void a(Hashtable hashtable) {
        hashtable.put(f85182b, c());
    }

    public static byte[] b() {
        return i1.f85145a;
    }

    public static byte[] c() {
        return b();
    }

    public static Hashtable d(Hashtable hashtable) {
        return hashtable == null ? new Hashtable() : hashtable;
    }

    public static short e(Hashtable hashtable) throws IOException {
        byte[] bArrB = i1.B(hashtable, f85184d);
        if (bArrB == null) {
            return (short) -1;
        }
        return l(bArrB);
    }

    public static boolean f(Hashtable hashtable) throws IOException {
        byte[] bArrB = i1.B(hashtable, f85181a);
        if (bArrB == null) {
            return false;
        }
        return j(bArrB);
    }

    public static boolean g(Hashtable hashtable) throws IOException {
        byte[] bArrB = i1.B(hashtable, f85182b);
        if (bArrB == null) {
            return false;
        }
        return k(bArrB);
    }

    public static boolean h(Hashtable hashtable) throws IOException {
        byte[] bArrB = i1.B(hashtable, f85188h);
        if (bArrB == null) {
            return false;
        }
        return m(bArrB);
    }

    private static boolean i(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new IllegalArgumentException("'extensionData' cannot be null");
        }
        if (bArr.length == 0) {
            return true;
        }
        throw new TlsFatalAlert((short) 47);
    }

    public static boolean j(byte[] bArr) throws IOException {
        return i(bArr);
    }

    public static boolean k(byte[] bArr) throws IOException {
        return i(bArr);
    }

    public static short l(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new IllegalArgumentException("'extensionData' cannot be null");
        }
        if (bArr.length == 1) {
            return i1.i0(bArr, 0);
        }
        throw new TlsFatalAlert((short) 50);
    }

    public static boolean m(byte[] bArr) throws IOException {
        return i(bArr);
    }
}
