package org.bouncycastle.pqc.jcajce.provider.gmss;

import java.security.PublicKey;
import org.bouncycastle.asn1.m;
import org.bouncycastle.crypto.e;
import org.bouncycastle.util.encoders.d;
import vj0.b;
import vj0.c;

/* JADX INFO: loaded from: classes8.dex */
public class BCGMSSPublicKey implements e, PublicKey {
    private static final long serialVersionUID = 1;
    private b gmssParameterSet;
    private b gmssParams;
    private byte[] publicKeyBytes;

    public BCGMSSPublicKey(c cVar) {
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        m mVar = uj0.e.f90853a;
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public b getParameterSet() {
        return null;
    }

    public byte[] getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("GMSS public key : ");
        sb2.append(new String(d.b(this.publicKeyBytes)));
        sb2.append("\nHeight of Trees: \n");
        throw null;
    }

    public BCGMSSPublicKey(byte[] bArr, b bVar) {
        this.publicKeyBytes = bArr;
    }
}
