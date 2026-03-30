package ii0;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class m extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Hashtable f78518a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f78519b = new Vector();

    private m(org.bouncycastle.asn1.q qVar) {
        Enumeration enumerationR = qVar.r();
        while (enumerationR.hasMoreElements()) {
            l lVarJ = l.j(enumerationR.nextElement());
            if (this.f78518a.containsKey(lVarJ.h())) {
                throw new IllegalArgumentException("repeated extension found: " + lVarJ.h());
            }
            this.f78518a.put(lVarJ.h(), lVarJ);
            this.f78519b.addElement(lVarJ.h());
        }
    }

    private org.bouncycastle.asn1.m[] j(boolean z11) {
        Vector vector = new Vector();
        for (int i11 = 0; i11 != this.f78519b.size(); i11++) {
            Object objElementAt = this.f78519b.elementAt(i11);
            if (((l) this.f78518a.get(objElementAt)).l() == z11) {
                vector.addElement(objElementAt);
            }
        }
        return o(vector);
    }

    public static m l(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    private org.bouncycastle.asn1.m[] o(Vector vector) {
        int size = vector.size();
        org.bouncycastle.asn1.m[] mVarArr = new org.bouncycastle.asn1.m[size];
        for (int i11 = 0; i11 != size; i11++) {
            mVarArr[i11] = (org.bouncycastle.asn1.m) vector.elementAt(i11);
        }
        return mVarArr;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        Enumeration enumerationElements = this.f78519b.elements();
        while (enumerationElements.hasMoreElements()) {
            eVar.a((l) this.f78518a.get((org.bouncycastle.asn1.m) enumerationElements.nextElement()));
        }
        return new z0(eVar);
    }

    public org.bouncycastle.asn1.m[] g() {
        return j(true);
    }

    public l h(org.bouncycastle.asn1.m mVar) {
        return (l) this.f78518a.get(mVar);
    }

    public org.bouncycastle.asn1.m[] i() {
        return o(this.f78519b);
    }

    public ASN1Encodable k(org.bouncycastle.asn1.m mVar) {
        l lVarH = h(mVar);
        if (lVarH != null) {
            return lVarH.k();
        }
        return null;
    }

    public org.bouncycastle.asn1.m[] m() {
        return j(false);
    }

    public Enumeration n() {
        return this.f78519b.elements();
    }

    public m(l[] lVarArr) {
        for (int i11 = 0; i11 != lVarArr.length; i11++) {
            l lVar = lVarArr[i11];
            this.f78519b.addElement(lVar.h());
            this.f78518a.put(lVar.h(), lVar);
        }
    }
}
