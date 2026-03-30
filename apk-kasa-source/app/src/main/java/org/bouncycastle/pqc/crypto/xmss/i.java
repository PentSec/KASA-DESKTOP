package org.bouncycastle.pqc.crypto.xmss;

import androidx.databinding.library.baseAdapters.BR;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class i implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, i> f85392c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85394b;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67), new i(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a("SHA-512", 64, 16, BR.macAddress), new i(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a("SHAKE128", 32, 16, 67), new i(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a("SHAKE256", 64, 16, BR.macAddress), new i(67108868, "WOTSP_SHAKE256_W16"));
        f85392c = Collections.unmodifiableMap(map);
    }

    private i(int i11, String str) {
        this.f85393a = i11;
        this.f85394b = str;
    }

    private static String a(String str, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i11 + "-" + i12 + "-" + i13;
    }

    protected static i b(String str, int i11, int i12, int i13) {
        if (str != null) {
            return f85392c.get(a(str, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public String toString() {
        return this.f85394b;
    }
}
