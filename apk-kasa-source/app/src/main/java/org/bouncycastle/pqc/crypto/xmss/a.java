package org.bouncycastle.pqc.crypto.xmss;

import androidx.databinding.library.baseAdapters.BR;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, a> f85362c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85364b;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67, 20, 2), new a(16777217, "XMSSMT_SHA2-256_W16_H20_D2"));
        map.put(a("SHA-256", 32, 16, 67, 20, 4), new a(16777217, "XMSSMT_SHA2-256_W16_H20_D4"));
        map.put(a("SHA-256", 32, 16, 67, 40, 2), new a(16777217, "XMSSMT_SHA2-256_W16_H40_D2"));
        map.put(a("SHA-256", 32, 16, 67, 40, 2), new a(16777217, "XMSSMT_SHA2-256_W16_H40_D4"));
        map.put(a("SHA-256", 32, 16, 67, 40, 4), new a(16777217, "XMSSMT_SHA2-256_W16_H40_D8"));
        map.put(a("SHA-256", 32, 16, 67, 60, 8), new a(16777217, "XMSSMT_SHA2-256_W16_H60_D3"));
        map.put(a("SHA-256", 32, 16, 67, 60, 6), new a(16777217, "XMSSMT_SHA2-256_W16_H60_D6"));
        map.put(a("SHA-256", 32, 16, 67, 60, 12), new a(16777217, "XMSSMT_SHA2-256_W16_H60_D12"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 20, 2), new a(16777217, "XMSSMT_SHA2-512_W16_H20_D2"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 20, 4), new a(16777217, "XMSSMT_SHA2-512_W16_H20_D4"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 40, 2), new a(16777217, "XMSSMT_SHA2-512_W16_H40_D2"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 40, 4), new a(16777217, "XMSSMT_SHA2-512_W16_H40_D4"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 40, 8), new a(16777217, "XMSSMT_SHA2-512_W16_H40_D8"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 60, 3), new a(16777217, "XMSSMT_SHA2-512_W16_H60_D3"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 60, 6), new a(16777217, "XMSSMT_SHA2-512_W16_H60_D6"));
        map.put(a("SHA2-512", 64, 16, BR.macAddress, 60, 12), new a(16777217, "XMSSMT_SHA2-512_W16_H60_D12"));
        map.put(a("SHAKE128", 32, 16, 67, 20, 2), new a(16777217, "XMSSMT_SHAKE128_W16_H20_D2"));
        map.put(a("SHAKE128", 32, 16, 67, 20, 4), new a(16777217, "XMSSMT_SHAKE128_W16_H20_D4"));
        map.put(a("SHAKE128", 32, 16, 67, 40, 2), new a(16777217, "XMSSMT_SHAKE128_W16_H40_D2"));
        map.put(a("SHAKE128", 32, 16, 67, 40, 4), new a(16777217, "XMSSMT_SHAKE128_W16_H40_D4"));
        map.put(a("SHAKE128", 32, 16, 67, 40, 8), new a(16777217, "XMSSMT_SHAKE128_W16_H40_D8"));
        map.put(a("SHAKE128", 32, 16, 67, 60, 3), new a(16777217, "XMSSMT_SHAKE128_W16_H60_D3"));
        map.put(a("SHAKE128", 32, 16, 67, 60, 6), new a(16777217, "XMSSMT_SHAKE128_W16_H60_D6"));
        map.put(a("SHAKE128", 32, 16, 67, 60, 12), new a(16777217, "XMSSMT_SHAKE128_W16_H60_D12"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 20, 2), new a(16777217, "XMSSMT_SHAKE256_W16_H20_D2"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 20, 4), new a(16777217, "XMSSMT_SHAKE256_W16_H20_D4"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 40, 2), new a(16777217, "XMSSMT_SHAKE256_W16_H40_D2"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 40, 4), new a(16777217, "XMSSMT_SHAKE256_W16_H40_D4"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 40, 8), new a(16777217, "XMSSMT_SHAKE256_W16_H40_D8"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 60, 3), new a(16777217, "XMSSMT_SHAKE256_W16_H60_D3"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 60, 6), new a(16777217, "XMSSMT_SHAKE256_W16_H60_D6"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress, 60, 12), new a(16777217, "XMSSMT_SHAKE256_W16_H60_D12"));
        f85362c = Collections.unmodifiableMap(map);
    }

    private a(int i11, String str) {
        this.f85363a = i11;
        this.f85364b = str;
    }

    private static String a(String str, int i11, int i12, int i13, int i14, int i15) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i11 + "-" + i12 + "-" + i13 + "-" + i14 + "-" + i15;
    }

    public static a b(String str, int i11, int i12, int i13, int i14, int i15) {
        if (str != null) {
            return f85362c.get(a(str, i11, i12, i13, i14, i15));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public String toString() {
        return this.f85364b;
    }
}
