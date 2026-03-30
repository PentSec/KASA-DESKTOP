package com.tplinkra.network.transport.udp;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public class AsyncUDPClient extends UDPClient {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final SDKLogger f73448i = SDKLogger.v(AsyncUDPClient.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ResponseHandler f73449g;

    @Override // com.tplinkra.network.transport.udp.UDPClient, java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UDPResponse call() {
        UDPResponse uDPResponseB = b();
        ResponseHandler responseHandler = this.f73449g;
        if (responseHandler != null) {
            responseHandler.handle(uDPResponseB);
        }
        return uDPResponseB;
    }
}
