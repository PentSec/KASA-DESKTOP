package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes8.dex */
class p implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f85175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Hashtable f85176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Short f85177d;

    p() {
        this.f85175b = new q();
        this.f85176c = new Hashtable();
        this.f85177d = null;
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public void a(n0 n0Var) {
        this.f85174a = n0Var;
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        throw new IllegalStateException("Use fork() to get a definite Digest");
    }

    @Override // org.bouncycastle.crypto.g
    public void c(byte b11) throws IOException {
        q qVar = this.f85175b;
        if (qVar != null) {
            qVar.write(b11);
            return;
        }
        Enumeration enumerationElements = this.f85176c.elements();
        while (enumerationElements.hasMoreElements()) {
            ((org.bouncycastle.crypto.g) enumerationElements.nextElement()).c(b11);
        }
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public s0 d() {
        org.bouncycastle.crypto.g gVarL = i1.l(this.f85177d.shortValue(), (org.bouncycastle.crypto.g) this.f85176c.get(this.f85177d));
        q qVar = this.f85175b;
        if (qVar != null) {
            qVar.a(gVarL);
        }
        p pVar = new p(this.f85177d, gVarL);
        pVar.a(this.f85174a);
        return pVar;
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        throw new IllegalStateException("Use fork() to get a definite Digest");
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public s0 e() {
        int iG = this.f85174a.e().g();
        if (iG == 0) {
            m mVar = new m();
            mVar.a(this.f85174a);
            this.f85175b.a(mVar);
            return mVar.e();
        }
        Short shA = org.bouncycastle.util.h.a(i1.C(iG));
        this.f85177d = shA;
        l(shA);
        return this;
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        throw new IllegalStateException("Use fork() to get a definite Digest");
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public org.bouncycastle.crypto.g h() {
        k();
        if (this.f85175b == null) {
            return i1.l(this.f85177d.shortValue(), (org.bouncycastle.crypto.g) this.f85176c.get(this.f85177d));
        }
        org.bouncycastle.crypto.g gVarN = i1.n(this.f85177d.shortValue());
        this.f85175b.a(gVarN);
        return gVarN;
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public void j() {
        k();
    }

    protected void k() {
        if (this.f85175b == null || this.f85176c.size() > 4) {
            return;
        }
        Enumeration enumerationElements = this.f85176c.elements();
        while (enumerationElements.hasMoreElements()) {
            this.f85175b.a((org.bouncycastle.crypto.g) enumerationElements.nextElement());
        }
        this.f85175b = null;
    }

    protected void l(Short sh2) {
        if (this.f85176c.containsKey(sh2)) {
            return;
        }
        this.f85176c.put(sh2, i1.n(sh2.shortValue()));
    }

    @Override // org.bouncycastle.crypto.g
    public void reset() {
        q qVar = this.f85175b;
        if (qVar != null) {
            qVar.reset();
            return;
        }
        Enumeration enumerationElements = this.f85176c.elements();
        while (enumerationElements.hasMoreElements()) {
            ((org.bouncycastle.crypto.g) enumerationElements.nextElement()).reset();
        }
    }

    @Override // org.bouncycastle.crypto.g
    public void update(byte[] bArr, int i11, int i12) throws IOException {
        q qVar = this.f85175b;
        if (qVar != null) {
            qVar.write(bArr, i11, i12);
            return;
        }
        Enumeration enumerationElements = this.f85176c.elements();
        while (enumerationElements.hasMoreElements()) {
            ((org.bouncycastle.crypto.g) enumerationElements.nextElement()).update(bArr, i11, i12);
        }
    }

    private p(Short sh2, org.bouncycastle.crypto.g gVar) {
        this.f85175b = null;
        Hashtable hashtable = new Hashtable();
        this.f85176c = hashtable;
        this.f85177d = sh2;
        hashtable.put(sh2, gVar);
    }
}
