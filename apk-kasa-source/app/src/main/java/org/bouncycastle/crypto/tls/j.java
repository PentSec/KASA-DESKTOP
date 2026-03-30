package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected short f85153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f85154b;

    public j(short s11, Object obj) {
        if (!a(s11, obj)) {
            throw new IllegalArgumentException("'response' is not an instance of the correct type");
        }
        this.f85153a = s11;
        this.f85154b = obj;
    }

    protected static boolean a(short s11, Object obj) {
        if (s11 == 1) {
            return obj instanceof yh0.a;
        }
        throw new IllegalArgumentException("'statusType' is an unsupported CertificateStatusType");
    }

    public static j b(InputStream inputStream) throws IOException {
        short sH0 = i1.h0(inputStream);
        if (sH0 == 1) {
            return new j(sH0, yh0.a.g(i1.W(i1.Z(inputStream))));
        }
        throw new TlsFatalAlert((short) 50);
    }
}
