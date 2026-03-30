package wg;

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
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetGentleOffTimeRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetGentleOnTimeRequest;

/* JADX INFO: compiled from: GentleOffSettingsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements wg.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f92084d = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f92085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f92086c;

    /* JADX INFO: compiled from: GentleOffSettingsPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f92087d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f92087d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8() && td0.c.c(iOTResponse, GetDimmerParameterResponse.class)) {
                GetDimmerParameterResponse getDimmerParameterResponse = (GetDimmerParameterResponse) iOTResponse.getData();
                if (this.f92087d) {
                    d.this.B8().n5(getDimmerParameterResponse.getGentleOnTime().intValue());
                } else {
                    d.this.B8().n5(getDimmerParameterResponse.getGentleOffTime().intValue());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: GentleOffSettingsPresenter.java */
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
            if (d.this.C8()) {
                d.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    public d(zd0.a aVar, DeviceContext deviceContext) {
        this.f92085b = aVar;
        this.f92086c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f92084d, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // wg.b
    public void J2(int i11, boolean z11) {
        IOTRequest iOTRequestBuild;
        IOTContext iOTContextI = td0.c.i(this.f92085b, this.f92086c);
        if (z11) {
            SetGentleOnTimeRequest setGentleOnTimeRequest = new SetGentleOnTimeRequest();
            setGentleOnTimeRequest.setGentleOnTime(Integer.valueOf(i11));
            iOTRequestBuild = IOTRequest.builder().withRequest(setGentleOnTimeRequest).withIotContext(iOTContextI).build();
        } else {
            SetGentleOffTimeRequest setGentleOffTimeRequest = new SetGentleOffTimeRequest();
            setGentleOffTimeRequest.setGentleOffTime(Integer.valueOf(i11));
            iOTRequestBuild = IOTRequest.builder().withRequest(setGentleOffTimeRequest).withIotContext(iOTContextI).build();
        }
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f92086c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f92085b)).g(this.f92086c).f()));
    }

    @Override // wg.b
    public void q7(boolean z11) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDimmerParameterRequest()).withIotContext(td0.c.i(this.f92085b, this.f92086c)).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f92086c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f92085b)).g(this.f92086c).f(), z11));
    }
}
