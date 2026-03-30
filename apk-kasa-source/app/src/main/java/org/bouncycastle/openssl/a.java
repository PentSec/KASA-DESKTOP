package org.bouncycastle.openssl;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.g1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.w;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f85333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f85334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f85335c;

    a(byte[] bArr) {
        Enumeration enumerationR = q.n(bArr).r();
        while (enumerationR.hasMoreElements()) {
            ASN1Encodable aSN1Encodable = (ASN1Encodable) enumerationR.nextElement();
            if (aSN1Encodable instanceof q) {
                this.f85333a = q.n(aSN1Encodable);
            } else if (aSN1Encodable instanceof w) {
                this.f85334b = q.o((w) aSN1Encodable, false);
            } else if (aSN1Encodable instanceof g1) {
                this.f85335c = g1.n(aSN1Encodable).getString();
            }
        }
    }
}
