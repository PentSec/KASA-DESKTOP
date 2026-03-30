package com.tplink.hellotp.features.device.devicedeleter;

import android.text.TextUtils;
import android.util.Log;
import bb.j;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.device.impl.UnBindDeviceRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceRequest;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: GeneralDeviceDeleter.java */
/* JADX INFO: loaded from: classes3.dex */
class e implements com.tplink.hellotp.features.device.devicedeleter.c<DeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14890a = e.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.tplink.hellotp.features.device.devicedeleter.b f14892c;

    /* JADX INFO: compiled from: GeneralDeviceDeleter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14894d;

        a(DeviceContext deviceContext, d.a aVar) {
            this.f14893c = deviceContext;
            this.f14894d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || !(iOTResponse.getData() instanceof GetCloudInfoResponse)) {
                return;
            }
            e.this.u(this.f14893c, iOTResponse);
            e.this.r(this.f14893c, this.f14894d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.b(e.this.f14890a, Log.getStackTraceString(iOTResponse.getException()));
            }
            e.this.r(this.f14893c, this.f14894d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(e.this.f14890a, iOTResponse.getMsg());
            }
            e.this.r(this.f14893c, this.f14894d);
        }
    }

    /* JADX INFO: compiled from: GeneralDeviceDeleter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14897d;

        b(DeviceContext deviceContext, d.a aVar) {
            this.f14896c = deviceContext;
            this.f14897d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            e.this.t(this.f14896c, this.f14897d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            e.this.t(this.f14896c, this.f14897d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            e.this.t(this.f14896c, this.f14897d);
        }
    }

    /* JADX INFO: compiled from: GeneralDeviceDeleter.java */
    class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14900d;

        c(DeviceContext deviceContext, d.a aVar) {
            this.f14899c = deviceContext;
            this.f14900d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f14899c;
            Boolean bool = Boolean.FALSE;
            deviceContextImpl.setIsRemote(bool);
            deviceContextImpl.setIsBoundToCloud(bool);
            e.this.l(this.f14899c, this.f14900d);
            if (this.f14899c != null) {
                j.d().b(this.f14899c.getDeviceId());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.b(e.this.f14890a, Log.getStackTraceString(iOTResponse.getException()));
            }
            if (iOTResponse != null && mb.a.h(iOTResponse.getErrorCode())) {
                e.this.l(this.f14899c, this.f14900d);
                return;
            }
            d.a aVar = this.f14900d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14899c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(e.this.f14890a, iOTResponse.getMsg());
            }
            if (iOTResponse != null && mb.a.h(iOTResponse.getErrorCode())) {
                e.this.l(this.f14899c, this.f14900d);
                return;
            }
            d.a aVar = this.f14900d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14899c);
            }
        }
    }

    /* JADX INFO: compiled from: GeneralDeviceDeleter.java */
    class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14903d;

        d(DeviceContext deviceContext, d.a aVar) {
            this.f14902c = deviceContext;
            this.f14903d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f14902c;
            Boolean bool = Boolean.FALSE;
            deviceContextImpl.setIsRemote(bool);
            deviceContextImpl.setIsBoundToCloud(bool);
            e.this.l(this.f14902c, this.f14903d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            d.a aVar;
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.b(e.this.f14890a, Log.getStackTraceString(iOTResponse.getException()));
            }
            if (!e.this.q(iOTResponse) || (aVar = this.f14903d) == null) {
                e.this.l(this.f14902c, this.f14903d);
            } else {
                aVar.jc(iOTResponse, this.f14902c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.b(e.this.f14890a, iOTResponse.getMsg());
            }
            e.this.l(this.f14902c, this.f14903d);
        }
    }

    e(com.tplink.hellotp.features.device.devicedeleter.b bVar, zd0.a aVar) {
        this.f14892c = bVar;
        this.f14891b = aVar;
    }

    private void h(DeviceContext deviceContext, ResponseHandler responseHandler) {
        UnbindDeviceRequest unbindDeviceRequest = new UnbindDeviceRequest();
        unbindDeviceRequest.setDeviceId(deviceContext.getDeviceId());
        unbindDeviceRequest.setEmail(this.f14891b.E());
        if (!TextUtils.isEmpty(deviceContext.getAppServerUrl())) {
            unbindDeviceRequest.setAppServerUrl(deviceContext.getAppServerUrl());
        }
        AppServerFactory.getInstance().invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f14891b)).withRequest(unbindDeviceRequest).build(), responseHandler);
    }

    private void k(DeviceContext deviceContext, d.a aVar) {
        com.tplink.hellotp.features.device.d dVar = new com.tplink.hellotp.features.device.d(deviceContext);
        if (DeviceFactory.isClassBChildDevice(deviceContext)) {
            m(deviceContext, aVar);
        } else if (dVar.a()) {
            n(deviceContext, aVar);
        } else {
            r(deviceContext, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(DeviceContext deviceContext, d.a aVar) {
        this.f14892c.a(deviceContext, aVar);
    }

    private void m(DeviceContext deviceContext, d.a aVar) {
        if (mb.a.g(deviceContext, this.f14891b.E())) {
            p(deviceContext, new d(deviceContext, aVar));
        } else {
            l(deviceContext, aVar);
        }
    }

    private void n(DeviceContext deviceContext, d.a aVar) {
        o(deviceContext, new a(deviceContext, aVar));
    }

    private void o(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        SmartDevice smartDeviceResolve;
        IOTRequest iOTRequest = new IOTRequest(ContextFactory.b(td0.c.o(this.f14891b), deviceContext), new GetCloudInfoRequest());
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(this.f14890a, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequest, androidResponseHandler);
        } else {
            androidResponseHandler.g(iOTRequest.clone(IOTResponseStatus.FAILED, new GetCloudInfoResponse()));
        }
    }

    private void p(DeviceContext deviceContext, ResponseHandler responseHandler) {
        UnBindDeviceRequest unBindDeviceRequest = new UnBindDeviceRequest();
        unBindDeviceRequest.setDevice((DeviceContextImpl) deviceContext);
        ClientFactory.getDeviceClient().invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f14891b)).withRequest(unBindDeviceRequest).withTimeout(15000).build(), responseHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getException() == null) {
            return false;
        }
        return (iOTResponse.getException() instanceof SocketTimeoutException) || (iOTResponse.getException() instanceof IOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(DeviceContext deviceContext, d.a aVar) {
        if (mb.a.o(deviceContext)) {
            s(deviceContext, new b(deviceContext, aVar));
        } else {
            t(deviceContext, aVar);
        }
    }

    private void s(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setDelay(0);
        if (td0.b.i0(deviceContext)) {
            resetRequest.setNoReboot(1);
        }
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion())).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f14891b), deviceContext), resetRequest), androidResponseHandler);
        } catch (UnknownDeviceException e11) {
            r.b(this.f14890a, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(DeviceContext deviceContext, d.a aVar) {
        if (TextUtils.isEmpty(deviceContext.getBoundEmail()) || mb.a.g(deviceContext, this.f14891b.E())) {
            h(deviceContext, new c(deviceContext, aVar));
        } else {
            l(deviceContext, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(DeviceContext deviceContext, IOTResponse iOTResponse) {
        GetCloudInfoResponse getCloudInfoResponse = (GetCloudInfoResponse) iOTResponse.getData();
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
        deviceContextImpl.setBoundEmail(getCloudInfoResponse.getUsername());
        deviceContextImpl.setDeviceServer(getCloudInfoResponse.getServer());
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void delete(DeviceContext deviceContext) {
        a(deviceContext, null);
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(DeviceContext deviceContext, d.a aVar) {
        DeviceContext deviceContextI = td0.b.i(deviceContext);
        if (deviceContextI != null && !td0.b.z(deviceContext)) {
            deviceContext = deviceContextI;
        }
        if (!this.f14891b.c0()) {
            l(deviceContext, aVar);
        } else if (org.apache.commons.lang.b.d(deviceContext.isBoundToCloud())) {
            k(deviceContext, aVar);
        } else {
            l(deviceContext, aVar);
        }
    }
}
