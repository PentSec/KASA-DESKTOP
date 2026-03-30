package u40;

import org.bouncycastle.crypto.tls.z0;

/* JADX INFO: compiled from: TPTlsPSKIdentity.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f90618b;

    e(v40.b tlsPSKBean) {
        if (tlsPSKBean != null) {
            this.f90617a = tlsPSKBean.a();
            this.f90618b = tlsPSKBean.b();
        }
    }

    @Override // org.bouncycastle.crypto.tls.z0
    public byte[] a() {
        String str = this.f90617a;
        return str == null ? new byte[0] : str.getBytes();
    }

    @Override // org.bouncycastle.crypto.tls.z0
    public byte[] d() {
        String str = this.f90618b;
        return str == null ? new byte[0] : str.getBytes();
    }

    @Override // org.bouncycastle.crypto.tls.z0
    public void c(byte[] psk_identity_hint) {
    }

    @Override // org.bouncycastle.crypto.tls.z0
    public void b() {
    }
}
