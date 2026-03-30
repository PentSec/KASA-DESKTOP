package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class w extends ASN1Primitive implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f84968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f84969b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f84970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ASN1Encodable f84971d;

    public w(boolean z11, int i11, ASN1Encodable aSN1Encodable) {
        this.f84970c = true;
        this.f84971d = null;
        if (aSN1Encodable instanceof d) {
            this.f84970c = true;
        } else {
            this.f84970c = z11;
        }
        this.f84968a = i11;
        if (!this.f84970c) {
            boolean z12 = aSN1Encodable.c() instanceof s;
        }
        this.f84971d = aSN1Encodable;
    }

    public static w n(Object obj) {
        if (obj == null || (obj instanceof w)) {
            return (w) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        try {
            return n(ASN1Primitive.j((byte[]) obj));
        } catch (IOException e11) {
            throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e11.getMessage());
        }
    }

    public static w o(w wVar, boolean z11) {
        if (z11) {
            return (w) wVar.p();
        }
        throw new IllegalArgumentException("implicitly tagged tagged object");
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() {
        return c();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof w)) {
            return false;
        }
        w wVar = (w) aSN1Primitive;
        if (this.f84968a != wVar.f84968a || this.f84969b != wVar.f84969b || this.f84970c != wVar.f84970c) {
            return false;
        }
        ASN1Encodable aSN1Encodable = this.f84971d;
        return aSN1Encodable == null ? wVar.f84971d == null : aSN1Encodable.c().equals(wVar.f84971d.c());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        int i11 = this.f84968a;
        ASN1Encodable aSN1Encodable = this.f84971d;
        return aSN1Encodable != null ? i11 ^ aSN1Encodable.hashCode() : i11;
    }

    public boolean isEmpty() {
        return this.f84969b;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        return new e1(this.f84970c, this.f84968a, this.f84971d);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive m() {
        return new q1(this.f84970c, this.f84968a, this.f84971d);
    }

    public ASN1Primitive p() {
        ASN1Encodable aSN1Encodable = this.f84971d;
        if (aSN1Encodable != null) {
            return aSN1Encodable.c();
        }
        return null;
    }

    public int q() {
        return this.f84968a;
    }

    public boolean r() {
        return this.f84970c;
    }

    public String toString() {
        return "[" + this.f84968a + "]" + this.f84971d;
    }
}
