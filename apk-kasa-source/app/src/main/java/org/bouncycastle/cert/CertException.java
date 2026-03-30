package org.bouncycastle.cert;

/* JADX INFO: loaded from: classes8.dex */
public class CertException extends Exception {
    private Throwable cause;

    public CertException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public CertException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
