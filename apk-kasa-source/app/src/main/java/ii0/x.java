package ii0;

import java.util.Enumeration;
import java.util.NoSuchElementException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class x extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.j f78546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ii0.a f78547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    gi0.c f78548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    z f78549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z f78550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    org.bouncycastle.asn1.q f78551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    m f78552g;

    public static class b extends org.bouncycastle.asn1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        org.bouncycastle.asn1.q f78553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        m f78554b;

        private b(org.bouncycastle.asn1.q qVar) {
            if (qVar.size() >= 2 && qVar.size() <= 3) {
                this.f78553a = qVar;
                return;
            }
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }

        public static b h(Object obj) {
            if (obj instanceof b) {
                return (b) obj;
            }
            if (obj != null) {
                return new b(org.bouncycastle.asn1.q.n(obj));
            }
            return null;
        }

        @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
        public ASN1Primitive c() {
            return this.f78553a;
        }

        public m g() {
            if (this.f78554b == null && this.f78553a.size() == 3) {
                this.f78554b = m.l(this.f78553a.q(2));
            }
            return this.f78554b;
        }

        public org.bouncycastle.asn1.j i() {
            return org.bouncycastle.asn1.j.n(this.f78553a.q(0));
        }

        public boolean j() {
            return this.f78553a.size() == 3;
        }
    }

    private class c implements Enumeration {
        private c() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            throw new NoSuchElementException("Empty Enumeration");
        }
    }

    private class d implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Enumeration f78556a;

        d(Enumeration enumeration) {
            this.f78556a = enumeration;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f78556a.hasMoreElements();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return b.h(this.f78556a.nextElement());
        }
    }

    public x(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() < 3 || qVar.size() > 7) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        int i11 = 0;
        if (qVar.q(0) instanceof org.bouncycastle.asn1.j) {
            this.f78546a = org.bouncycastle.asn1.j.n(qVar.q(0));
            i11 = 1;
        } else {
            this.f78546a = null;
        }
        int i12 = i11 + 1;
        this.f78547b = ii0.a.h(qVar.q(i11));
        int i13 = i12 + 1;
        this.f78548c = gi0.c.i(qVar.q(i12));
        int i14 = i13 + 1;
        this.f78549d = z.h(qVar.q(i13));
        if (i14 < qVar.size() && ((qVar.q(i14) instanceof org.bouncycastle.asn1.x) || (qVar.q(i14) instanceof org.bouncycastle.asn1.h) || (qVar.q(i14) instanceof z))) {
            this.f78550e = z.h(qVar.q(i14));
            i14++;
        }
        if (i14 < qVar.size() && !(qVar.q(i14) instanceof org.bouncycastle.asn1.w)) {
            this.f78551f = org.bouncycastle.asn1.q.n(qVar.q(i14));
            i14++;
        }
        if (i14 >= qVar.size() || !(qVar.q(i14) instanceof org.bouncycastle.asn1.w)) {
            return;
        }
        this.f78552g = m.l(org.bouncycastle.asn1.q.o((org.bouncycastle.asn1.w) qVar.q(i14), true));
    }

    public static x h(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        org.bouncycastle.asn1.j jVar = this.f78546a;
        if (jVar != null) {
            eVar.a(jVar);
        }
        eVar.a(this.f78547b);
        eVar.a(this.f78548c);
        eVar.a(this.f78549d);
        z zVar = this.f78550e;
        if (zVar != null) {
            eVar.a(zVar);
        }
        org.bouncycastle.asn1.q qVar = this.f78551f;
        if (qVar != null) {
            eVar.a(qVar);
        }
        if (this.f78552g != null) {
            eVar.a(new e1(0, this.f78552g));
        }
        return new z0(eVar);
    }

    public m g() {
        return this.f78552g;
    }

    public gi0.c i() {
        return this.f78548c;
    }

    public z j() {
        return this.f78550e;
    }

    public Enumeration k() {
        org.bouncycastle.asn1.q qVar = this.f78551f;
        return qVar == null ? new c() : new d(qVar.r());
    }

    public b[] l() {
        org.bouncycastle.asn1.q qVar = this.f78551f;
        if (qVar == null) {
            return new b[0];
        }
        int size = qVar.size();
        b[] bVarArr = new b[size];
        for (int i11 = 0; i11 < size; i11++) {
            bVarArr[i11] = b.h(this.f78551f.q(i11));
        }
        return bVarArr;
    }

    public ii0.a m() {
        return this.f78547b;
    }

    public z n() {
        return this.f78549d;
    }
}
