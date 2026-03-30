package of;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeRequest;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeResponse;

/* JADX INFO: compiled from: SpotlightSettingItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements of.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f84158b;

    /* JADX INFO: compiled from: SpotlightSettingItemPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SpotlightSettingItemPresenter", "KC getSpotlightTime in setting: onComplete");
            if (td0.c.c(iOTResponse, GetForceLampTimeResponse.class)) {
                GetForceLampTimeResponse getForceLampTimeResponse = (GetForceLampTimeResponse) iOTResponse.getData();
                if (c.this.B8() != null) {
                    c.this.B8().Df(getForceLampTimeResponse.getValue());
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SpotlightSettingItemPresenter", "KC getSpotlightTime in setting: onFailed " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SpotlightSettingItemPresenter", "KC getSpotlightTime in setting: onFailed " + iOTResponse.getErrorCode());
        }
    }

    public c(zd0.a aVar) {
        this.f84158b = aVar;
    }

    @Override // of.a
    public void w0(DeviceContext deviceContext) {
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f84158b, deviceContext), new GetForceLampTimeRequest());
        SmartDevice smartDeviceM = td0.c.m(iOTRequest, deviceContext);
        if (smartDeviceM == null) {
            return;
        }
        smartDeviceM.invoke(iOTRequest, new a());
    }
}
