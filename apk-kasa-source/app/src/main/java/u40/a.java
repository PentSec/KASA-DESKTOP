package u40;

import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.crypto.tls.q0;
import org.bouncycastle.crypto.tls.r0;
import org.bouncycastle.crypto.tls.v;

/* JADX INFO: compiled from: TPPSKTlsClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends v {
    a(v40.b tlsPSKBean) {
        super(new e(tlsPSKBean));
    }

    @Override // org.bouncycastle.crypto.tls.b, org.bouncycastle.crypto.tls.i0
    public Hashtable l() throws IOException {
        Hashtable hashtableD = r0.d(super.l());
        int[] iArr = {18};
        this.f85052d = iArr;
        q0.a(hashtableD, iArr);
        return hashtableD;
    }
}
