package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes8.dex */
public class BDSStateMap implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    private final Map<Integer, BDS> bdsState = new TreeMap();

    BDSStateMap() {
    }

    private void updateState(o oVar, long j11, byte[] bArr, byte[] bArr2) {
        t tVarG = oVar.g();
        int iD = tVarG.d();
        long j12 = w.j(j11, iD);
        int i11 = w.i(j11, iD);
        g gVar = (g) new g.b().h(j12).p(i11).l();
        int i12 = (1 << iD) - 1;
        if (i11 < i12) {
            if (get(0) == null || i11 == 0) {
                put(0, new BDS(tVarG, bArr, bArr2, gVar));
            }
            update(0, bArr, bArr2, gVar);
        }
        for (int i13 = 1; i13 < oVar.d(); i13++) {
            int i14 = w.i(j12, iD);
            j12 = w.j(j12, iD);
            g gVar2 = (g) new g.b().g(i13).h(j12).p(i14).l();
            if (i14 < i12 && w.m(j11, iD, i13)) {
                if (get(i13) == null) {
                    put(i13, new BDS(oVar.g(), bArr, bArr2, gVar2));
                }
                update(i13, bArr, bArr2, gVar2);
            }
        }
    }

    BDS get(int i11) {
        return this.bdsState.get(org.bouncycastle.util.d.b(i11));
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    void put(int i11, BDS bds) {
        this.bdsState.put(org.bouncycastle.util.d.b(i11), bds);
    }

    BDS update(int i11, byte[] bArr, byte[] bArr2, g gVar) {
        return this.bdsState.put(org.bouncycastle.util.d.b(i11), this.bdsState.get(org.bouncycastle.util.d.b(i11)).getNextState(bArr, bArr2, gVar));
    }

    public BDSStateMap withWOTSDigest(org.bouncycastle.asn1.m mVar) {
        BDSStateMap bDSStateMap = new BDSStateMap();
        for (Integer num : this.bdsState.keySet()) {
            bDSStateMap.bdsState.put(num, this.bdsState.get(num).withWOTSDigest(mVar));
        }
        return bDSStateMap;
    }

    BDSStateMap(BDSStateMap bDSStateMap, o oVar, long j11, byte[] bArr, byte[] bArr2) {
        for (Integer num : bDSStateMap.bdsState.keySet()) {
            this.bdsState.put(num, bDSStateMap.bdsState.get(num));
        }
        updateState(oVar, j11, bArr, bArr2);
    }

    BDSStateMap(o oVar, long j11, byte[] bArr, byte[] bArr2) {
        for (long j12 = 0; j12 < j11; j12++) {
            updateState(oVar, j12, bArr, bArr2);
        }
    }
}
