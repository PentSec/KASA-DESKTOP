package vg;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;

/* JADX INFO: compiled from: DimmerFadeOnOffPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<vg.b> implements vg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f91471d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f91472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f91473c;

    /* JADX INFO: compiled from: DimmerFadeOnOffPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8() && td0.c.c(iOTResponse, GetDimmerParameterResponse.class)) {
                GetDimmerParameterResponse getDimmerParameterResponse = (GetDimmerParameterResponse) iOTResponse.getData();
                c.this.B8().H9(getDimmerParameterResponse.getFadeOnTime(), getDimmerParameterResponse.getFadeOffTime());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: DimmerFadeOnOffPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f91472b = aVar;
        this.f91473c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f91471d, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // vg.a
    public void C(int i11, SetFadeTimeSettingsRequest.Mode mode) {
        IOTContext iOTContextI = td0.c.i(this.f91472b, this.f91473c);
        SetFadeTimeSettingsRequest setFadeTimeSettingsRequest = new SetFadeTimeSettingsRequest();
        setFadeTimeSettingsRequest.setFadeTime(Integer.valueOf(i11));
        setFadeTimeSettingsRequest.setMode(mode);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setFadeTimeSettingsRequest).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f91473c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f91472b)).g(this.f91473c).f()));
    }

    @Override // vg.a
    public void J() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDimmerParameterRequest()).withIotContext(td0.c.i(this.f91472b, this.f91473c)).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f91473c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f91472b)).g(this.f91473c).f()));
    }
}
