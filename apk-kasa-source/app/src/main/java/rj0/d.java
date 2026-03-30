package rj0;

import ai0.g;
import ai0.k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f88365a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Set f88366b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f88367c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Set f88368d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Map f88369e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m f88370f = g.f543j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final m f88371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final m f88372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final m f88373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final m f88374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final m f88375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final m f88376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final m f88377m;

    static {
        m mVar = p.J3;
        f88371g = mVar;
        m mVar2 = p.T2;
        f88372h = mVar2;
        m mVar3 = g.F;
        f88373i = mVar3;
        f88374j = ph0.a.f86560l;
        f88375k = ph0.a.f86561m;
        f88376l = bi0.a.f1294g;
        f88377m = bi0.a.f1295h;
        Map map = f88365a;
        m mVar4 = g.f550l;
        map.put("MD2WITHRSAENCRYPTION", mVar4);
        f88365a.put("MD2WITHRSA", mVar4);
        Map map2 = f88365a;
        m mVar5 = g.f558n;
        map2.put("MD5WITHRSAENCRYPTION", mVar5);
        f88365a.put("MD5WITHRSA", mVar5);
        Map map3 = f88365a;
        m mVar6 = g.f574t;
        map3.put("SHA1WITHRSAENCRYPTION", mVar6);
        f88365a.put("SHA1WITHRSA", mVar6);
        Map map4 = f88365a;
        m mVar7 = g.N;
        map4.put("SHA224WITHRSAENCRYPTION", mVar7);
        f88365a.put("SHA224WITHRSA", mVar7);
        Map map5 = f88365a;
        m mVar8 = g.G;
        map5.put("SHA256WITHRSAENCRYPTION", mVar8);
        f88365a.put("SHA256WITHRSA", mVar8);
        Map map6 = f88365a;
        m mVar9 = g.J;
        map6.put("SHA384WITHRSAENCRYPTION", mVar9);
        f88365a.put("SHA384WITHRSA", mVar9);
        Map map7 = f88365a;
        m mVar10 = g.K;
        map7.put("SHA512WITHRSAENCRYPTION", mVar10);
        f88365a.put("SHA512WITHRSA", mVar10);
        f88365a.put("SHA1WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA224WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA256WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA384WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA512WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA3-224WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA3-256WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA3-384WITHRSAANDMGF1", mVar3);
        f88365a.put("SHA3-512WITHRSAANDMGF1", mVar3);
        Map map8 = f88365a;
        m mVar11 = di0.b.f74752f;
        map8.put("RIPEMD160WITHRSAENCRYPTION", mVar11);
        f88365a.put("RIPEMD160WITHRSA", mVar11);
        Map map9 = f88365a;
        m mVar12 = di0.b.f74753g;
        map9.put("RIPEMD128WITHRSAENCRYPTION", mVar12);
        f88365a.put("RIPEMD128WITHRSA", mVar12);
        Map map10 = f88365a;
        m mVar13 = di0.b.f74754h;
        map10.put("RIPEMD256WITHRSAENCRYPTION", mVar13);
        f88365a.put("RIPEMD256WITHRSA", mVar13);
        f88365a.put("SHA1WITHDSA", mVar);
        f88365a.put("DSAWITHSHA1", mVar);
        Map map11 = f88365a;
        m mVar14 = wh0.b.T;
        map11.put("SHA224WITHDSA", mVar14);
        Map map12 = f88365a;
        m mVar15 = wh0.b.U;
        map12.put("SHA256WITHDSA", mVar15);
        Map map13 = f88365a;
        m mVar16 = wh0.b.V;
        map13.put("SHA384WITHDSA", mVar16);
        Map map14 = f88365a;
        m mVar17 = wh0.b.W;
        map14.put("SHA512WITHDSA", mVar17);
        Map map15 = f88365a;
        m mVar18 = wh0.b.X;
        map15.put("SHA3-224WITHDSA", mVar18);
        Map map16 = f88365a;
        m mVar19 = wh0.b.Y;
        map16.put("SHA3-256WITHDSA", mVar19);
        Map map17 = f88365a;
        m mVar20 = wh0.b.Z;
        map17.put("SHA3-384WITHDSA", mVar20);
        Map map18 = f88365a;
        m mVar21 = wh0.b.f92124a0;
        map18.put("SHA3-512WITHDSA", mVar21);
        Map map19 = f88365a;
        m mVar22 = wh0.b.f92126b0;
        map19.put("SHA3-224WITHECDSA", mVar22);
        Map map20 = f88365a;
        m mVar23 = wh0.b.f92128c0;
        map20.put("SHA3-256WITHECDSA", mVar23);
        Map map21 = f88365a;
        m mVar24 = wh0.b.f92130d0;
        map21.put("SHA3-384WITHECDSA", mVar24);
        Map map22 = f88365a;
        m mVar25 = wh0.b.f92132e0;
        map22.put("SHA3-512WITHECDSA", mVar25);
        Map map23 = f88365a;
        m mVar26 = wh0.b.f92134f0;
        map23.put("SHA3-224WITHRSA", mVar26);
        Map map24 = f88365a;
        m mVar27 = wh0.b.f92136g0;
        map24.put("SHA3-256WITHRSA", mVar27);
        Map map25 = f88365a;
        m mVar28 = wh0.b.f92138h0;
        map25.put("SHA3-384WITHRSA", mVar28);
        Map map26 = f88365a;
        m mVar29 = wh0.b.f92140i0;
        map26.put("SHA3-512WITHRSA", mVar29);
        f88365a.put("SHA3-224WITHRSAENCRYPTION", mVar26);
        f88365a.put("SHA3-256WITHRSAENCRYPTION", mVar27);
        f88365a.put("SHA3-384WITHRSAENCRYPTION", mVar28);
        f88365a.put("SHA3-512WITHRSAENCRYPTION", mVar29);
        f88365a.put("SHA1WITHECDSA", mVar2);
        f88365a.put("ECDSAWITHSHA1", mVar2);
        Map map27 = f88365a;
        m mVar30 = p.Y2;
        map27.put("SHA224WITHECDSA", mVar30);
        Map map28 = f88365a;
        m mVar31 = p.Z2;
        map28.put("SHA256WITHECDSA", mVar31);
        Map map29 = f88365a;
        m mVar32 = p.f80143a3;
        map29.put("SHA384WITHECDSA", mVar32);
        Map map30 = f88365a;
        m mVar33 = p.f80145b3;
        map30.put("SHA512WITHECDSA", mVar33);
        Map map31 = f88365a;
        m mVar34 = ph0.a.f86562n;
        map31.put("GOST3411WITHGOST3410", mVar34);
        f88365a.put("GOST3411WITHGOST3410-94", mVar34);
        Map map32 = f88365a;
        m mVar35 = ph0.a.f86563o;
        map32.put("GOST3411WITHECGOST3410", mVar35);
        f88365a.put("GOST3411WITHECGOST3410-2001", mVar35);
        f88365a.put("GOST3411WITHGOST3410-2001", mVar35);
        Map map33 = f88365a;
        m mVar36 = bi0.a.f1296i;
        map33.put("GOST3411WITHECGOST3410-2012-256", mVar36);
        Map map34 = f88365a;
        m mVar37 = bi0.a.f1297j;
        map34.put("GOST3411WITHECGOST3410-2012-512", mVar37);
        f88365a.put("GOST3411WITHGOST3410-2012-256", mVar36);
        f88365a.put("GOST3411WITHGOST3410-2012-512", mVar37);
        f88365a.put("GOST3411-2012-256WITHECGOST3410-2012-256", mVar36);
        f88365a.put("GOST3411-2012-512WITHECGOST3410-2012-512", mVar37);
        f88365a.put("GOST3411-2012-256WITHGOST3410-2012-256", mVar36);
        f88365a.put("GOST3411-2012-512WITHGOST3410-2012-512", mVar37);
        f88365a.put("SHA1WITHPLAIN-ECDSA", mh0.a.f82892d);
        f88365a.put("SHA224WITHPLAIN-ECDSA", mh0.a.f82893e);
        f88365a.put("SHA256WITHPLAIN-ECDSA", mh0.a.f82894f);
        f88365a.put("SHA384WITHPLAIN-ECDSA", mh0.a.f82895g);
        f88365a.put("SHA512WITHPLAIN-ECDSA", mh0.a.f82896h);
        f88365a.put("RIPEMD160WITHPLAIN-ECDSA", mh0.a.f82897i);
        f88365a.put("SHA1WITHCVC-ECDSA", org.bouncycastle.asn1.eac.a.f84898s);
        f88365a.put("SHA224WITHCVC-ECDSA", org.bouncycastle.asn1.eac.a.f84899t);
        f88365a.put("SHA256WITHCVC-ECDSA", org.bouncycastle.asn1.eac.a.f84900u);
        f88365a.put("SHA384WITHCVC-ECDSA", org.bouncycastle.asn1.eac.a.f84901v);
        f88365a.put("SHA512WITHCVC-ECDSA", org.bouncycastle.asn1.eac.a.f84902w);
        Map map35 = f88365a;
        m mVar38 = lh0.a.f81905v;
        map35.put("SHA3-512WITHSPHINCS256", mVar38);
        Map map36 = f88365a;
        m mVar39 = lh0.a.f81904u;
        map36.put("SHA512WITHSPHINCS256", mVar39);
        Map map37 = f88365a;
        m mVar40 = qh0.a.f87161d;
        map37.put("ED25519", mVar40);
        Map map38 = f88365a;
        m mVar41 = qh0.a.f87162e;
        map38.put("ED448", mVar41);
        Map map39 = f88365a;
        m mVar42 = rh0.b.f88297f0;
        map39.put("SHA256WITHSM2", mVar42);
        Map map40 = f88365a;
        m mVar43 = rh0.b.f88293d0;
        map40.put("SM3WITHSM2", mVar43);
        Map map41 = f88365a;
        m mVar44 = lh0.a.f81907x;
        map41.put("SHA256WITHXMSS", mVar44);
        Map map42 = f88365a;
        m mVar45 = lh0.a.f81908y;
        map42.put("SHA512WITHXMSS", mVar45);
        Map map43 = f88365a;
        m mVar46 = lh0.a.f81909z;
        map43.put("SHAKE128WITHXMSS", mVar46);
        Map map44 = f88365a;
        m mVar47 = lh0.a.A;
        map44.put("SHAKE256WITHXMSS", mVar47);
        Map map45 = f88365a;
        m mVar48 = lh0.a.G;
        map45.put("SHA256WITHXMSSMT", mVar48);
        Map map46 = f88365a;
        m mVar49 = lh0.a.H;
        map46.put("SHA512WITHXMSSMT", mVar49);
        Map map47 = f88365a;
        m mVar50 = lh0.a.I;
        map47.put("SHAKE128WITHXMSSMT", mVar50);
        Map map48 = f88365a;
        m mVar51 = lh0.a.J;
        map48.put("SHAKE256WITHXMSSMT", mVar51);
        f88365a.put("SHA256WITHXMSS-SHA256", mVar44);
        f88365a.put("SHA512WITHXMSS-SHA512", mVar45);
        f88365a.put("SHAKE128WITHXMSS-SHAKE128", mVar46);
        f88365a.put("SHAKE256WITHXMSS-SHAKE256", mVar47);
        f88365a.put("SHA256WITHXMSSMT-SHA256", mVar48);
        f88365a.put("SHA512WITHXMSSMT-SHA512", mVar49);
        f88365a.put("SHAKE128WITHXMSSMT-SHAKE128", mVar50);
        f88365a.put("SHAKE256WITHXMSSMT-SHAKE256", mVar51);
        f88365a.put("LMS", g.id_alg_hss_lms_hashsig);
        f88365a.put("XMSS", IsaraObjectIdentifiers.id_alg_xmss);
        Map map49 = f88365a;
        m mVar52 = lh0.a.B;
        map49.put("XMSS-SHA256", mVar52);
        Map map50 = f88365a;
        m mVar53 = lh0.a.C;
        map50.put("XMSS-SHA512", mVar53);
        Map map51 = f88365a;
        m mVar54 = lh0.a.D;
        map51.put("XMSS-SHAKE128", mVar54);
        Map map52 = f88365a;
        m mVar55 = lh0.a.E;
        map52.put("XMSS-SHAKE256", mVar55);
        f88365a.put("XMSSMT", IsaraObjectIdentifiers.id_alg_xmssmt);
        Map map53 = f88365a;
        m mVar56 = lh0.a.K;
        map53.put("XMSSMT-SHA256", mVar56);
        Map map54 = f88365a;
        m mVar57 = lh0.a.L;
        map54.put("XMSSMT-SHA512", mVar57);
        Map map55 = f88365a;
        m mVar58 = lh0.a.M;
        map55.put("XMSSMT-SHAKE128", mVar58);
        Map map56 = f88365a;
        m mVar59 = lh0.a.N;
        map56.put("XMSSMT-SHAKE256", mVar59);
        Map map57 = f88365a;
        m mVar60 = lh0.a.f81881a0;
        map57.put("QTESLA-P-I", mVar60);
        Map map58 = f88365a;
        m mVar61 = lh0.a.f81883b0;
        map58.put("QTESLA-P-III", mVar61);
        f88366b.add(mVar2);
        f88366b.add(mVar30);
        f88366b.add(mVar31);
        f88366b.add(mVar32);
        f88366b.add(mVar33);
        f88366b.add(mVar);
        f88366b.add(zh0.b.f93871j);
        f88366b.add(mVar14);
        f88366b.add(mVar15);
        f88366b.add(mVar16);
        f88366b.add(mVar17);
        f88366b.add(mVar18);
        f88366b.add(mVar19);
        f88366b.add(mVar20);
        f88366b.add(mVar21);
        f88366b.add(mVar22);
        f88366b.add(mVar23);
        f88366b.add(mVar24);
        f88366b.add(mVar25);
        f88366b.add(mVar34);
        f88366b.add(mVar35);
        f88366b.add(mVar36);
        f88366b.add(mVar37);
        f88366b.add(mVar39);
        f88366b.add(mVar38);
        f88366b.add(mVar44);
        f88366b.add(mVar45);
        f88366b.add(mVar46);
        f88366b.add(mVar47);
        f88366b.add(mVar48);
        f88366b.add(mVar49);
        f88366b.add(mVar50);
        f88366b.add(mVar51);
        f88366b.add(mVar52);
        f88366b.add(mVar53);
        f88366b.add(mVar54);
        f88366b.add(mVar55);
        f88366b.add(mVar56);
        f88366b.add(mVar57);
        f88366b.add(mVar58);
        f88366b.add(mVar59);
        f88366b.add(IsaraObjectIdentifiers.id_alg_xmss);
        f88366b.add(IsaraObjectIdentifiers.id_alg_xmssmt);
        f88366b.add(mVar60);
        f88366b.add(mVar61);
        f88366b.add(mVar42);
        f88366b.add(mVar43);
        f88366b.add(mVar40);
        f88366b.add(mVar41);
        f88368d.add(mVar6);
        f88368d.add(mVar7);
        f88368d.add(mVar8);
        f88368d.add(mVar9);
        f88368d.add(mVar10);
        f88368d.add(mVar12);
        f88368d.add(mVar11);
        f88368d.add(mVar13);
        f88368d.add(mVar26);
        f88368d.add(mVar27);
        f88368d.add(mVar28);
        f88368d.add(mVar29);
        m mVar62 = zh0.b.f93870i;
        t0 t0Var = t0.f84956a;
        f88367c.put("SHA1WITHRSAANDMGF1", a(new ii0.a(mVar62, t0Var), 20));
        m mVar63 = wh0.b.f92133f;
        f88367c.put("SHA224WITHRSAANDMGF1", a(new ii0.a(mVar63, t0Var), 28));
        m mVar64 = wh0.b.f92127c;
        f88367c.put("SHA256WITHRSAANDMGF1", a(new ii0.a(mVar64, t0Var), 32));
        m mVar65 = wh0.b.f92129d;
        f88367c.put("SHA384WITHRSAANDMGF1", a(new ii0.a(mVar65, t0Var), 48));
        m mVar66 = wh0.b.f92131e;
        f88367c.put("SHA512WITHRSAANDMGF1", a(new ii0.a(mVar66, t0Var), 64));
        m mVar67 = wh0.b.f92139i;
        f88367c.put("SHA3-224WITHRSAANDMGF1", a(new ii0.a(mVar67, t0Var), 28));
        m mVar68 = wh0.b.f92141j;
        f88367c.put("SHA3-256WITHRSAANDMGF1", a(new ii0.a(mVar68, t0Var), 32));
        m mVar69 = wh0.b.f92142k;
        f88367c.put("SHA3-384WITHRSAANDMGF1", a(new ii0.a(mVar69, t0Var), 48));
        m mVar70 = wh0.b.f92143l;
        f88367c.put("SHA3-512WITHRSAANDMGF1", a(new ii0.a(mVar70, t0Var), 64));
        f88369e.put(mVar7, mVar63);
        f88369e.put(mVar8, mVar64);
        f88369e.put(mVar9, mVar65);
        f88369e.put(mVar10, mVar66);
        f88369e.put(mVar14, mVar63);
        f88369e.put(mVar15, mVar64);
        f88369e.put(mVar16, mVar65);
        f88369e.put(mVar17, mVar66);
        f88369e.put(mVar18, mVar67);
        f88369e.put(mVar19, mVar68);
        f88369e.put(mVar20, mVar69);
        f88369e.put(mVar21, mVar70);
        f88369e.put(mVar22, mVar67);
        f88369e.put(mVar23, mVar68);
        f88369e.put(mVar24, mVar69);
        f88369e.put(mVar25, mVar70);
        f88369e.put(mVar26, mVar67);
        f88369e.put(mVar27, mVar68);
        f88369e.put(mVar28, mVar69);
        f88369e.put(mVar29, mVar70);
        f88369e.put(mVar4, g.f555m0);
        f88369e.put(g.f554m, g.f559n0);
        f88369e.put(mVar5, g.f562o0);
        f88369e.put(mVar6, mVar62);
        f88369e.put(mVar12, di0.b.f74749c);
        f88369e.put(mVar11, di0.b.f74748b);
        f88369e.put(mVar13, di0.b.f74750d);
        Map map59 = f88369e;
        m mVar71 = ph0.a.f86550b;
        map59.put(mVar34, mVar71);
        f88369e.put(mVar35, mVar71);
        f88369e.put(mVar36, bi0.a.f1290c);
        f88369e.put(mVar37, bi0.a.f1291d);
        f88369e.put(mVar42, mVar64);
        f88369e.put(mVar43, rh0.b.f88289b0);
    }

    private static k a(ii0.a aVar, int i11) {
        return new k(aVar, new ii0.a(g.D, aVar), new j(i11), new j(1L));
    }

    private static ii0.a c(String str) {
        String strJ = i.j(str);
        m mVar = (m) f88365a.get(strJ);
        if (mVar != null) {
            return f88366b.contains(mVar) ? new ii0.a(mVar) : f88367c.containsKey(strJ) ? new ii0.a(mVar, (ASN1Encodable) f88367c.get(strJ)) : new ii0.a(mVar, t0.f84956a);
        }
        throw new IllegalArgumentException("Unknown signature type requested: " + strJ);
    }

    public ii0.a b(String str) {
        return c(str);
    }
}
