package com.tplink.hellotp.features.device.devicedeleter;

import android.util.Log;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.AbstractRouter;
import com.tplinkra.iot.devices.router.impl.RemoveIOTDeviceRequest;

/* JADX INFO: compiled from: ZDeviceDeleter.java */
/* JADX INFO: loaded from: classes3.dex */
class g implements c<DeviceContext> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f14914c = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f14915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14916b;

    /* JADX INFO: compiled from: ZDeviceDeleter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14918d;

        a(DeviceContext deviceContext, d.a aVar) {
            this.f14917c = deviceContext;
            this.f14918d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(g.f14914c, "onComplete remove IOT device " + this.f14917c.getDeviceAlias());
            g.this.f14915a.a(this.f14917c, this.f14918d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(g.f14914c, Log.getStackTraceString(iOTResponse.getException()));
            d.a aVar = this.f14918d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14917c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(g.f14914c, "onFailed remove IOT device " + this.f14917c.getDeviceAlias());
            d.a aVar = this.f14918d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14917c);
            }
        }
    }

    g(b bVar, zd0.a aVar) {
        this.f14915a = bVar;
        this.f14916b = aVar;
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void delete(DeviceContext deviceContext) {
        a(deviceContext, null);
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void a(DeviceContext deviceContext, d.a aVar) {
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        try {
            AbstractRouter abstractRouter = (AbstractRouter) DeviceFactory.resolve(parentDeviceContext.getDeviceType(), parentDeviceContext.getModel());
            IOTContext iOTContextI = td0.c.i(this.f14916b, parentDeviceContext);
            RemoveIOTDeviceRequest removeIOTDeviceRequest = new RemoveIOTDeviceRequest();
            removeIOTDeviceRequest.setDeviceUid(deviceContext.getDeviceId());
            abstractRouter.invoke(new IOTRequest(iOTContextI, removeIOTDeviceRequest), new a(deviceContext, aVar));
        } catch (ClassCastException e11) {
            r.b(f14914c, Log.getStackTraceString(e11));
        }
    }
}
