package com.tplink.hellotp.features.device.devicedeleter;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceRequest;

/* JADX INFO: compiled from: OldDeviceDeleter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements c<DeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14905a = f.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f14906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tplink.hellotp.features.device.devicedeleter.b f14907c;

    /* JADX INFO: compiled from: OldDeviceDeleter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14912d;

        b(DeviceContext deviceContext, d.a aVar) {
            this.f14911c = deviceContext;
            this.f14912d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f14911c;
            Boolean bool = Boolean.FALSE;
            deviceContextImpl.setIsRemote(bool);
            deviceContextImpl.setIsBoundToCloud(bool);
            f.this.i(this.f14911c, this.f14912d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.b(f.this.f14905a, Log.getStackTraceString(iOTResponse.getException()));
            }
            if (iOTResponse != null && mb.a.h(iOTResponse.getErrorCode())) {
                f.this.i(this.f14911c, this.f14912d);
                return;
            }
            d.a aVar = this.f14912d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14911c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(f.this.f14905a, iOTResponse.getMsg());
            }
            if (iOTResponse != null && mb.a.h(iOTResponse.getErrorCode())) {
                f.this.i(this.f14911c, this.f14912d);
                return;
            }
            d.a aVar = this.f14912d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14911c);
            }
        }
    }

    public f(com.tplink.hellotp.features.device.devicedeleter.b bVar, zd0.a aVar) {
        this.f14906b = aVar;
        this.f14907c = bVar;
    }

    private void f(DeviceContext deviceContext, ResponseHandler responseHandler) {
        UnbindDeviceRequest unbindDeviceRequest = new UnbindDeviceRequest();
        unbindDeviceRequest.setDeviceId(deviceContext.getDeviceId());
        unbindDeviceRequest.setEmail(this.f14906b.E());
        if (!TextUtils.isEmpty(deviceContext.getAppServerUrl())) {
            unbindDeviceRequest.setAppServerUrl(deviceContext.getAppServerUrl());
        }
        AppServerFactory.getInstance().invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f14906b)).withRequest(unbindDeviceRequest).build(), responseHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(DeviceContext deviceContext, d.a aVar) {
        this.f14907c.a(deviceContext, aVar);
    }

    private void j(DeviceContext deviceContext, d.a aVar) {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setDelay(0);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion())).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f14906b), deviceContext), resetRequest), new a(new b.C0358b().j(td0.c.o(this.f14906b)).g(deviceContext).i(Boolean.FALSE).f(), deviceContext, aVar));
        } catch (UnknownDeviceException e11) {
            r.b(this.f14905a, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(DeviceContext deviceContext, d.a aVar) {
        f(deviceContext, new b(deviceContext, aVar));
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void delete(DeviceContext deviceContext) {
        a(deviceContext, null);
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void a(DeviceContext deviceContext, d.a aVar) {
        j(deviceContext, aVar);
    }

    /* JADX INFO: compiled from: OldDeviceDeleter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d.a f14909e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, d.a aVar) {
            super(bVar);
            this.f14908d = deviceContext;
            this.f14909e = aVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (f.this.f14906b.c0()) {
                f.this.k(this.f14908d, this.f14909e);
            } else {
                f.this.i(this.f14908d, this.f14909e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
        }
    }
}
