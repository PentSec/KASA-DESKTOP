package com.tplink.hellotp.features.kasacare;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.kasacare.v2.impl.RetrieveDeviceSubscriptionRequest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DeviceKasaCareInfoLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f17797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m8.c f17798b;

    public a(zd0.a aVar, m8.c cVar) {
        this.f17797a = aVar;
        this.f17798b = cVar;
    }

    private IOTRequest a(DeviceContext deviceContext) {
        RetrieveDeviceSubscriptionRequest retrieveDeviceSubscriptionRequest = new RetrieveDeviceSubscriptionRequest();
        retrieveDeviceSubscriptionRequest.setDeviceId(deviceContext.getDeviceId());
        return IOTRequest.builder().withRequest(retrieveDeviceSubscriptionRequest).withUserContext(td0.c.o(this.f17797a)).build();
    }

    @Nullable
    @WorkerThread
    private IOTResponse b(DeviceContext deviceContext) {
        return ClientFactory.getKasaCareClient().invoke(a(deviceContext));
    }

    public void c(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        ClientFactory.getKasaCareClient().invoke(a(deviceContext), androidResponseHandler);
    }

    @WorkerThread
    public List<Pair<DeviceContext, IOTResponse>> d() {
        ArrayList arrayList = new ArrayList();
        for (DeviceContext deviceContext : i.a(this.f17798b)) {
            IOTResponse iOTResponseB = b(deviceContext);
            if (iOTResponseB != null) {
                arrayList.add(new Pair(deviceContext, iOTResponseB));
            }
        }
        return arrayList;
    }
}
