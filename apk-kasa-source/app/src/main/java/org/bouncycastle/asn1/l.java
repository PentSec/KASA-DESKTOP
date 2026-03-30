package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l implements ASN1Encodable {
    @Override // org.bouncycastle.asn1.ASN1Encodable
    public abstract ASN1Primitive c();

    public byte[] e() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new p(byteArrayOutputStream).j(this);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ASN1Encodable) {
            return c().equals(((ASN1Encodable) obj).c());
        }
        return false;
    }

    public byte[] f(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        if (str.equals("DER")) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            new x0(byteArrayOutputStream).j(this);
        } else {
            if (!str.equals("DL")) {
                return e();
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            new n1(byteArrayOutputStream).j(this);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int hashCode() {
        return c().hashCode();
    }
}
