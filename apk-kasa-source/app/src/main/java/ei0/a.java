package ei0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f75212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75215d;

    private a(q qVar) {
        this.f75212a = j.n(qVar.q(0)).p().intValue();
        if (qVar.q(1) instanceof j) {
            this.f75213b = ((j) qVar.q(1)).p().intValue();
        } else {
            if (!(qVar.q(1) instanceof q)) {
                throw new IllegalArgumentException("object parse error");
            }
            q qVarN = q.n(qVar.q(1));
            this.f75213b = j.n(qVarN.q(0)).p().intValue();
            this.f75214c = j.n(qVarN.q(1)).p().intValue();
            this.f75215d = j.n(qVarN.q(2)).p().intValue();
        }
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new j(this.f75212a));
        if (this.f75214c == 0) {
            eVar.a(new j(this.f75213b));
        } else {
            org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
            eVar2.a(new j(this.f75213b));
            eVar2.a(new j(this.f75214c));
            eVar2.a(new j(this.f75215d));
            eVar.a(new z0(eVar2));
        }
        return new z0(eVar);
    }

    public int h() {
        return this.f75213b;
    }

    public int i() {
        return this.f75214c;
    }

    public int j() {
        return this.f75215d;
    }

    public int k() {
        return this.f75212a;
    }
}
