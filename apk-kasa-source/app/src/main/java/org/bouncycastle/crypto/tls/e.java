package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements c1 {
    @Override // org.bouncycastle.crypto.tls.c1
    public void d(boolean z11) throws IOException {
        if (!z11) {
            throw new TlsFatalAlert((short) 40);
        }
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public boolean y() {
        return false;
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public boolean z() {
        return false;
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public void x() throws IOException {
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public void v(short s11, short s12) {
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public void e(short s11, short s12, String str, Throwable th2) {
    }
}
