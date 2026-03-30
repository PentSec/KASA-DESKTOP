package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TPDeviceResponseHandler implements ResponseHandler {
    public abstract void a(TPDeviceResponse tPDeviceResponse);

    @Override // com.tplinkra.network.response.ResponseHandler
    public void handle(Object... objArr) {
        a((TPDeviceResponse) objArr[0]);
    }
}
