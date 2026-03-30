package vi0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class p extends org.bouncycastle.crypto.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f91608c;

    public p(n nVar, SecureRandom secureRandom) {
        super(secureRandom, nVar.e().bitLength());
        this.f91608c = nVar;
    }

    public n b() {
        return this.f91608c;
    }
}
