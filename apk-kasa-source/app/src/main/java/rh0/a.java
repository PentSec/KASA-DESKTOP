package rh0;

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
    static k f88281a = new C0711a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static k f88282b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Hashtable f88283c = new Hashtable();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Hashtable f88284d = new Hashtable();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Hashtable f88285e = new Hashtable();

    /* JADX INFO: renamed from: rh0.a$a, reason: collision with other inner class name */
    static class C0711a extends k {
        C0711a() {
        }

        @Override // ji0.k
        protected j a() {
            BigInteger bigIntegerE = a.e("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF");
            BigInteger bigIntegerE2 = a.e("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC");
            BigInteger bigIntegerE3 = a.e("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93");
            BigInteger bigIntegerE4 = a.e("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123");
            BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
            d dVarC = a.c(new d.f(bigIntegerE, bigIntegerE2, bigIntegerE3, bigIntegerE4, bigIntegerValueOf));
            return new j(dVarC, new l(dVarC, org.bouncycastle.util.encoders.d.a("0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0")), bigIntegerE4, bigIntegerValueOf, (byte[]) null);
        }
    }

    static class b extends k {
        b() {
        }

        @Override // ji0.k
        protected j a() {
            BigInteger bigIntegerE = a.e("BDB6F4FE3E8B1D9E0DA8C0D46F4C318CEFE4AFE3B6B8551F");
            BigInteger bigIntegerE2 = a.e("BB8E5E8FBC115E139FE6A814FE48AAA6F0ADA1AA5DF91985");
            BigInteger bigIntegerE3 = a.e("1854BEBDC31B21B7AEFC80AB0ECD10D5B1B3308E6DBF11C1");
            BigInteger bigIntegerE4 = a.e("BDB6F4FE3E8B1D9E0DA8C0D40FC962195DFAE76F56564677");
            BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
            d dVarC = a.c(new d.f(bigIntegerE, bigIntegerE2, bigIntegerE3, bigIntegerE4, bigIntegerValueOf));
            return new j(dVarC, new l(dVarC, org.bouncycastle.util.encoders.d.a("044AD5F7048DE709AD51236DE65E4D4B482C836DC6E410664002BB3A02D4AAADACAE24817A4CA3A1B014B5270432DB27D2")), bigIntegerE4, bigIntegerValueOf, (byte[]) null);
        }
    }

    static {
        d("wapip192v1", rh0.b.J, f88282b);
        d("sm2p256v1", rh0.b.F, f88281a);
    }

    static void d(String str, m mVar, k kVar) {
        f88283c.put(i.f(str), mVar);
        f88285e.put(mVar, str);
        f88284d.put(mVar, kVar);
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
        k kVar = (k) f88284d.get(mVar);
        if (kVar == null) {
            return null;
        }
        return kVar.b();
    }

    public static String h(m mVar) {
        return (String) f88285e.get(mVar);
    }

    public static m i(String str) {
        return (m) f88283c.get(i.f(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d c(d dVar) {
        return dVar;
    }
}
