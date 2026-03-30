package yh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.l;

/* JADX INFO: loaded from: classes8.dex */
public class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f93381a;

    private b(f fVar) {
        this.f93381a = fVar;
    }

    public static b g(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f.o(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f93381a;
    }
}
