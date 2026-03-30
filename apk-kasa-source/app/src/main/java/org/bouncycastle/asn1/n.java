package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n extends ASN1Primitive implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f84934a;

    public n(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("string cannot be null");
        }
        this.f84934a = bArr;
    }

    public static n n(Object obj) {
        if (obj == null || (obj instanceof n)) {
            return (n) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return n(ASN1Primitive.j((byte[]) obj));
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e11.getMessage());
            }
        }
        if (obj instanceof ASN1Encodable) {
            ASN1Primitive aSN1PrimitiveC = ((ASN1Encodable) obj).c();
            if (aSN1PrimitiveC instanceof n) {
                return (n) aSN1PrimitiveC;
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static n o(w wVar, boolean z11) {
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        return (z11 || (aSN1PrimitiveP instanceof n)) ? n(aSN1PrimitiveP) : b0.r(q.n(aSN1PrimitiveP));
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() {
        return c();
    }

    @Override // org.bouncycastle.asn1.o
    public InputStream b() {
        return new ByteArrayInputStream(this.f84934a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof n) {
            return org.bouncycastle.util.a.c(this.f84934a, ((n) aSN1Primitive).f84934a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(p());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        return new v0(this.f84934a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive m() {
        return new v0(this.f84934a);
    }

    public byte[] p() {
        return this.f84934a;
    }

    public String toString() {
        return "#" + org.bouncycastle.util.i.b(org.bouncycastle.util.encoders.d.b(this.f84934a));
    }
}
