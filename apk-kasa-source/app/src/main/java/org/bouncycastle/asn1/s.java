package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import org.bouncycastle.util.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class s extends ASN1Primitive implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Vector f84950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f84951b;

    protected s() {
        this.f84950a = new Vector();
        this.f84951b = false;
    }

    private byte[] n(ASN1Encodable aSN1Encodable) {
        try {
            return aSN1Encodable.c().f("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static s o(Object obj) {
        if (obj == null || (obj instanceof s)) {
            return (s) obj;
        }
        if (obj instanceof t) {
            return o(((t) obj).c());
        }
        if (obj instanceof byte[]) {
            try {
                return o(ASN1Primitive.j((byte[]) obj));
            } catch (IOException e11) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e11.getMessage());
            }
        }
        if (obj instanceof ASN1Encodable) {
            ASN1Primitive aSN1PrimitiveC = ((ASN1Encodable) obj).c();
            if (aSN1PrimitiveC instanceof s) {
                return (s) aSN1PrimitiveC;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static s p(w wVar, boolean z11) {
        if (z11) {
            if (wVar.r()) {
                return (s) wVar.p();
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        if (wVar.r()) {
            return wVar instanceof h0 ? new f0(aSN1PrimitiveP) : new p1(aSN1PrimitiveP);
        }
        if (aSN1PrimitiveP instanceof s) {
            return (s) aSN1PrimitiveP;
        }
        if (aSN1PrimitiveP instanceof q) {
            q qVar = (q) aSN1PrimitiveP;
            return wVar instanceof h0 ? new f0(qVar.s()) : new p1(qVar.s());
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + wVar.getClass().getName());
    }

    private ASN1Encodable q(Enumeration enumeration) {
        ASN1Encodable aSN1Encodable = (ASN1Encodable) enumeration.nextElement();
        return aSN1Encodable == null ? t0.f84956a : aSN1Encodable;
    }

    private boolean t(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i11 = 0; i11 != iMin; i11++) {
            byte b11 = bArr[i11];
            byte b12 = bArr2[i11];
            if (b11 != b12) {
                return (b11 & 255) < (b12 & 255);
            }
        }
        return iMin == bArr.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof s)) {
            return false;
        }
        s sVar = (s) aSN1Primitive;
        if (size() != sVar.size()) {
            return false;
        }
        Enumeration enumerationS = s();
        Enumeration enumerationS2 = sVar.s();
        while (enumerationS.hasMoreElements()) {
            ASN1Encodable aSN1EncodableQ = q(enumerationS);
            ASN1Encodable aSN1EncodableQ2 = q(enumerationS2);
            ASN1Primitive aSN1PrimitiveC = aSN1EncodableQ.c();
            ASN1Primitive aSN1PrimitiveC2 = aSN1EncodableQ2.c();
            if (aSN1PrimitiveC != aSN1PrimitiveC2 && !aSN1PrimitiveC.equals(aSN1PrimitiveC2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        Enumeration enumerationS = s();
        int size = size();
        while (enumerationS.hasMoreElements()) {
            size = (size * 17) ^ q(enumerationS).hashCode();
        }
        return size;
    }

    @Override // java.lang.Iterable
    public Iterator<ASN1Encodable> iterator() {
        return new a.C0660a(v());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        if (this.f84951b) {
            b1 b1Var = new b1();
            b1Var.f84950a = this.f84950a;
            return b1Var;
        }
        Vector vector = new Vector();
        for (int i11 = 0; i11 != this.f84950a.size(); i11++) {
            vector.addElement(this.f84950a.elementAt(i11));
        }
        b1 b1Var2 = new b1();
        b1Var2.f84950a = vector;
        b1Var2.u();
        return b1Var2;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive m() {
        p1 p1Var = new p1();
        p1Var.f84950a = this.f84950a;
        return p1Var;
    }

    public ASN1Encodable r(int i11) {
        return (ASN1Encodable) this.f84950a.elementAt(i11);
    }

    public Enumeration s() {
        return this.f84950a.elements();
    }

    public int size() {
        return this.f84950a.size();
    }

    public String toString() {
        return this.f84950a.toString();
    }

    protected void u() {
        if (this.f84951b) {
            return;
        }
        this.f84951b = true;
        if (this.f84950a.size() > 1) {
            int size = this.f84950a.size() - 1;
            boolean z11 = true;
            while (z11) {
                int i11 = 0;
                byte[] bArrN = n((ASN1Encodable) this.f84950a.elementAt(0));
                z11 = false;
                int i12 = 0;
                while (i12 != size) {
                    int i13 = i12 + 1;
                    byte[] bArrN2 = n((ASN1Encodable) this.f84950a.elementAt(i13));
                    if (t(bArrN, bArrN2)) {
                        bArrN = bArrN2;
                    } else {
                        Object objElementAt = this.f84950a.elementAt(i12);
                        Vector vector = this.f84950a;
                        vector.setElementAt(vector.elementAt(i13), i12);
                        this.f84950a.setElementAt(objElementAt, i13);
                        z11 = true;
                        i11 = i12;
                    }
                    i12 = i13;
                }
                size = i11;
            }
        }
    }

    public ASN1Encodable[] v() {
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[size()];
        for (int i11 = 0; i11 != size(); i11++) {
            aSN1EncodableArr[i11] = r(i11);
        }
        return aSN1EncodableArr;
    }

    protected s(ASN1Encodable aSN1Encodable) {
        Vector vector = new Vector();
        this.f84950a = vector;
        this.f84951b = false;
        vector.addElement(aSN1Encodable);
    }

    protected s(e eVar, boolean z11) {
        this.f84950a = new Vector();
        this.f84951b = false;
        for (int i11 = 0; i11 != eVar.c(); i11++) {
            this.f84950a.addElement(eVar.b(i11));
        }
        if (z11) {
            u();
        }
    }

    protected s(ASN1Encodable[] aSN1EncodableArr, boolean z11) {
        this.f84950a = new Vector();
        this.f84951b = false;
        for (int i11 = 0; i11 != aSN1EncodableArr.length; i11++) {
            this.f84950a.addElement(aSN1EncodableArr[i11]);
        }
        if (z11) {
            u();
        }
    }
}
