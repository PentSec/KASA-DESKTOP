package ck0;

import ai0.h;
import java.io.IOException;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.pqc.crypto.xmss.p;
import org.bouncycastle.pqc.crypto.xmss.u;
import org.bouncycastle.pqc.crypto.xmss.w;
import org.bouncycastle.util.f;
import uj0.i;
import uj0.j;
import uj0.k;
import uj0.l;
import uj0.n;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static h a(vi0.b bVar, s sVar) throws IOException {
        if (bVar instanceof yj0.a) {
            yj0.a aVar = (yj0.a) bVar;
            return new h(e.b(aVar.c()), new v0(aVar.b()), sVar);
        }
        if (bVar instanceof bk0.b) {
            bk0.b bVar2 = (bk0.b) bVar;
            return new h(new ii0.a(uj0.e.f90872r, new i(e.d(bVar2.b()))), new v0(bVar2.c()));
        }
        if (!(bVar instanceof xj0.a)) {
            if (bVar instanceof u) {
                u uVar = (u) bVar;
                return new h(new ii0.a(uj0.e.f90877w, new j(uVar.d().d(), e.f(uVar.b()))), b(uVar));
            }
            if (!(bVar instanceof p)) {
                throw new IOException("key parameters not recognized");
            }
            p pVar = (p) bVar;
            return new h(new ii0.a(uj0.e.F, new k(pVar.d().c(), pVar.d().d(), e.f(pVar.b()))), c(pVar));
        }
        ii0.a aVar2 = new ii0.a(uj0.e.f90876v);
        short[] sArrB = ((xj0.a) bVar).b();
        byte[] bArr = new byte[sArrB.length * 2];
        for (int i11 = 0; i11 != sArrB.length; i11++) {
            f.r(sArrB[i11], bArr, i11 * 2);
        }
        return new h(aVar2, new v0(bArr));
    }

    private static n b(u uVar) {
        byte[] bArrF = uVar.f();
        int iC = uVar.d().c();
        int iD = uVar.d().d();
        int iA = (int) w.a(bArrF, 0, 4);
        if (!w.l(iD, iA)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrG = w.g(bArrF, 4, iC);
        int i11 = 4 + iC;
        byte[] bArrG2 = w.g(bArrF, i11, iC);
        int i12 = i11 + iC;
        byte[] bArrG3 = w.g(bArrF, i12, iC);
        int i13 = i12 + iC;
        byte[] bArrG4 = w.g(bArrF, i13, iC);
        int i14 = i13 + iC;
        return new n(iA, bArrG, bArrG2, bArrG3, bArrG4, w.g(bArrF, i14, bArrF.length - i14));
    }

    private static l c(p pVar) {
        byte[] bArrF = pVar.f();
        int iB = pVar.d().b();
        int iC = pVar.d().c();
        int i11 = (iC + 7) / 8;
        int iA = (int) w.a(bArrF, 0, i11);
        if (!w.l(iC, iA)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        int i12 = i11 + 0;
        byte[] bArrG = w.g(bArrF, i12, iB);
        int i13 = i12 + iB;
        byte[] bArrG2 = w.g(bArrF, i13, iB);
        int i14 = i13 + iB;
        byte[] bArrG3 = w.g(bArrF, i14, iB);
        int i15 = i14 + iB;
        byte[] bArrG4 = w.g(bArrF, i15, iB);
        int i16 = i15 + iB;
        return new l(iA, bArrG, bArrG2, bArrG3, bArrG4, w.g(bArrF, i16, bArrF.length - i16));
    }
}
