package dg;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.SpotlightTime;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeRequest;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeResponse;
import com.tplinkra.iot.devices.camera.impl.SetForceLampTimeRequest;
import com.tplinkra.iot.devices.camera.impl.SetForceLampTimeResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SpotlightSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0014B\u0019\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Ldg/c;", "Lcom/tplink/hellotp/ui/mvp/a;", "Ldg/b;", "Ldg/a;", "Lpf0/j;", "y5", "Lcom/tplinkra/iot/devices/camera/SpotlightTime;", "time", "P3", "Lcom/tplinkra/iot/devices/DeviceContext;", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTContext;", "c", "Lcom/tplinkra/iot/IOTContext;", "iotContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/IOTContext;)V", "d", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends com.tplink.hellotp.ui.mvp.a<dg.b> implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final IOTContext iotContext;

    /* JADX INFO: compiled from: SpotlightSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"dg/c$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            if (!td0.c.c(iOTResponse, GetForceLampTimeResponse.class)) {
                dg.b bVarB8 = c.this.B8();
                if (bVarB8 != null) {
                    bVarB8.i();
                    return;
                }
                return;
            }
            GetForceLampTimeResponse getForceLampTimeResponse = (GetForceLampTimeResponse) (iOTResponse != null ? iOTResponse.getData() : null);
            if (getForceLampTimeResponse == null || getForceLampTimeResponse.getValue() == null) {
                dg.b bVarB82 = c.this.B8();
                if (bVarB82 != null) {
                    bVarB82.i();
                    return;
                }
                return;
            }
            dg.b bVarB83 = c.this.B8();
            if (bVarB83 != null) {
                SpotlightTime value = getForceLampTimeResponse.getValue();
                j.g(value, "response.value");
                bVarB83.Fb(value);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.a("SpotlightSettingPresenter", "KC get force lamp time: onFailed " + iotResponse.getException().getMessage());
            dg.b bVarB8 = c.this.B8();
            if (bVarB8 != null) {
                bVarB8.i();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.a("SpotlightSettingPresenter", "KC get force lamp time: onFailed " + iotResponse.getErrorCode());
            dg.b bVarB8 = c.this.B8();
            if (bVarB8 != null) {
                bVarB8.i();
            }
        }
    }

    /* JADX INFO: renamed from: dg.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SpotlightSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"dg/c$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0451c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SpotlightTime f74704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f74705d;

        C0451c(SpotlightTime spotlightTime, c cVar) {
            this.f74704c = spotlightTime;
            this.f74705d = cVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            if (td0.c.c(iOTResponse, SetForceLampTimeResponse.class)) {
                r.a("SpotlightSettingPresenter", "KC set force lamp time: success ");
                qb.a.b().c(this.f74704c);
                dg.b bVarB8 = this.f74705d.B8();
                if (bVarB8 != null) {
                    bVarB8.Eg(true);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.a("SpotlightSettingPresenter", "KC set force lamp time: onFailed " + iotResponse.getException().getMessage());
            dg.b bVarB8 = this.f74705d.B8();
            if (bVarB8 != null) {
                bVarB8.Eg(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.a("SpotlightSettingPresenter", "KC set force lamp time: onFailed " + iotResponse.getErrorCode());
            dg.b bVarB8 = this.f74705d.B8();
            if (bVarB8 != null) {
                bVarB8.Eg(false);
            }
        }
    }

    public c(DeviceContext deviceContext, IOTContext iotContext) {
        j.h(iotContext, "iotContext");
        this.deviceContext = deviceContext;
        this.iotContext = iotContext;
    }

    @Override // dg.a
    public void P3(SpotlightTime time) {
        j.h(time, "time");
        SetForceLampTimeRequest setForceLampTimeRequest = new SetForceLampTimeRequest();
        setForceLampTimeRequest.setValue(time);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setForceLampTimeRequest).iotContext(this.iotContext).build();
        SmartDevice smartDeviceR = td0.c.r(this.deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            B8();
        } else {
            smartDeviceR.invoke(iOTRequestBuild, new C0451c(time, this));
        }
    }

    @Override // dg.a
    public void y5() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(new GetForceLampTimeRequest()).iotContext(this.iotContext).build();
        SmartDevice smartDeviceR = td0.c.r(this.deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            B8();
        } else {
            smartDeviceR.invoke(iOTRequestBuild, new b());
        }
    }
}
