package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateVerifier;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes7.dex */
public final class OpenSslCertificateException extends CertificateException {
    private static final long serialVersionUID = 5542675253797129798L;
    private final int errorCode;

    public OpenSslCertificateException(int i11) {
        this((String) null, i11);
    }

    private static int checkErrorCode(int i11) {
        if (!OpenSsl.isAvailable() || CertificateVerifier.isValid(i11)) {
            return i11;
        }
        throw new IllegalArgumentException("errorCode '" + i11 + "' invalid, see https://www.openssl.org/docs/man1.0.2/apps/verify.html.");
    }

    public int errorCode() {
        return this.errorCode;
    }

    public OpenSslCertificateException(String str, int i11) {
        super(str);
        this.errorCode = checkErrorCode(i11);
    }

    public OpenSslCertificateException(String str, Throwable th2, int i11) {
        super(str, th2);
        this.errorCode = checkErrorCode(i11);
    }

    public OpenSslCertificateException(Throwable th2, int i11) {
        this(null, th2, i11);
    }
}
