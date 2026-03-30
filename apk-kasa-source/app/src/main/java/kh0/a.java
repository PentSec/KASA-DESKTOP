package kh0;

import hj0.d;
import java.math.BigInteger;
import java.util.Hashtable;
import ji0.j;
import ji0.k;
import ji0.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static k f80830a = new C0580a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Hashtable f80831b = new Hashtable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Hashtable f80832c = new Hashtable();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Hashtable f80833d = new Hashtable();

    /* JADX INFO: renamed from: kh0.a$a, reason: collision with other inner class name */
    static class C0580a extends k {
        C0580a() {
        }

        @Override // ji0.k
        protected j a() {
            BigInteger bigIntegerE = a.e("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03");
            BigInteger bigIntegerE2 = a.e("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00");
            BigInteger bigIntegerE3 = a.e("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F");
            BigInteger bigIntegerE4 = a.e("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1");
            BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
            d dVarC = a.c(new d.f(bigIntegerE, bigIntegerE2, bigIntegerE3, bigIntegerE4, bigIntegerValueOf));
            return new j(dVarC, new l(dVarC, org.bouncycastle.util.encoders.d.a("04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB")), bigIntegerE4, bigIntegerValueOf, (byte[]) null);
        }
    }

    static {
        d("FRP256v1", b.f80834a, f80830a);
    }

    static void d(String str, m mVar, k kVar) {
        f80831b.put(i.f(str), mVar);
        f80833d.put(mVar, str);
        f80832c.put(mVar, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BigInteger e(String str) {
        return new BigInteger(1, org.bouncycastle.util.encoders.d.a(str));
    }

    public static j f(String str) {
        m mVarI = i(str);
        if (mVarI == null) {
            return null;
        }
        return g(mVarI);
    }

    public static j g(m mVar) {
        k kVar = (k) f80832c.get(mVar);
        if (kVar == null) {
            return null;
        }
        return kVar.b();
    }

    public static String h(m mVar) {
        return (String) f80833d.get(mVar);
    }

    public static m i(String str) {
        return (m) f80831b.get(i.f(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d c(d dVar) {
        return dVar;
    }
}
