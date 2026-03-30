package org.bouncycastle.pkcs;

/* JADX INFO: loaded from: classes8.dex */
public class PKCSException extends Exception {
    private Throwable cause;

    public PKCSException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public PKCSException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
