package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public class CryptoException extends Exception {
    private Throwable cause;

    public CryptoException() {
    }

    public CryptoException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public CryptoException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
