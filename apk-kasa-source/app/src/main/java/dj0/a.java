package dj0;

import java.security.Provider;
import java.security.Security;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes8.dex */
public class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Provider f74774b;

    public a() {
        super(e());
    }

    private static synchronized Provider e() {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) != null) {
            return Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        }
        if (f74774b != null) {
            return f74774b;
        }
        f74774b = new BouncyCastleProvider();
        return f74774b;
    }
}
