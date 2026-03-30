package com.tplinkra.network.response.handlers;

import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.network.transport.http.HttpResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpResponseHandler implements ResponseHandler {
    public abstract void a(Exception exc);

    public abstract void b(int i11, String str);

    public abstract void c(String str);

    @Override // com.tplinkra.network.response.ResponseHandler
    public final void handle(Object... objArr) {
        HttpResponse httpResponse = (HttpResponse) objArr[0];
        if (httpResponse.getException() != null) {
            a(httpResponse.getException());
        } else if (httpResponse.getResponseCode() == 200) {
            c(httpResponse.getData());
        } else {
            b(httpResponse.getResponseCode(), httpResponse.getData());
        }
    }
}
