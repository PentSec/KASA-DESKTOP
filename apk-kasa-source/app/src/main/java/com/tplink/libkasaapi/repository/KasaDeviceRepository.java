package com.tplink.libkasaapi.repository;

import com.tplink.libkasaapi.base.KasaDeviceBaseRepository;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iotclient.CloudClient;
import jf0.a;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class KasaDeviceRepository extends KasaDeviceBaseRepository {
    public KasaDeviceRepository(KasaDeviceContext kasaDeviceContext) {
        super(kasaDeviceContext);
    }

    @Override // com.tplink.libkasaapi.base.KasaDeviceBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        super.onCleared();
    }

    public void s(Request request, AndroidResponseHandler androidResponseHandler) {
        this.f65690a.h(request, androidResponseHandler);
    }

    public q<IOTResponse> t(Request request) {
        return this.f65690a.f(request).R0(a.c());
    }

    public q<IOTResponse> u(CloudClient cloudClient, Request request) {
        return this.f65690a.j(cloudClient, request).R0(a.c());
    }

    public q<IOTResponse> v(String str, Request request) {
        return this.f65690a.g(str, request).R0(a.c());
    }
}
