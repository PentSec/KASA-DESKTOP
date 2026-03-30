package org.bouncycastle.pqc.crypto.xmss;

import androidx.databinding.library.baseAdapters.BR;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, b> f85365c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85367b;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67, 10), new b(16777217, "XMSS_SHA2-256_W16_H10"));
        map.put(a("SHA-256", 32, 16, 67, 16), new b(33554434, "XMSS_SHA2-256_W16_H16"));
        map.put(a("SHA-256", 32, 16, 67, 20), new b(50331651, "XMSS_SHA2-256_W16_H20"));
        map.put(a("SHA-512", 64, 16, BR.macAddress, 10), new b(67108868, "XMSS_SHA2-512_W16_H10"));
        map.put(a("SHA-512", 64, 16, BR.macAddress, 16), new b(83886085, "XMSS_SHA2-512_W16_H16"));
        map.put(a("SHA-512", 64, 16, BR.macAddress, 20), new b(100663302, "XMSS_SHA2-512_W16_H20"));
        map.put(a("SHAKE128", 32, 16, 67, 10), new b(117440519, "XMSS_SHAKE128_W16_H10"));
        map.put(a("SHAKE128", 32, 16, 67, 16), new b(134217736, "XMSS_SHAKE128_W16_H16"));
        map.put(a("SHAKE128", 32, 16, 67, 20), new b(150994953, "XMSS_SHAKE128_W16_H20"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 10), new b(167772170, "XMSS_SHAKE256_W16_H10"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 16), new b(184549387, "XMSS_SHAKE256_W16_H16"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 20), new b(201326604, "XMSS_SHAKE256_W16_H20"));
        f85365c = Collections.unmodifiableMap(map);
    }

    private b(int i11, String str) {
        this.f85366a = i11;
        this.f85367b = str;
    }

    private static String a(String str, int i11, int i12, int i13, int i14) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i11 + "-" + i12 + "-" + i13 + "-" + i14;
    }

    public static b b(String str, int i11, int i12, int i13, int i14) {
        if (str != null) {
            return f85365c.get(a(str, i11, i12, i13, i14));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public String toString() {
        return this.f85367b;
    }
}
