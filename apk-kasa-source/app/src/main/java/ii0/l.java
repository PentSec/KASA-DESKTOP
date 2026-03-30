package ii0;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class l extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.m f78515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.bouncycastle.asn1.n f78517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78496d = new org.bouncycastle.asn1.m("2.5.29.9").u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78497e = new org.bouncycastle.asn1.m("2.5.29.14").u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78498f = new org.bouncycastle.asn1.m("2.5.29.15").u();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78499g = new org.bouncycastle.asn1.m("2.5.29.16").u();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78500i = new org.bouncycastle.asn1.m("2.5.29.17").u();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78502k = new org.bouncycastle.asn1.m("2.5.29.18").u();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78503o = new org.bouncycastle.asn1.m("2.5.29.19").u();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78504p = new org.bouncycastle.asn1.m("2.5.29.20").u();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78507q = new org.bouncycastle.asn1.m("2.5.29.21").u();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78508r = new org.bouncycastle.asn1.m("2.5.29.23").u();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78509s = new org.bouncycastle.asn1.m("2.5.29.24").u();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78510v = new org.bouncycastle.asn1.m("2.5.29.27").u();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78511w = new org.bouncycastle.asn1.m("2.5.29.28").u();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78512x = new org.bouncycastle.asn1.m("2.5.29.29").u();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78513y = new org.bouncycastle.asn1.m("2.5.29.30").u();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78514z = new org.bouncycastle.asn1.m("2.5.29.31").u();
    public static final org.bouncycastle.asn1.m A = new org.bouncycastle.asn1.m("2.5.29.32").u();
    public static final org.bouncycastle.asn1.m B = new org.bouncycastle.asn1.m("2.5.29.33").u();
    public static final org.bouncycastle.asn1.m H = new org.bouncycastle.asn1.m("2.5.29.35").u();
    public static final org.bouncycastle.asn1.m I = new org.bouncycastle.asn1.m("2.5.29.36").u();
    public static final org.bouncycastle.asn1.m L = new org.bouncycastle.asn1.m("2.5.29.37").u();
    public static final org.bouncycastle.asn1.m M = new org.bouncycastle.asn1.m("2.5.29.46").u();
    public static final org.bouncycastle.asn1.m P = new org.bouncycastle.asn1.m("2.5.29.54").u();
    public static final org.bouncycastle.asn1.m Q = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.1.1").u();
    public static final org.bouncycastle.asn1.m W = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.1.11").u();
    public static final org.bouncycastle.asn1.m X = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.1.12").u();
    public static final org.bouncycastle.asn1.m Y = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.1.2").u();
    public static final org.bouncycastle.asn1.m Z = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.1.3").u();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78505p0 = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.1.4").u();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78495b1 = new org.bouncycastle.asn1.m("2.5.29.56").u();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78501i1 = new org.bouncycastle.asn1.m("2.5.29.55").u();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78506p1 = new org.bouncycastle.asn1.m("2.5.29.60").u();

    private l(org.bouncycastle.asn1.q qVar) {
        ASN1Encodable aSN1EncodableQ;
        if (qVar.size() == 2) {
            this.f78515a = org.bouncycastle.asn1.m.s(qVar.q(0));
            this.f78516b = false;
            aSN1EncodableQ = qVar.q(1);
        } else {
            if (qVar.size() != 3) {
                throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
            }
            this.f78515a = org.bouncycastle.asn1.m.s(qVar.q(0));
            this.f78516b = org.bouncycastle.asn1.c.o(qVar.q(1)).r();
            aSN1EncodableQ = qVar.q(2);
        }
        this.f78517c = org.bouncycastle.asn1.n.n(aSN1EncodableQ);
    }

    private static ASN1Primitive g(l lVar) throws IllegalArgumentException {
        try {
            return ASN1Primitive.j(lVar.i().p());
        } catch (IOException e11) {
            throw new IllegalArgumentException("can't convert extension: " + e11);
        }
    }

    public static l j(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78515a);
        if (this.f78516b) {
            eVar.a(org.bouncycastle.asn1.c.q(true));
        }
        eVar.a(this.f78517c);
        return new z0(eVar);
    }

    @Override // org.bouncycastle.asn1.l
    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.h().equals(h()) && lVar.i().equals(i()) && lVar.l() == l();
    }

    public org.bouncycastle.asn1.m h() {
        return this.f78515a;
    }

    @Override // org.bouncycastle.asn1.l
    public int hashCode() {
        return l() ? i().hashCode() ^ h().hashCode() : ~(i().hashCode() ^ h().hashCode());
    }

    public org.bouncycastle.asn1.n i() {
        return this.f78517c;
    }

    public ASN1Encodable k() {
        return g(this);
    }

    public boolean l() {
        return this.f78516b;
    }
}
