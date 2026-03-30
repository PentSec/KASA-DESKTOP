package cc;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.ForceLampState;
import com.tplinkra.iot.devices.camera.SpotlightTime;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeRequest;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeResponse;
import com.tplinkra.iot.devices.camera.impl.GetLampStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetLampStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetForceLampStateRequest;
import com.tplinkra.iot.devices.camera.impl.SetForceLampStateResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: WhiteLightViewPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0014B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcc/j;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lcc/h;", "Lcc/g;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "E8", "b4", "", "isEnable", "c5", "i2", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j extends com.tplink.hellotp.ui.mvp.a<h> implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: WhiteLightViewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"cc/j$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f1908d;

        b(DeviceContext deviceContext) {
            this.f1908d = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            h hVarB8;
            if (td0.c.c(iOTResponse, GetForceLampTimeResponse.class)) {
                GetForceLampTimeResponse getForceLampTimeResponse = (GetForceLampTimeResponse) (iOTResponse != null ? iOTResponse.getData() : null);
                if (getForceLampTimeResponse != null) {
                    j jVar = j.this;
                    if (getForceLampTimeResponse.getValue() != null && (hVarB8 = jVar.B8()) != null) {
                        SpotlightTime value = getForceLampTimeResponse.getValue();
                        kotlin.jvm.internal.j.g(value, "it.value");
                        hVarB8.Tf(value);
                    }
                }
            }
            j.this.E8(this.f1908d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            r.a("WhiteLightViewPresenter", "fail to get force lamp time");
            j.this.E8(this.f1908d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.a("WhiteLightViewPresenter", "fail to get force lamp time");
            j.this.E8(this.f1908d);
        }
    }

    /* JADX INFO: compiled from: WhiteLightViewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"cc/j$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            h hVarB8;
            if (td0.c.c(iOTResponse, GetLampStatusResponse.class)) {
                GetLampStatusResponse getLampStatusResponse = (GetLampStatusResponse) (iOTResponse != null ? iOTResponse.getData() : null);
                if (getLampStatusResponse == null || (hVarB8 = j.this.B8()) == null) {
                    return;
                }
                hVarB8.p7(getLampStatusResponse.isEnable(), getLampStatusResponse.getLeftForceTime());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            r.a("WhiteLightViewPresenter", "fail to get lamp status");
            h hVarB8 = j.this.B8();
            if (hVarB8 != null) {
                hVarB8.getLampStateFailed();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.a("WhiteLightViewPresenter", "fail to get lamp status");
            h hVarB8 = j.this.B8();
            if (hVarB8 != null) {
                hVarB8.getLampStateFailed();
            }
        }
    }

    /* JADX INFO: compiled from: WhiteLightViewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"cc/j$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f1911d;

        d(boolean z11) {
            this.f1911d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            h hVarB8;
            if (!td0.c.c(iOTResponse, SetForceLampStateResponse.class) || (hVarB8 = j.this.B8()) == null) {
                return;
            }
            hVarB8.setForceLampStateSucceed(this.f1911d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            h hVarB8 = j.this.B8();
            if (hVarB8 != null) {
                hVarB8.setForceLampStateFailed();
            }
            r.a("WhiteLightViewPresenter", "fail to set force lamp state");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            h hVarB8 = j.this.B8();
            if (hVarB8 != null) {
                hVarB8.setForceLampStateFailed();
            }
            r.a("WhiteLightViewPresenter", "fail to set force lamp state");
        }
    }

    /* JADX INFO: compiled from: WhiteLightViewPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"cc/j$e", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends AndroidResponseHandler {
        e() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            h hVarB8;
            if (!td0.c.c(iOTResponse, SetForceLampStateResponse.class) || (hVarB8 = j.this.B8()) == null) {
                return;
            }
            hVarB8.Yd();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            r.a("WhiteLightViewPresenter", "fail to set force lamp state");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.a("WhiteLightViewPresenter", "fail to set force lamp state");
        }
    }

    public j(zd0.a appConfig) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E8(DeviceContext deviceContext) {
        GetLampStatusRequest getLampStatusRequest = new GetLampStatusRequest();
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getLampStatusRequest).iotContext(td0.c.i(this.appConfig, deviceContext)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return;
        }
        smartDeviceR.invoke(iOTRequestBuild, new c());
    }

    @Override // cc.g
    public void b4(DeviceContext deviceContext) {
        GetForceLampTimeRequest getForceLampTimeRequest = new GetForceLampTimeRequest();
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getForceLampTimeRequest).iotContext(td0.c.i(this.appConfig, deviceContext)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return;
        }
        smartDeviceR.invoke(iOTRequestBuild, new b(deviceContext));
    }

    @Override // cc.g
    public void c5(DeviceContext deviceContext, boolean z11) {
        SetForceLampStateRequest setForceLampStateRequest = new SetForceLampStateRequest();
        setForceLampStateRequest.setState(z11 ? ForceLampState.ON : ForceLampState.FOF);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setForceLampStateRequest).iotContext(td0.c.i(this.appConfig, deviceContext)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return;
        }
        smartDeviceR.invoke(iOTRequestBuild, new d(z11));
    }

    @Override // cc.g
    public void i2(DeviceContext deviceContext) {
        SetForceLampStateRequest setForceLampStateRequest = new SetForceLampStateRequest();
        setForceLampStateRequest.setState(ForceLampState.OFF);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setForceLampStateRequest).iotContext(td0.c.i(this.appConfig, deviceContext)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return;
        }
        smartDeviceR.invoke(iOTRequestBuild, new e());
    }
}
