package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class s0 extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f84952a;

    public s0(String str) {
        this(str, false);
    }

    public static s0 n(Object obj) {
        if (obj == null || (obj instanceof s0)) {
            return (s0) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (s0) ASN1Primitive.j((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    public static s0 o(w wVar, boolean z11) {
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        return (z11 || (aSN1PrimitiveP instanceof s0)) ? n(aSN1PrimitiveP) : new s0(((n) aSN1PrimitiveP).p());
    }

    public static boolean p(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof s0) {
            return org.bouncycastle.util.a.c(this.f84952a, ((s0) aSN1Primitive).f84952a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.v
    public String getString() {
        return org.bouncycastle.util.i.b(this.f84952a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(22, this.f84952a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84952a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84952a.length) + 1 + this.f84952a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public s0(String str, boolean z11) {
        if (str == null) {
            throw new NullPointerException("string cannot be null");
        }
        if (z11 && !p(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.f84952a = org.bouncycastle.util.i.e(str);
    }

    s0(byte[] bArr) {
        this.f84952a = bArr;
    }
}
