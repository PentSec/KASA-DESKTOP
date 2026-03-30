package org.bouncycastle.cert.dane;

/* JADX INFO: loaded from: classes8.dex */
public class DANEException extends Exception {
    private Throwable cause;

    public DANEException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public DANEException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
