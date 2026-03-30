package vi0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class i0 implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SecureRandom f91573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.crypto.e f91574b;

    public i0(org.bouncycastle.crypto.e eVar, SecureRandom secureRandom) {
        this.f91573a = secureRandom;
        this.f91574b = eVar;
    }

    public org.bouncycastle.crypto.e a() {
        return this.f91574b;
    }

    public SecureRandom b() {
        return this.f91573a;
    }
}
