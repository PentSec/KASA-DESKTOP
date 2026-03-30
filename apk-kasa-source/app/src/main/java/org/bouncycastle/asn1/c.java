package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class c extends ASN1Primitive {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f84869b = {-1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f84870c = {0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f84871d = new c(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f84872e = new c(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f84873a;

    public c(boolean z11) {
        this.f84873a = z11 ? f84869b : f84870c;
    }

    static c n(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b11 = bArr[0];
        return b11 == 0 ? f84871d : (b11 & 255) == 255 ? f84872e : new c(bArr);
    }

    public static c o(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (c) ASN1Primitive.j((byte[]) obj);
        } catch (IOException e11) {
            throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e11.getMessage());
        }
    }

    public static c p(w wVar, boolean z11) {
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        return (z11 || (aSN1PrimitiveP instanceof c)) ? o(aSN1PrimitiveP) : n(((n) aSN1PrimitiveP).p());
    }

    public static c q(boolean z11) {
        return z11 ? f84872e : f84871d;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    protected boolean g(ASN1Primitive aSN1Primitive) {
        return (aSN1Primitive instanceof c) && this.f84873a[0] == ((c) aSN1Primitive).f84873a[0];
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(1, this.f84873a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return this.f84873a[0];
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return 3;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public boolean r() {
        return this.f84873a[0] != 0;
    }

    public String toString() {
        return this.f84873a[0] != 0 ? "TRUE" : "FALSE";
    }

    c(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
        byte b11 = bArr[0];
        if (b11 == 0) {
            this.f84873a = f84870c;
        } else if ((b11 & 255) == 255) {
            this.f84873a = f84869b;
        } else {
            this.f84873a = org.bouncycastle.util.a.g(bArr);
        }
    }
}
