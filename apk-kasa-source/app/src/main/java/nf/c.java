package nf;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionMotionSettingRequest;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionMotionSettingResponse;
import com.tplinkra.iot.devices.camera.impl.SetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeRequest;

/* JADX INFO: compiled from: KCNightVisionPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<nf.b> implements nf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f83452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartDevice f83453c;

    /* JADX INFO: compiled from: KCNightVisionPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SetDayNightModeRequest f83454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DayNightMode f83455d;

        a(SetDayNightModeRequest setDayNightModeRequest, DayNightMode dayNightMode) {
            this.f83454c = setDayNightModeRequest;
            this.f83455d = dayNightMode;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCNightVisionPresenter", "KC setMode: onComplete" + this.f83454c.getDayNightMode());
            if (c.this.B8() != null) {
                c.this.B8().Qc(this.f83455d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCNightVisionPresenter", "KC setMode: onFailed " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCNightVisionPresenter", "KC setMode: onFailed " + iOTResponse.getErrorCode());
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }
    }

    /* JADX INFO: compiled from: KCNightVisionPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCNightVisionPresenter", "KC getMode: onComplete");
            if (c.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            c.this.B8().j0(((GetDayNightModeResponse) iOTResponse.getData()).getDayNightMode());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCNightVisionPresenter", "KC getMode: onFailed " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCNightVisionPresenter", "KC getMode: onFailed " + iOTResponse.getErrorCode());
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }
    }

    /* JADX INFO: renamed from: nf.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCNightVisionPresenter.java */
    class C0623c extends AndroidResponseHandler {
        C0623c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            GetNightVisionMotionSettingResponse getNightVisionMotionSettingResponse = (GetNightVisionMotionSettingResponse) iOTResponse.getData();
            c.this.B8().T2(td0.c.c(getNightVisionMotionSettingResponse.getGetNightVisionModeResponse(), GetNightVisionModeResponse.class) ? ((GetNightVisionModeResponse) getNightVisionMotionSettingResponse.getGetNightVisionModeResponse().getData()).getNightVisionMode() : null, td0.c.c(getNightVisionMotionSettingResponse.getGetMotionDetectionResponse(), GetMotionDetectEnableResponse.class) ? ((GetMotionDetectEnableResponse) getNightVisionMotionSettingResponse.getGetMotionDetectionResponse().getData()).getEnabled().booleanValue() : true);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }
    }

    /* JADX INFO: compiled from: KCNightVisionPresenter.java */
    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.B8() == null || iOTResponse == null) {
                return;
            }
            iOTResponse.getData();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        this.f83452b = new IOTContextImpl(userContext, deviceContext);
        try {
            this.f83453c = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // nf.a
    public void F6(DayNightMode dayNightMode) {
        SetDayNightModeRequest setDayNightModeRequest = new SetDayNightModeRequest();
        setDayNightModeRequest.setDayNightMode(dayNightMode);
        IOTRequest iOTRequest = new IOTRequest(this.f83452b, setDayNightModeRequest);
        SmartDevice smartDevice = this.f83453c;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequest, new a(setDayNightModeRequest, dayNightMode));
        } else if (B8() != null) {
            B8().m1();
        }
    }

    @Override // nf.a
    public void T7() {
        IOTRequest iOTRequest = new IOTRequest(this.f83452b, new GetNightVisionMotionSettingRequest());
        SmartDevice smartDevice = this.f83453c;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequest, new C0623c());
        } else if (B8() != null) {
            B8().m1();
        }
    }

    @Override // nf.a
    public void getMode() {
        IOTRequest iOTRequest = new IOTRequest(this.f83452b, new GetDayNightModeRequest());
        SmartDevice smartDevice = this.f83453c;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequest, new b());
        } else if (B8() != null) {
            B8().m1();
        }
    }

    @Override // nf.a
    public void j2(NightVisionMode nightVisionMode) {
        SetNightVisionModeRequest setNightVisionModeRequest = new SetNightVisionModeRequest();
        setNightVisionModeRequest.setNightVisionMode(nightVisionMode);
        IOTRequest iOTRequest = new IOTRequest(this.f83452b, setNightVisionModeRequest);
        SmartDevice smartDevice = this.f83453c;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequest, new d());
        } else if (B8() != null) {
            B8().m1();
        }
    }
}
