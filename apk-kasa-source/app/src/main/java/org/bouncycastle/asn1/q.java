package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import org.bouncycastle.util.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q extends ASN1Primitive implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Vector f84944a;

    protected q() {
        this.f84944a = new Vector();
    }

    public static q n(Object obj) {
        if (obj == null || (obj instanceof q)) {
            return (q) obj;
        }
        if (obj instanceof r) {
            return n(((r) obj).c());
        }
        if (obj instanceof byte[]) {
            try {
                return n(ASN1Primitive.j((byte[]) obj));
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e11.getMessage());
            }
        }
        if (obj instanceof ASN1Encodable) {
            ASN1Primitive aSN1PrimitiveC = ((ASN1Encodable) obj).c();
            if (aSN1PrimitiveC instanceof q) {
                return (q) aSN1PrimitiveC;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static q o(w wVar, boolean z11) {
        if (z11) {
            if (wVar.r()) {
                return n(wVar.p().c());
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        if (wVar.r()) {
            return wVar instanceof h0 ? new d0(aSN1PrimitiveP) : new o1(aSN1PrimitiveP);
        }
        if (aSN1PrimitiveP instanceof q) {
            return (q) aSN1PrimitiveP;
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + wVar.getClass().getName());
    }

    private ASN1Encodable p(Enumeration enumeration) {
        return (ASN1Encodable) enumeration.nextElement();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof q)) {
            return false;
        }
        q qVar = (q) aSN1Primitive;
        if (size() != qVar.size()) {
            return false;
        }
        Enumeration enumerationR = r();
        Enumeration enumerationR2 = qVar.r();
        while (enumerationR.hasMoreElements()) {
            ASN1Encodable aSN1EncodableP = p(enumerationR);
            ASN1Encodable aSN1EncodableP2 = p(enumerationR2);
            ASN1Primitive aSN1PrimitiveC = aSN1EncodableP.c();
            ASN1Primitive aSN1PrimitiveC2 = aSN1EncodableP2.c();
            if (aSN1PrimitiveC != aSN1PrimitiveC2 && !aSN1PrimitiveC.equals(aSN1PrimitiveC2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        Enumeration enumerationR = r();
        int size = size();
        while (enumerationR.hasMoreElements()) {
            size = (size * 17) ^ p(enumerationR).hashCode();
        }
        return size;
    }

    @Override // java.lang.Iterable
    public Iterator<ASN1Encodable> iterator() {
        return new a.C0660a(s());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        z0 z0Var = new z0();
        z0Var.f84944a = this.f84944a;
        return z0Var;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive m() {
        o1 o1Var = new o1();
        o1Var.f84944a = this.f84944a;
        return o1Var;
    }

    public ASN1Encodable q(int i11) {
        return (ASN1Encodable) this.f84944a.elementAt(i11);
    }

    public Enumeration r() {
        return this.f84944a.elements();
    }

    public ASN1Encodable[] s() {
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[size()];
        for (int i11 = 0; i11 != size(); i11++) {
            aSN1EncodableArr[i11] = q(i11);
        }
        return aSN1EncodableArr;
    }

    public int size() {
        return this.f84944a.size();
    }

    public String toString() {
        return this.f84944a.toString();
    }

    protected q(ASN1Encodable aSN1Encodable) {
        Vector vector = new Vector();
        this.f84944a = vector;
        vector.addElement(aSN1Encodable);
    }

    protected q(e eVar) {
        this.f84944a = new Vector();
        for (int i11 = 0; i11 != eVar.c(); i11++) {
            this.f84944a.addElement(eVar.b(i11));
        }
    }

    protected q(ASN1Encodable[] aSN1EncodableArr) {
        this.f84944a = new Vector();
        for (int i11 = 0; i11 != aSN1EncodableArr.length; i11++) {
            this.f84944a.addElement(aSN1EncodableArr[i11]);
        }
    }
}
