package ck0;

import ai0.h;
import java.io.IOException;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.n;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.bouncycastle.pqc.crypto.xmss.o;
import org.bouncycastle.pqc.crypto.xmss.p;
import org.bouncycastle.pqc.crypto.xmss.t;
import org.bouncycastle.pqc.crypto.xmss.u;
import org.bouncycastle.pqc.crypto.xmss.w;
import org.bouncycastle.util.f;
import uj0.i;
import uj0.j;
import uj0.k;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i11 = 0; i11 != length; i11++) {
            sArr[i11] = f.k(bArr, i11 * 2);
        }
        return sArr;
    }

    public static vi0.b b(h hVar) throws IOException {
        m mVarG = hVar.i().g();
        if (mVarG.y(lh0.a.W)) {
            return new yj0.a(e.c(hVar.i()), n.n(hVar.l()).p());
        }
        if (mVarG.equals(lh0.a.f81902s)) {
            return new bk0.b(n.n(hVar.l()).p(), e.e(i.g(hVar.i().j())));
        }
        if (mVarG.equals(lh0.a.f81887d0)) {
            return new xj0.a(a(n.n(hVar.l()).p()));
        }
        if (mVarG.equals(lh0.a.f81906w)) {
            j jVarH = j.h(hVar.i().j());
            m mVarG2 = jVarH.i().g();
            uj0.n nVarH = uj0.n.h(hVar.l());
            try {
                u.b bVarN = new u.b(new t(jVarH.g(), e.a(mVarG2))).l(nVarH.getIndex()).p(nVarH.l()).o(nVarH.k()).m(nVarH.i()).n(nVarH.j());
                if (nVarH.g() != null) {
                    bVarN.k(((BDS) w.f(nVarH.g(), BDS.class)).withWOTSDigest(mVarG2));
                }
                return bVarN.j();
            } catch (ClassNotFoundException e11) {
                throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
            }
        }
        if (!mVarG.equals(uj0.e.F)) {
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        k kVarH = k.h(hVar.i().j());
        m mVarG3 = kVarH.j().g();
        try {
            uj0.n nVarH2 = uj0.n.h(hVar.l());
            p.b bVarN2 = new p.b(new o(kVarH.g(), kVarH.i(), e.a(mVarG3))).l(nVarH2.getIndex()).p(nVarH2.l()).o(nVarH2.k()).m(nVarH2.i()).n(nVarH2.j());
            if (nVarH2.g() != null) {
                bVarN2.k(((BDSStateMap) w.f(nVarH2.g(), BDSStateMap.class)).withWOTSDigest(mVarG3));
            }
            return bVarN2.j();
        } catch (ClassNotFoundException e12) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e12.getMessage());
        }
    }
}
