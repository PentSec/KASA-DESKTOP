package org.bouncycastle.crypto.tls;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
class k0 extends c implements j0 {
    k0(SecureRandom secureRandom, z zVar) {
        super(secureRandom, zVar);
    }

    @Override // org.bouncycastle.crypto.tls.n0
    public boolean isServer() {
        return false;
    }
}
