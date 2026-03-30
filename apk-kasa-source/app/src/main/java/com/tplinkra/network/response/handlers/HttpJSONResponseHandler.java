package com.tplinkra.network.response.handlers;

import com.google.gson.e;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.network.transport.http.HttpResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpJSONResponseHandler implements ResponseHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73364a;

    public abstract void a(String str, Exception exc);

    public abstract void c(String str, j jVar);

    public abstract void e(String str, j jVar);

    public String getRequestId() {
        return this.f73364a;
    }

    @Override // com.tplinkra.network.response.ResponseHandler
    public void handle(Object... objArr) {
        HttpResponse httpResponse = (HttpResponse) objArr[0];
        if (httpResponse.getException() != null) {
            a(getRequestId(), httpResponse.getException());
            return;
        }
        String data = httpResponse.getData();
        if (httpResponse.getResponseCode() == 200) {
            if (data != null && data.startsWith("{")) {
                e(getRequestId(), Utils.s0(data));
                return;
            } else if (data == null || !data.startsWith("[")) {
                e(getRequestId(), null);
                return;
            } else {
                d(getRequestId(), Utils.r0(data));
                return;
            }
        }
        if (data != null && data.startsWith("{")) {
            c(getRequestId(), Utils.s0(data));
        } else if (data == null || !data.startsWith("[")) {
            c(getRequestId(), null);
        } else {
            b(getRequestId(), Utils.r0(data));
        }
    }

    public void setRequestId(String str) {
        this.f73364a = str;
    }

    public void b(String str, e eVar) {
    }

    public void d(String str, e eVar) {
    }
}
