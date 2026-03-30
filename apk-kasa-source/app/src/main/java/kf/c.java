package kf;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetPowerFrequencyRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerFrequencyResponse;
import com.tplinkra.iot.devices.camera.impl.SetPowerFrequencyRequest;

/* JADX INFO: compiled from: PowerFrequencyComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<kf.b> implements kf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f80814b = c.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f80815c;

    /* JADX INFO: compiled from: PowerFrequencyComponentPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetPowerFrequencyResponse.class)) {
                GetPowerFrequencyResponse getPowerFrequencyResponse = (GetPowerFrequencyResponse) iOTResponse.getData();
                if (c.this.C8()) {
                    int iJ = Utils.J(getPowerFrequencyResponse.getFrequency(), 60);
                    c.this.B8().L(false);
                    c.this.B8().u7(iJ);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.this.f80814b, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().L(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.this.f80814b, "onFailed to get Wifi info");
            if (c.this.C8()) {
                c.this.B8().L(false);
            }
        }
    }

    /* JADX INFO: compiled from: PowerFrequencyComponentPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f80817c;

        b(int i11) {
            this.f80817c = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.this.f80814b, "onComplete set power frequency");
            if (c.this.C8()) {
                c.this.B8().L(false);
                c.this.B8().u7(this.f80817c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.this.f80814b, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().L(false);
                c.this.B8().n(iOTResponse);
                kf.b bVarB8 = c.this.B8();
                int i11 = this.f80817c;
                if (i11 == 60) {
                    i11 = 50;
                }
                bVarB8.u7(i11);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.this.f80814b, "onFailed to set power frequency");
            if (c.this.C8()) {
                c.this.B8().L(false);
                c.this.B8().n(iOTResponse);
                kf.b bVarB8 = c.this.B8();
                int i11 = this.f80817c;
                if (i11 == 60) {
                    i11 = 50;
                }
                bVarB8.u7(i11);
            }
        }
    }

    public c(zd0.a aVar) {
        this.f80815c = aVar;
    }

    @Override // kf.a
    public void U5(DeviceContext deviceContext) {
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f80815c, deviceContext)).withRequest(new GetPowerFrequencyRequest()).build(), new a());
        } catch (UnknownDeviceException e11) {
            r.b(this.f80814b, Log.getStackTraceString(e11));
        }
    }

    @Override // kf.a
    public void Y5(DeviceContext deviceContext, int i11) {
        SetPowerFrequencyRequest setPowerFrequencyRequest = new SetPowerFrequencyRequest();
        setPowerFrequencyRequest.setFrequency(Integer.valueOf(i11));
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f80815c, deviceContext)).withRequest(setPowerFrequencyRequest).build(), new b(i11));
        } catch (UnknownDeviceException e11) {
            r.b(this.f80814b, Log.getStackTraceString(e11));
        }
    }
}
