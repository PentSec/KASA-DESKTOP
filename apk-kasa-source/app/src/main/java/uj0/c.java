package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f90844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f90845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f90846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f90847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f90848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f90849g;

    public c(int i11, int i12, gk0.b bVar, gk0.i iVar, gk0.h hVar, gk0.h hVar2, gk0.a aVar) {
        this.f90843a = i11;
        this.f90844b = i12;
        this.f90845c = bVar.e();
        this.f90846d = iVar.h();
        this.f90847e = aVar.c();
        this.f90848f = hVar.a();
        this.f90849g = hVar2.a();
    }

    public static c i(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(this.f90843a));
        eVar.a(new org.bouncycastle.asn1.j(this.f90844b));
        eVar.a(new v0(this.f90845c));
        eVar.a(new v0(this.f90846d));
        eVar.a(new v0(this.f90848f));
        eVar.a(new v0(this.f90849g));
        eVar.a(new v0(this.f90847e));
        return new z0(eVar);
    }

    public gk0.b g() {
        return new gk0.b(this.f90845c);
    }

    public gk0.i h() {
        return new gk0.i(g(), this.f90846d);
    }

    public int j() {
        return this.f90844b;
    }

    public int k() {
        return this.f90843a;
    }

    public gk0.h l() {
        return new gk0.h(this.f90848f);
    }

    public gk0.h m() {
        return new gk0.h(this.f90849g);
    }

    public gk0.a n() {
        return new gk0.a(this.f90847e);
    }

    private c(q qVar) {
        this.f90843a = ((org.bouncycastle.asn1.j) qVar.q(0)).q().intValue();
        this.f90844b = ((org.bouncycastle.asn1.j) qVar.q(1)).q().intValue();
        this.f90845c = ((org.bouncycastle.asn1.n) qVar.q(2)).p();
        this.f90846d = ((org.bouncycastle.asn1.n) qVar.q(3)).p();
        this.f90848f = ((org.bouncycastle.asn1.n) qVar.q(4)).p();
        this.f90849g = ((org.bouncycastle.asn1.n) qVar.q(5)).p();
        this.f90847e = ((org.bouncycastle.asn1.n) qVar.q(6)).p();
    }
}
