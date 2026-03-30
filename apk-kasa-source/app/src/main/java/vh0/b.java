package vh0;

import org.bouncycastle.asn1.l0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends l0 {
    public b(l0 l0Var) {
        super(l0Var.p(), l0Var.r());
    }

    @Override // org.bouncycastle.asn1.b
    public String toString() {
        return "NetscapeCertType: 0x" + Integer.toHexString(this.f84862a[0] & 255);
    }
}
