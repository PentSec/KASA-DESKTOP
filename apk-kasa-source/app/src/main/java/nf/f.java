package nf;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeResponse;

/* JADX INFO: compiled from: KCNightVisionSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f83460b;

    /* JADX INFO: compiled from: KCNightVisionSettingPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCNightVisionSettingPresenter", "KC getMode in setting: onComplete");
            if (f.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            f.this.B8().j0(((GetDayNightModeResponse) iOTResponse.getData()).getDayNightMode());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCNightVisionSettingPresenter", "KC getMode in setting: onFailed " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCNightVisionSettingPresenter", "KC getMode in setting: onFailed " + iOTResponse.getErrorCode());
        }
    }

    public f(zd0.a aVar) {
        this.f83460b = aVar;
    }

    @Override // nf.d
    public void u0(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f83460b, deviceContext);
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            return;
        }
        smartDeviceResolve.invoke(new IOTRequest(iOTContextI, new GetDayNightModeRequest()), new a());
    }
}
