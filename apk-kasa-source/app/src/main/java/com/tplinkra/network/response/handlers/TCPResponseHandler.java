package com.tplinkra.network.response.handlers;

import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.network.transport.tcp.TCPResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TCPResponseHandler implements ResponseHandler {
    public abstract void a(byte[] bArr);

    public abstract void b(Exception exc);

    @Override // com.tplinkra.network.response.ResponseHandler
    public final void handle(Object... objArr) {
        TCPResponse tCPResponse = (TCPResponse) objArr[0];
        if (tCPResponse.getException() != null) {
            b(tCPResponse.getException());
        } else {
            a(tCPResponse.getData());
        }
    }
}
