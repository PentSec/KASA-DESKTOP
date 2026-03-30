package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: classes8.dex */
public class TlsFatalAlert extends TlsException {
    protected short alertDescription;

    public TlsFatalAlert(short s11) {
        this(s11, null);
    }

    public short getAlertDescription() {
        return this.alertDescription;
    }

    public TlsFatalAlert(short s11, Throwable th2) {
        super(f.b(s11), th2);
        this.alertDescription = s11;
    }
}
