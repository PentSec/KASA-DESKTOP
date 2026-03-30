package ve;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.discovery.DeviceList;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.SetAliasRequest;

/* JADX INFO: compiled from: DeviceSettingSetNamePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements ve.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f91392e = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f91393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f91394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppManager f91395d;

    /* JADX INFO: compiled from: DeviceSettingSetNamePresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f91396d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, String str) {
            super(bVar);
            this.f91396d = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().j();
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) ((DeviceList) d.this.f91395d.getSavedDevices()).getByDeviceId(d.this.f91393b.getDeviceId());
                if (deviceContextImpl != null) {
                    deviceContextImpl.setDeviceAlias(this.f91396d);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f91392e, Log.getStackTraceString(iOTResponse.getException()));
            d.this.I8(this.f91396d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f91392e, "onFailed to set alias cloud");
            d.this.I8(this.f91396d);
        }
    }

    /* JADX INFO: compiled from: DeviceSettingSetNamePresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f91398d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, String str) {
            super(bVar);
            this.f91398d = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().j();
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) td0.c.h(d.this.f91395d, d.this.f91393b.getDeviceId());
                if (deviceContextImpl != null) {
                    deviceContextImpl.setDeviceAlias(this.f91398d);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f91392e, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8() && iOTResponse.getException() != null && d.this.C8()) {
                d.this.B8().a(iOTResponse.getException().getMessage());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f91392e, "onFailed to set alias locally");
            if (d.this.C8()) {
                d.this.B8().a(iOTResponse.getMsg());
            }
        }
    }

    public d(DeviceContext deviceContext, zd0.a aVar, AppManager appManager) {
        this.f91393b = deviceContext;
        this.f91394c = aVar;
        this.f91395d = appManager;
    }

    private void H8(String str) {
        SetAliasRequest setAliasRequest = new SetAliasRequest();
        setAliasRequest.setAlias(str);
        setAliasRequest.setDeviceId(this.f91393b.getDeviceId());
        if (!TextUtils.isEmpty(this.f91393b.getAppServerUrl())) {
            setAliasRequest.setAppServerUrl(this.f91393b.getAppServerUrl());
        }
        AppServerFactory.getInstance().invoke(IOTRequest.builder().withUserContext((UserContextImpl) td0.c.o(this.f91394c)).withRequest(setAliasRequest).build(), new a(new b.C0358b().g(this.f91393b).j(td0.c.o(this.f91394c)).i(Boolean.TRUE).f(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(String str) {
        try {
            IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(this.f91394c), this.f91393b);
            SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
            setDeviceAliasRequest.setAlias(str);
            ((AbstractSmartDevice) DeviceFactory.resolve(this.f91393b.getDeviceType(), DiscoveryUtils.a(this.f91393b.getModel(), this.f91393b.getHardwareVersion()))).invoke(new IOTRequest(iOTContextImpl, setDeviceAliasRequest), new b(new b.C0358b().g(this.f91393b).j(td0.c.o(this.f91394c)).i(Boolean.TRUE).f(), str));
        } catch (UnknownDeviceException e11) {
            r.b(f91392e, Log.getStackTraceString(e11));
            if (C8()) {
                B8().a("");
            }
        }
    }

    @Override // ve.b
    public void setName(String str) {
        if (org.apache.commons.lang.b.d(this.f91393b.isBoundToCloud()) && this.f91394c.c0()) {
            H8(str);
        } else {
            I8(str);
        }
    }
}
