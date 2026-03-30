package com.tplink.hellotp.features.devicesettings.common.remotecontrol;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.SetAliasRequest;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceRequest;

/* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.common.remotecontrol.b> implements com.tplink.hellotp.features.devicesettings.common.remotecontrol.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16921d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f16922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f16923c;

    /* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16924d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f16924d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            c.this.M8(this.f16924d, iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f16921d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16921d, "Could not get bind information");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (td0.c.q(iOTResponse) || !c.this.C8()) {
                return;
            }
            c.this.B8().p5();
        }
    }

    /* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
    class d extends com.tplink.hellotp.util.c {
        d(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e(c.f16921d, "change name succeed");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f16921d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16921d, "change name failed");
        }
    }

    public c(zd0.a aVar, AppManager appManager) {
        this.f16922b = aVar;
        this.f16923c = appManager;
    }

    private void L8(DeviceContext deviceContext, ResponseHandler responseHandler) {
        UnbindDeviceRequest unbindDeviceRequest = new UnbindDeviceRequest();
        unbindDeviceRequest.setDeviceId(deviceContext.getDeviceId());
        unbindDeviceRequest.setEmail(this.f16922b.E());
        if (!TextUtils.isEmpty(deviceContext.getAppServerUrl())) {
            unbindDeviceRequest.setAppServerUrl(deviceContext.getAppServerUrl());
        }
        AppServerFactory.getInstance().invoke(IOTRequest.builder().withUserContext((UserContextImpl) td0.c.o(this.f16922b)).withRequest(unbindDeviceRequest).build(), responseHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8(DeviceContext deviceContext, IOTResponse iOTResponse) {
        if (iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetCloudInfoResponse)) {
            if (C8()) {
                B8().p5();
                return;
            }
            return;
        }
        S8(deviceContext, (GetCloudInfoResponse) iOTResponse.getData());
        String strE = this.f16922b.E();
        if (N8() && org.apache.commons.lang.b.d(deviceContext.isBoundToCloud()) && mb.a.f(deviceContext, strE) && C8()) {
            B8().Wb(true);
            return;
        }
        if (N8() && !org.apache.commons.lang.b.d(deviceContext.isBoundToCloud()) && C8()) {
            B8().Wb(false);
        } else if (C8()) {
            B8().p5();
        }
    }

    private boolean N8() {
        return this.f16922b.c0() && this.f16922b.k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O8(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -30) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P8(DeviceContext deviceContext, @NonNull AndroidResponseHandler androidResponseHandler) {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f16922b, deviceContext), new GetCloudInfoRequest());
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            if (abstractSmartDevice != null) {
                abstractSmartDevice.invoke(iOTRequestL, androidResponseHandler);
                return;
            }
            r.b(f16921d, "Could not resolve device");
            if (C8()) {
                B8().p5();
            }
        } catch (UnknownDeviceException e11) {
            r.b(f16921d, Log.getStackTraceString(e11));
            if (C8()) {
                B8().p5();
            }
        } catch (InvalidRequestException e12) {
            r.b(f16921d, Log.getStackTraceString(e12));
            if (C8()) {
                B8().p5();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8(DeviceContext deviceContext) {
        SetAliasRequest setAliasRequest = new SetAliasRequest();
        setAliasRequest.setAlias(deviceContext.getDeviceAlias());
        setAliasRequest.setDeviceId(deviceContext.getDeviceId());
        if (!TextUtils.isEmpty(deviceContext.getAppServerUrl())) {
            setAliasRequest.setAppServerUrl(deviceContext.getAppServerUrl());
        }
        AppServerFactory.getInstance().invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f16922b)).withRequest(setAliasRequest).build(), new d(new b.C0358b().g(deviceContext).j(td0.c.o(this.f16922b)).i(Boolean.TRUE).f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R8(DeviceContext deviceContext, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSmartDevice.bindCloud).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_settings").g(AnalyticsUtil.a(deviceContext)).h());
    }

    private void S8(DeviceContext deviceContext, GetCloudInfoResponse getCloudInfoResponse) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
        deviceContextImpl.setIsBoundToCloud(getCloudInfoResponse.getIsBinded());
        deviceContextImpl.setBoundEmail(getCloudInfoResponse.getUsername());
        deviceContextImpl.setDeviceServer(getCloudInfoResponse.getServer());
        deviceContextImpl.setCloudStatus(Integer.valueOf(org.apache.commons.lang.b.d(getCloudInfoResponse.getIsCloudConnectionActive()) ? 1 : 0));
        deviceContextImpl.setIsRemote(Boolean.valueOf(N8() && org.apache.commons.lang.b.d(deviceContext.isBoundToCloud()) && mb.a.f(deviceContext, this.f16922b.E())));
        this.f16923c.i0(deviceContextImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T8(DeviceContext deviceContext, boolean z11, String str) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
        deviceContextImpl.setIsBoundToCloud(Boolean.valueOf(z11));
        deviceContextImpl.setBoundEmail(str);
        this.f16923c.i0(deviceContextImpl);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.a
    public void L6(DeviceContext deviceContext) {
        com.tplink.hellotp.util.b bVarF = new b.C0358b().g(deviceContext).j(td0.c.o(this.f16922b)).i(Boolean.TRUE).f();
        L8(deviceContext, new C0292c(bVarF, deviceContext, bVarF));
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.a
    public void c4(DeviceContext deviceContext) {
        P8(deviceContext, new a(new b.C0358b().g(deviceContext).j(td0.c.o(this.f16922b)).i(Boolean.TRUE).f(), deviceContext));
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.a
    public void n7(DeviceContext deviceContext) {
        IOTContext iOTContextI = td0.c.i(this.f16922b, deviceContext);
        BindCloudRequest bindCloudRequest = new BindCloudRequest();
        bindCloudRequest.setUsername(this.f16922b.E());
        bindCloudRequest.setPassword(this.f16922b.P());
        IOTRequest iOTRequestL = td0.c.l(iOTContextI, bindCloudRequest);
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            if (abstractSmartDevice != null) {
                abstractSmartDevice.invoke(iOTRequestL, new b(new b.C0358b().g(deviceContext).j(td0.c.o(this.f16922b)).i(Boolean.TRUE).f(), deviceContext, iOTContextI));
                return;
            }
            r.b(f16921d, "Could not resolve device");
            if (C8()) {
                B8().p5();
            }
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f16921d, Log.getStackTraceString(e11));
            if (C8()) {
                B8().p5();
            }
        }
    }

    /* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IOTContext f16927e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, IOTContext iOTContext) {
            super(bVar);
            this.f16926d = deviceContext;
            this.f16927e = iOTContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            c cVar = c.this;
            cVar.T8(this.f16926d, true, cVar.f16922b.E());
            c.this.Q8(this.f16926d);
            c.this.P8(this.f16926d, new a(new b.C0358b().g(this.f16927e.getDeviceContext()).j(this.f16927e.getUserContext()).i(Boolean.TRUE).f()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f16921d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16921d, "bind fail");
            if (c.this.C8()) {
                c.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (td0.c.q(iOTResponse) || !c.this.C8()) {
                return;
            }
            if (c.this.O8(iOTResponse)) {
                c.this.B8().p5();
            } else {
                c.this.B8().Wb(false);
            }
        }

        /* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
        class a extends com.tplink.hellotp.util.c {
            a(com.tplink.hellotp.util.b bVar) {
                super(bVar);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                super.d(iOTResponse);
                b bVar = b.this;
                c.this.M8(bVar.f16926d, iOTResponse);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                super.f(iOTResponse);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse iOTResponse) {
                b bVar = b.this;
                c.this.R8(bVar.f16926d, iOTResponse);
                if (td0.c.q(iOTResponse) || !c.this.C8()) {
                    return;
                }
                c.this.B8().Wb(true);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.common.remotecontrol.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
    class C0292c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16930d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.util.b f16931e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0292c(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, com.tplink.hellotp.util.b bVar2) {
            super(bVar);
            this.f16930d = deviceContext;
            this.f16931e = bVar2;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            ((DeviceContextImpl) this.f16930d).setIsRemote(Boolean.FALSE);
            c.this.T8(this.f16930d, false, "");
            c.this.P8(this.f16930d, new a(this.f16931e));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f16921d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16921d, "unbind fail");
            if (c.this.C8()) {
                c.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (td0.c.q(iOTResponse) || !c.this.C8()) {
                return;
            }
            c.this.B8().Wb(true);
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.common.remotecontrol.c$c$a */
        /* JADX INFO: compiled from: RemoteControlComponentPresenter.java */
        class a extends com.tplink.hellotp.util.c {
            a(com.tplink.hellotp.util.b bVar) {
                super(bVar);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                super.d(iOTResponse);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                super.f(iOTResponse);
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse iOTResponse) {
                if (c.this.C8()) {
                    if (org.apache.commons.lang.b.d(C0292c.this.f16930d.isLocal())) {
                        c.this.B8().Wb(false);
                    } else {
                        c.this.B8().p5();
                    }
                }
            }

            @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
            }
        }
    }
}
