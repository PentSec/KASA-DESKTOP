package dj0;

import ai0.g;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.m;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<m, String> f74775a;

    static {
        HashMap map = new HashMap();
        f74775a = map;
        map.put(g.f555m0, "MD2");
        f74775a.put(g.f559n0, "MD4");
        f74775a.put(g.f562o0, "MD5");
        f74775a.put(zh0.b.f93870i, "SHA-1");
        f74775a.put(wh0.b.f92133f, "SHA-224");
        f74775a.put(wh0.b.f92127c, "SHA-256");
        f74775a.put(wh0.b.f92129d, "SHA-384");
        f74775a.put(wh0.b.f92131e, "SHA-512");
        f74775a.put(di0.b.f74749c, "RIPEMD-128");
        f74775a.put(di0.b.f74748b, "RIPEMD-160");
        f74775a.put(di0.b.f74750d, "RIPEMD-128");
        f74775a.put(th0.a.f90126d, "RIPEMD-128");
        f74775a.put(th0.a.f90125c, "RIPEMD-160");
        f74775a.put(ph0.a.f86550b, "GOST3411");
        f74775a.put(sh0.a.f88977g, "Tiger");
        f74775a.put(th0.a.f90127e, "Whirlpool");
        f74775a.put(wh0.b.f92139i, "SHA3-224");
        f74775a.put(wh0.b.f92141j, "SHA3-256");
        f74775a.put(wh0.b.f92142k, "SHA3-384");
        f74775a.put(wh0.b.f92143l, "SHA3-512");
        f74775a.put(rh0.b.f88289b0, "SM3");
    }

    public static String a(m mVar) {
        String str = f74775a.get(mVar);
        return str != null ? str : mVar.r();
    }
}
