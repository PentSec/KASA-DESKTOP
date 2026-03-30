package org.bouncycastle.asn1;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class j extends ASN1Primitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f84923a;

    public j(long j11) {
        this.f84923a = BigInteger.valueOf(j11).toByteArray();
    }

    public static j n(Object obj) {
        if (obj == null || (obj instanceof j)) {
            return (j) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (j) ASN1Primitive.j((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    public static j o(w wVar, boolean z11) {
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        return (z11 || (aSN1PrimitiveP instanceof j)) ? n(aSN1PrimitiveP) : new j(n.n(aSN1PrimitiveP).p());
    }

    static boolean r(byte[] bArr) {
        if (bArr.length > 1) {
            byte b11 = bArr[0];
            if (b11 == 0 && (bArr[1] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                return true;
            }
            if (b11 == -1 && (bArr[1] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof j) {
            return org.bouncycastle.util.a.c(this.f84923a, ((j) aSN1Primitive).f84923a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(2, this.f84923a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f84923a;
            if (i11 == bArr.length) {
                return i12;
            }
            i12 ^= (bArr[i11] & 255) << (i11 % 4);
            i11++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84923a.length) + 1 + this.f84923a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public BigInteger p() {
        return new BigInteger(1, this.f84923a);
    }

    public BigInteger q() {
        return new BigInteger(this.f84923a);
    }

    public String toString() {
        return q().toString();
    }

    public j(BigInteger bigInteger) {
        this.f84923a = bigInteger.toByteArray();
    }

    public j(byte[] bArr) {
        this(bArr, true);
    }

    j(byte[] bArr, boolean z11) {
        if (!org.bouncycastle.util.g.c("org.bouncycastle.asn1.allow_unsafe_integer") && r(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f84923a = z11 ? org.bouncycastle.util.a.g(bArr) : bArr;
    }
}
