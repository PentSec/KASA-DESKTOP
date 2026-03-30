package com.tplinkra.network.transport.http;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public class AsyncHttpClient extends HttpClient {
    protected static SDKLogger I = SDKLogger.v(AsyncHttpClient.class);
    protected ResponseHandler H;

    @Override // com.tplinkra.network.transport.http.HttpClient, java.util.concurrent.Callable
    /* JADX INFO: renamed from: c */
    public HttpResponse call() {
        HttpResponse httpResponseK = k();
        ResponseHandler responseHandler = this.H;
        if (responseHandler != null) {
            responseHandler.handle(httpResponseK);
        }
        return httpResponseK;
    }
}
