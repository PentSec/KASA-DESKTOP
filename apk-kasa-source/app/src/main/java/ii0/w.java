package ii0;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class w extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f78544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l0 f78545b;

    public w(a aVar, ASN1Encodable aSN1Encodable) throws IOException {
        this.f78545b = new l0(aSN1Encodable);
        this.f78544a = aVar;
    }

    public static w i(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78544a);
        eVar.a(this.f78545b);
        return new z0(eVar);
    }

    public a g() {
        return this.f78544a;
    }

    public a h() {
        return this.f78544a;
    }

    public l0 j() {
        return this.f78545b;
    }

    public ASN1Primitive k() throws IOException {
        return ASN1Primitive.j(this.f78545b.q());
    }

    public w(a aVar, byte[] bArr) {
        this.f78545b = new l0(bArr);
        this.f78544a = aVar;
    }

    public w(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() == 2) {
            Enumeration enumerationR = qVar.r();
            this.f78544a = a.h(enumerationR.nextElement());
            this.f78545b = l0.t(enumerationR.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }
}
