package com.tplinkra.network.transport.tcp;

import com.tplinkra.network.response.ResponseHandler;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class AsyncTCPClient extends TCPClient<Socket> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ResponseHandler f73432k;

    @Override // com.tplinkra.network.transport.tcp.TCPClient, java.util.concurrent.Callable
    /* JADX INFO: renamed from: a */
    public TCPResponse call() throws Throwable {
        TCPResponse tCPResponseB = b();
        ResponseHandler responseHandler = this.f73432k;
        if (responseHandler != null) {
            responseHandler.handle(tCPResponseB);
        }
        return tCPResponseB;
    }

    public ResponseHandler getResponseHandler() {
        return this.f73432k;
    }

    public void setResponseHandler(ResponseHandler responseHandler) {
        this.f73432k = responseHandler;
    }
}
