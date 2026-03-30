package vi0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class c extends org.bouncycastle.crypto.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f91548c;

    public c(SecureRandom secureRandom, e eVar) {
        super(secureRandom, c(eVar));
        this.f91548c = eVar;
    }

    static int c(e eVar) {
        return eVar.d() != 0 ? eVar.d() : eVar.f().bitLength();
    }

    public e b() {
        return this.f91548c;
    }
}
