package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes8.dex */
public final class BDS implements Serializable {
    private static final long serialVersionUID = 1;
    private List<XMSSNode> authenticationPath;
    private int index;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f85361k;
    private Map<Integer, XMSSNode> keep;
    private Map<Integer, LinkedList<XMSSNode>> retain;
    private XMSSNode root;
    private Stack<XMSSNode> stack;
    private final List<BDSTreeHash> treeHashInstances;
    private final int treeHeight;
    private boolean used;
    private transient h wotsPlus;

    private BDS(BDS bds, org.bouncycastle.crypto.g gVar) {
        this.wotsPlus = new h(new j(gVar));
        this.treeHeight = bds.treeHeight;
        this.f85361k = bds.f85361k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = bds.retain;
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = bds.treeHashInstances;
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.used = bds.used;
        validate();
    }

    private BDSTreeHash getBDSTreeHashInstanceForUpdate() {
        BDSTreeHash bDSTreeHash = null;
        for (BDSTreeHash bDSTreeHash2 : this.treeHashInstances) {
            if (!bDSTreeHash2.isFinished() && bDSTreeHash2.isInitialized() && (bDSTreeHash == null || bDSTreeHash2.getHeight() < bDSTreeHash.getHeight() || (bDSTreeHash2.getHeight() == bDSTreeHash.getHeight() && bDSTreeHash2.getIndexLeaf() < bDSTreeHash.getIndexLeaf()))) {
                bDSTreeHash = bDSTreeHash2;
            }
        }
        return bDSTreeHash;
    }

    private void initialize(byte[] bArr, byte[] bArr2, g gVar) {
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        f fVar = (f) new f.b().g(gVar.b()).h(gVar.c()).l();
        d dVar = (d) new d.b().g(gVar.b()).h(gVar.c()).k();
        for (int i11 = 0; i11 < (1 << this.treeHeight); i11++) {
            gVar = (g) new g.b().g(gVar.b()).h(gVar.c()).p(i11).n(gVar.e()).o(gVar.f()).f(gVar.a()).l();
            h hVar = this.wotsPlus;
            hVar.h(hVar.g(bArr2, gVar), bArr);
            k kVarE = this.wotsPlus.e(gVar);
            fVar = (f) new f.b().g(fVar.b()).h(fVar.c()).n(i11).o(fVar.f()).p(fVar.g()).f(fVar.a()).l();
            XMSSNode xMSSNodeA = r.a(this.wotsPlus, kVarE, fVar);
            dVar = (d) new d.b().g(dVar.b()).h(dVar.c()).n(i11).f(dVar.a()).k();
            while (!this.stack.isEmpty() && this.stack.peek().getHeight() == xMSSNodeA.getHeight()) {
                int height = i11 / (1 << xMSSNodeA.getHeight());
                if (height == 1) {
                    this.authenticationPath.add(xMSSNodeA.clone());
                }
                if (height == 3 && xMSSNodeA.getHeight() < this.treeHeight - this.f85361k) {
                    this.treeHashInstances.get(xMSSNodeA.getHeight()).setNode(xMSSNodeA.clone());
                }
                if (height >= 3 && (height & 1) == 1 && xMSSNodeA.getHeight() >= this.treeHeight - this.f85361k && xMSSNodeA.getHeight() <= this.treeHeight - 2) {
                    if (this.retain.get(Integer.valueOf(xMSSNodeA.getHeight())) == null) {
                        LinkedList<XMSSNode> linkedList = new LinkedList<>();
                        linkedList.add(xMSSNodeA.clone());
                        this.retain.put(Integer.valueOf(xMSSNodeA.getHeight()), linkedList);
                    } else {
                        this.retain.get(Integer.valueOf(xMSSNodeA.getHeight())).add(xMSSNodeA.clone());
                    }
                }
                d dVar2 = (d) new d.b().g(dVar.b()).h(dVar.c()).m(dVar.e()).n((dVar.f() - 1) / 2).f(dVar.a()).k();
                XMSSNode xMSSNodeB = r.b(this.wotsPlus, this.stack.pop(), xMSSNodeA, dVar2);
                XMSSNode xMSSNode = new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue());
                dVar = (d) new d.b().g(dVar2.b()).h(dVar2.c()).m(dVar2.e() + 1).n(dVar2.f()).f(dVar2.a()).k();
                xMSSNodeA = xMSSNode;
            }
            this.stack.push(xMSSNodeA);
        }
        this.root = this.stack.pop();
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, g gVar) {
        List<XMSSNode> list;
        XMSSNode xMSSNodeRemoveFirst;
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.used) {
            throw new IllegalStateException("index already used");
        }
        int i11 = this.index;
        int i12 = this.treeHeight;
        if (i11 > (1 << i12) - 2) {
            throw new IllegalStateException("index out of bounds");
        }
        int iB = w.b(i11, i12);
        if (((this.index >> (iB + 1)) & 1) == 0 && iB < this.treeHeight - 1) {
            this.keep.put(Integer.valueOf(iB), this.authenticationPath.get(iB).clone());
        }
        f fVar = (f) new f.b().g(gVar.b()).h(gVar.c()).l();
        d dVar = (d) new d.b().g(gVar.b()).h(gVar.c()).k();
        if (iB == 0) {
            gVar = (g) new g.b().g(gVar.b()).h(gVar.c()).p(this.index).n(gVar.e()).o(gVar.f()).f(gVar.a()).l();
            h hVar = this.wotsPlus;
            hVar.h(hVar.g(bArr2, gVar), bArr);
            this.authenticationPath.set(0, r.a(this.wotsPlus, this.wotsPlus.e(gVar), (f) new f.b().g(fVar.b()).h(fVar.c()).n(this.index).o(fVar.f()).p(fVar.g()).f(fVar.a()).l()));
        } else {
            int i13 = iB - 1;
            d dVar2 = (d) new d.b().g(dVar.b()).h(dVar.c()).m(i13).n(this.index >> iB).f(dVar.a()).k();
            h hVar2 = this.wotsPlus;
            hVar2.h(hVar2.g(bArr2, gVar), bArr);
            XMSSNode xMSSNodeB = r.b(this.wotsPlus, this.authenticationPath.get(i13), this.keep.get(Integer.valueOf(i13)), dVar2);
            this.authenticationPath.set(iB, new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue()));
            this.keep.remove(Integer.valueOf(i13));
            for (int i14 = 0; i14 < iB; i14++) {
                if (i14 < this.treeHeight - this.f85361k) {
                    list = this.authenticationPath;
                    xMSSNodeRemoveFirst = this.treeHashInstances.get(i14).getTailNode();
                } else {
                    list = this.authenticationPath;
                    xMSSNodeRemoveFirst = this.retain.get(Integer.valueOf(i14)).removeFirst();
                }
                list.set(i14, xMSSNodeRemoveFirst);
            }
            int iMin = Math.min(iB, this.treeHeight - this.f85361k);
            for (int i15 = 0; i15 < iMin; i15++) {
                int i16 = this.index + 1 + ((1 << i15) * 3);
                if (i16 < (1 << this.treeHeight)) {
                    this.treeHashInstances.get(i15).initialize(i16);
                }
            }
        }
        for (int i17 = 0; i17 < ((this.treeHeight - this.f85361k) >> 1); i17++) {
            BDSTreeHash bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
            if (bDSTreeHashInstanceForUpdate != null) {
                bDSTreeHashInstanceForUpdate.update(this.stack, this.wotsPlus, bArr, bArr2, gVar);
            }
        }
        this.index++;
    }

    private void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!w.l(this.treeHeight, this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    protected List<XMSSNode> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        Iterator<XMSSNode> it = this.authenticationPath.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().clone());
        }
        return arrayList;
    }

    protected int getIndex() {
        return this.index;
    }

    public BDS getNextState(byte[] bArr, byte[] bArr2, g gVar) {
        return new BDS(this, bArr, bArr2, gVar);
    }

    protected XMSSNode getRoot() {
        return this.root.clone();
    }

    protected int getTreeHeight() {
        return this.treeHeight;
    }

    boolean isUsed() {
        return this.used;
    }

    public BDS withWOTSDigest(org.bouncycastle.asn1.m mVar) {
        return new BDS(this, c.a(mVar));
    }

    private BDS(BDS bds, byte[] bArr, byte[] bArr2, g gVar) {
        this.wotsPlus = bds.wotsPlus;
        this.treeHeight = bds.treeHeight;
        this.f85361k = bds.f85361k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = bds.retain;
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = bds.treeHashInstances;
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        nextAuthenticationPath(bArr, bArr2, gVar);
        bds.used = true;
    }

    private BDS(h hVar, int i11, int i12) {
        this.wotsPlus = hVar;
        this.treeHeight = i11;
        this.f85361k = i12;
        if (i12 <= i11 && i12 >= 2) {
            int i13 = i11 - i12;
            if (i13 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    this.treeHashInstances.add(new BDSTreeHash(i14));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    BDS(t tVar, int i11) {
        this(tVar.f(), tVar.d(), tVar.e());
        this.index = i11;
        this.used = true;
    }

    BDS(t tVar, byte[] bArr, byte[] bArr2, g gVar) {
        this(tVar.f(), tVar.d(), tVar.e());
        initialize(bArr, bArr2, gVar);
    }

    BDS(t tVar, byte[] bArr, byte[] bArr2, g gVar, int i11) {
        this(tVar.f(), tVar.d(), tVar.e());
        initialize(bArr, bArr2, gVar);
        while (this.index < i11) {
            nextAuthenticationPath(bArr, bArr2, gVar);
            this.used = false;
        }
    }
}
