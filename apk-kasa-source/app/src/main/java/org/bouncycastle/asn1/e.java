package org.bouncycastle.asn1;

import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vector f84877a = new Vector();

    public void a(ASN1Encodable aSN1Encodable) {
        this.f84877a.addElement(aSN1Encodable);
    }

    public ASN1Encodable b(int i11) {
        return (ASN1Encodable) this.f84877a.elementAt(i11);
    }

    public int c() {
        return this.f84877a.size();
    }
}
