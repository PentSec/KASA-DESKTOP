package org.bouncycastle.openssl;

/* JADX INFO: loaded from: classes8.dex */
public class EncryptionException extends PEMException {
    private Throwable cause;

    public EncryptionException(String str) {
        super(str);
    }

    @Override // org.bouncycastle.openssl.PEMException, java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public EncryptionException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
