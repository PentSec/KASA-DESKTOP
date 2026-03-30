package fj0;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.m;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    ASN1Encodable getBagAttribute(m mVar);

    Enumeration getBagAttributeKeys();

    void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable);
}
