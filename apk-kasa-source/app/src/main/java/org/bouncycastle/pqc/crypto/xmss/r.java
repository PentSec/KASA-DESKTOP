package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;

/* JADX INFO: loaded from: classes8.dex */
class r {
    static XMSSNode a(h hVar, k kVar, f fVar) {
        double d11;
        if (kVar == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (fVar == null) {
            throw new NullPointerException("address == null");
        }
        int iC = hVar.d().c();
        byte[][] bArrA = kVar.a();
        XMSSNode[] xMSSNodeArr = new XMSSNode[bArrA.length];
        for (int i11 = 0; i11 < bArrA.length; i11++) {
            xMSSNodeArr[i11] = new XMSSNode(0, bArrA[i11]);
        }
        f.b bVarF = new f.b().g(fVar.b()).h(fVar.c()).n(fVar.e()).o(0).p(fVar.g()).f(fVar.a());
        while (true) {
            f fVar2 = (f) bVarF.l();
            if (iC <= 1) {
                return xMSSNodeArr[0];
            }
            int i12 = 0;
            while (true) {
                d11 = iC / 2;
                if (i12 >= ((int) Math.floor(d11))) {
                    break;
                }
                fVar2 = (f) new f.b().g(fVar2.b()).h(fVar2.c()).n(fVar2.e()).o(fVar2.f()).p(i12).f(fVar2.a()).l();
                int i13 = i12 * 2;
                xMSSNodeArr[i12] = b(hVar, xMSSNodeArr[i13], xMSSNodeArr[i13 + 1], fVar2);
                i12++;
            }
            if (iC % 2 == 1) {
                xMSSNodeArr[(int) Math.floor(d11)] = xMSSNodeArr[iC - 1];
            }
            iC = (int) Math.ceil(((double) iC) / 2.0d);
            bVarF = new f.b().g(fVar2.b()).h(fVar2.c()).n(fVar2.e()).o(fVar2.f() + 1).p(fVar2.g()).f(fVar2.a());
        }
    }

    static XMSSNode b(h hVar, XMSSNode xMSSNode, XMSSNode xMSSNode2, l lVar) {
        if (xMSSNode == null) {
            throw new NullPointerException("left == null");
        }
        if (xMSSNode2 == null) {
            throw new NullPointerException("right == null");
        }
        if (xMSSNode.getHeight() != xMSSNode2.getHeight()) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        if (lVar == null) {
            throw new NullPointerException("address == null");
        }
        byte[] bArrF = hVar.f();
        if (lVar instanceof f) {
            f fVar = (f) lVar;
            lVar = (f) new f.b().g(fVar.b()).h(fVar.c()).n(fVar.e()).o(fVar.f()).p(fVar.g()).f(0).l();
        } else if (lVar instanceof d) {
            d dVar = (d) lVar;
            lVar = (d) new d.b().g(dVar.b()).h(dVar.c()).m(dVar.e()).n(dVar.f()).f(0).k();
        }
        byte[] bArrC = hVar.c().c(bArrF, lVar.d());
        if (lVar instanceof f) {
            f fVar2 = (f) lVar;
            lVar = (f) new f.b().g(fVar2.b()).h(fVar2.c()).n(fVar2.e()).o(fVar2.f()).p(fVar2.g()).f(1).l();
        } else if (lVar instanceof d) {
            d dVar2 = (d) lVar;
            lVar = (d) new d.b().g(dVar2.b()).h(dVar2.c()).m(dVar2.e()).n(dVar2.f()).f(1).k();
        }
        byte[] bArrC2 = hVar.c().c(bArrF, lVar.d());
        if (lVar instanceof f) {
            f fVar3 = (f) lVar;
            lVar = (f) new f.b().g(fVar3.b()).h(fVar3.c()).n(fVar3.e()).o(fVar3.f()).p(fVar3.g()).f(2).l();
        } else if (lVar instanceof d) {
            d dVar3 = (d) lVar;
            lVar = (d) new d.b().g(dVar3.b()).h(dVar3.c()).m(dVar3.e()).n(dVar3.f()).f(2).k();
        }
        byte[] bArrC3 = hVar.c().c(bArrF, lVar.d());
        int iB = hVar.d().b();
        byte[] bArr = new byte[iB * 2];
        for (int i11 = 0; i11 < iB; i11++) {
            bArr[i11] = (byte) (xMSSNode.getValue()[i11] ^ bArrC2[i11]);
        }
        for (int i12 = 0; i12 < iB; i12++) {
            bArr[i12 + iB] = (byte) (xMSSNode2.getValue()[i12] ^ bArrC3[i12]);
        }
        return new XMSSNode(xMSSNode.getHeight(), hVar.c().b(bArrC, bArr));
    }
}
