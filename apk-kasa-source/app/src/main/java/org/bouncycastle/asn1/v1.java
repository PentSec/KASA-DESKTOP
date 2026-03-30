package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
class v1 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f84966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f84967b = a();

    public v1(byte[] bArr) {
        this.f84966a = new i(bArr, true);
    }

    private Object a() {
        try {
            return this.f84966a.l();
        } catch (IOException e11) {
            throw new ASN1ParsingException("malformed DER construction: " + e11, e11);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f84967b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f84967b;
        this.f84967b = a();
        return obj;
    }
}
