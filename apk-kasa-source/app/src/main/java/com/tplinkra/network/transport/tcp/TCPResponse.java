package com.tplinkra.network.transport.tcp;

/* JADX INFO: loaded from: classes7.dex */
public class TCPResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Exception f73444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f73445b;

    public TCPResponse(Exception exc, byte[] bArr) {
        this.f73444a = exc;
        this.f73445b = bArr;
    }

    public byte[] getData() {
        return this.f73445b;
    }

    public Exception getException() {
        return this.f73444a;
    }

    public void setData(byte[] bArr) {
        this.f73445b = bArr;
    }

    public void setException(Exception exc) {
        this.f73444a = exc;
    }
}
