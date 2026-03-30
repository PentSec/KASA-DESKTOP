package ki0;

import org.bouncycastle.asn1.ASN1Encodable;

/* JADX INFO: loaded from: classes8.dex */
public class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ASN1Encodable f80849a;

    public a(ii0.b bVar) {
        this.f80849a = bVar.h();
    }

    public Object clone() {
        return new a(ii0.b.g(this.f80849a));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return this.f80849a.equals(((a) obj).f80849a);
        }
        return false;
    }

    public int hashCode() {
        return this.f80849a.hashCode();
    }
}
