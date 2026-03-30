package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Stack;
import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes8.dex */
class BDSTreeHash implements Serializable {
    private static final long serialVersionUID = 1;
    private int height;
    private final int initialHeight;
    private int nextIndex;
    private XMSSNode tailNode;
    private boolean initialized = false;
    private boolean finished = false;

    BDSTreeHash(int i11) {
        this.initialHeight = i11;
    }

    int getHeight() {
        if (!this.initialized || this.finished) {
            return Integer.MAX_VALUE;
        }
        return this.height;
    }

    int getIndexLeaf() {
        return this.nextIndex;
    }

    public XMSSNode getTailNode() {
        return this.tailNode.clone();
    }

    void initialize(int i11) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i11;
        this.initialized = true;
        this.finished = false;
    }

    boolean isFinished() {
        return this.finished;
    }

    boolean isInitialized() {
        return this.initialized;
    }

    void setNode(XMSSNode xMSSNode) {
        this.tailNode = xMSSNode;
        int height = xMSSNode.getHeight();
        this.height = height;
        if (height == this.initialHeight) {
            this.finished = true;
        }
    }

    void update(Stack<XMSSNode> stack, h hVar, byte[] bArr, byte[] bArr2, g gVar) {
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        }
        g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).p(this.nextIndex).n(gVar.e()).o(gVar.f()).f(gVar.a()).l();
        f fVar = (f) new f.b().g(gVar2.b()).h(gVar2.c()).n(this.nextIndex).l();
        d dVar = (d) new d.b().g(gVar2.b()).h(gVar2.c()).n(this.nextIndex).k();
        hVar.h(hVar.g(bArr2, gVar2), bArr);
        XMSSNode xMSSNodeA = r.a(hVar, hVar.e(gVar2), fVar);
        while (!stack.isEmpty() && stack.peek().getHeight() == xMSSNodeA.getHeight() && stack.peek().getHeight() != this.initialHeight) {
            d dVar2 = (d) new d.b().g(dVar.b()).h(dVar.c()).m(dVar.e()).n((dVar.f() - 1) / 2).f(dVar.a()).k();
            XMSSNode xMSSNodeB = r.b(hVar, stack.pop(), xMSSNodeA, dVar2);
            XMSSNode xMSSNode = new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue());
            dVar = (d) new d.b().g(dVar2.b()).h(dVar2.c()).m(dVar2.e() + 1).n(dVar2.f()).f(dVar2.a()).k();
            xMSSNodeA = xMSSNode;
        }
        XMSSNode xMSSNode2 = this.tailNode;
        if (xMSSNode2 == null) {
            this.tailNode = xMSSNodeA;
        } else if (xMSSNode2.getHeight() == xMSSNodeA.getHeight()) {
            d dVar3 = (d) new d.b().g(dVar.b()).h(dVar.c()).m(dVar.e()).n((dVar.f() - 1) / 2).f(dVar.a()).k();
            xMSSNodeA = new XMSSNode(this.tailNode.getHeight() + 1, r.b(hVar, this.tailNode, xMSSNodeA, dVar3).getValue());
            this.tailNode = xMSSNodeA;
        } else {
            stack.push(xMSSNodeA);
        }
        if (this.tailNode.getHeight() == this.initialHeight) {
            this.finished = true;
        } else {
            this.height = xMSSNodeA.getHeight();
            this.nextIndex++;
        }
    }
}
