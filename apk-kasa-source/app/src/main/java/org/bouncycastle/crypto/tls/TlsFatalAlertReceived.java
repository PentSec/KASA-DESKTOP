package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: classes8.dex */
public class TlsFatalAlertReceived extends TlsException {
    protected short alertDescription;

    public TlsFatalAlertReceived(short s11) {
        super(f.b(s11), null);
        this.alertDescription = s11;
    }

    public short getAlertDescription() {
        return this.alertDescription;
    }
}
