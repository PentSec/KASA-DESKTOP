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

/* JADX INFO: compiled from: FadeOnOffSettingsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f91476d = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f91477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f91478c;

    /* JADX INFO: compiled from: FadeOnOffSettingsPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SetFadeTimeSettingsRequest.Mode f91479d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, SetFadeTimeSettingsRequest.Mode mode) {
            super(bVar);
            this.f91479d = mode;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (f.this.C8() && td0.c.c(iOTResponse, GetDimmerParameterResponse.class)) {
                GetDimmerParameterResponse getDimmerParameterResponse = (GetDimmerParameterResponse) iOTResponse.getData();
                f.this.B8().j8((this.f91479d == SetFadeTimeSettingsRequest.Mode.FADE_ON ? getDimmerParameterResponse.getFadeOnTime() : getDimmerParameterResponse.getFadeOffTime()).intValue());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (f.this.C8()) {
                f.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (f.this.C8()) {
                f.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: FadeOnOffSettingsPresenter.java */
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
            if (f.this.C8()) {
                f.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (f.this.C8()) {
                f.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    public f(zd0.a aVar, DeviceContext deviceContext) {
        this.f91477b = aVar;
        this.f91478c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f91476d, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // vg.d
    public void C(int i11, SetFadeTimeSettingsRequest.Mode mode) {
        IOTContext iOTContextI = td0.c.i(this.f91477b, this.f91478c);
        SetFadeTimeSettingsRequest setFadeTimeSettingsRequest = new SetFadeTimeSettingsRequest();
        setFadeTimeSettingsRequest.setFadeTime(Integer.valueOf(i11));
        setFadeTimeSettingsRequest.setMode(mode);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setFadeTimeSettingsRequest).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f91478c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f91477b)).g(this.f91478c).f()));
    }

    @Override // vg.d
    public void u4(SetFadeTimeSettingsRequest.Mode mode) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDimmerParameterRequest()).withIotContext(td0.c.i(this.f91477b, this.f91478c)).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f91478c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f91477b)).g(this.f91478c).f(), mode));
    }
}
