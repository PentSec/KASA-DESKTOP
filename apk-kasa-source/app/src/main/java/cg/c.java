package cg;

import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.CameraSirenConfig;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;

/* JADX INFO: compiled from: KCSirenSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements cg.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1958c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f1959b;

    /* JADX INFO: compiled from: KCSirenSettingPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f1960d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f1960d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f1958c, "Get Siren Config Request: onComplete ");
            if (td0.c.c(iOTResponse, GetSirenConfigResponse.class) && c.this.C8()) {
                GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) iOTResponse.getData();
                c.this.B8().U4(new CameraSirenConfig(Utils.O(getSirenConfigResponse.getEnable(), true), AlertSoundVolume.g(this.f1960d, Utils.J(getSirenConfigResponse.getVolume(), 80)), Utils.J(getSirenConfigResponse.getDuration(), SirenDuration.SHORT.getValue())));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f1958c, "Get Siren Config Request: onException " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.f1958c, "Get Siren Config Request: onFailed " + iOTResponse.getErrorCode());
        }
    }

    public c(zd0.a aVar) {
        this.f1959b = aVar;
    }

    @Override // cg.a
    public void A7(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f1959b, deviceContext);
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            return;
        }
        smartDeviceResolve.invoke(IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetSirenConfigRequest()).build(), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), deviceContext));
    }
}
