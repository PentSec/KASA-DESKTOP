package ff;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0015B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lff/e;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lff/b;", "Lff/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "presetIndex", "Lpf0/j;", "d", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)V", "O", ExifInterface.LATITUDE_SOUTH, "t", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends com.tplink.hellotp.ui.mvp.a<ff.b> implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"ff/e$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetMotionDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse");
                GetMotionDetectAreaResponse getMotionDetectAreaResponse = (GetMotionDetectAreaResponse) data;
                if (e.this.C8()) {
                    List<DetectArea> detectAreaList = getMotionDetectAreaResponse.getDetectAreaList();
                    if (detectAreaList == null) {
                        detectAreaList = r.i();
                    }
                    ff.b bVarB8 = e.this.B8();
                    if (bVarB8 != null) {
                        bVarB8.r(detectAreaList);
                    }
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", "onFailed to get Activity Zones");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            ff.b bVarB8;
            if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                return;
            }
            bVarB8.e3();
        }
    }

    /* JADX INFO: renamed from: ff.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"ff/e$e", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0485e extends AndroidResponseHandler {
        C0485e() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetPersonDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse");
                GetPersonDetectAreaResponse getPersonDetectAreaResponse = (GetPersonDetectAreaResponse) data;
                if (e.this.C8()) {
                    List<DetectArea> detectAreaList = getPersonDetectAreaResponse.getDetectAreaList();
                    if (detectAreaList == null) {
                        detectAreaList = r.i();
                    }
                    ff.b bVarB8 = e.this.B8();
                    if (bVarB8 != null) {
                        bVarB8.f7(detectAreaList);
                    }
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(iotResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", "onFailed to get Activity Zones");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            ff.b bVarB8;
            if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                return;
            }
            bVarB8.Ga();
        }
    }

    public e(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // ff.a
    public void O(DeviceContext deviceContext, Integer presetIndex) {
        ff.b bVarB8;
        j.h(deviceContext, "deviceContext");
        GetPersonDetectAreaRequest getPersonDetectAreaRequest = new GetPersonDetectAreaRequest();
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        if (presetIndex != null) {
            getPersonDetectAreaRequest.setViewPointIndex(presetIndex);
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(getPersonDetectAreaRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …est)\n            .build()");
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new C0485e());
        } catch (UnknownDeviceException e11) {
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(e11));
            if (!C8() || (bVarB8 = B8()) == null) {
                return;
            }
            bVarB8.Ga();
        }
    }

    @Override // ff.a
    public void S(DeviceContext deviceContext) {
        ff.b bVarB8;
        j.h(deviceContext, "deviceContext");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.appConfig, deviceContext)).withRequest(new GetMotionDetectEnableRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …est)\n            .build()");
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new c());
        } catch (UnknownDeviceException e11) {
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(e11));
            if (!C8() || (bVarB8 = B8()) == null) {
                return;
            }
            bVarB8.N0(false);
        }
    }

    @Override // ff.a
    public void d(DeviceContext deviceContext, Integer presetIndex) {
        ff.b bVarB8;
        j.h(deviceContext, "deviceContext");
        GetMotionDetectAreaRequest getMotionDetectAreaRequest = new GetMotionDetectAreaRequest();
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        if (presetIndex != null) {
            getMotionDetectAreaRequest.setViewPointIndex(presetIndex);
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(getMotionDetectAreaRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …est)\n            .build()");
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new b());
        } catch (UnknownDeviceException e11) {
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(e11));
            if (!C8() || (bVarB8 = B8()) == null) {
                return;
            }
            bVarB8.e3();
        }
    }

    @Override // ff.a
    public void t(DeviceContext deviceContext) {
        ff.b bVarB8;
        j.h(deviceContext, "deviceContext");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.appConfig, deviceContext)).withRequest(new GetPersonDetectionEnableRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …est)\n            .build()");
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new d());
        } catch (UnknownDeviceException e11) {
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(e11));
            if (!C8() || (bVarB8 = B8()) == null) {
                return;
            }
            bVarB8.z0(false);
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"ff/e$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            ff.b bVarB8;
            ff.b bVarB82;
            j.h(iotResponse, "iotResponse");
            if (!td0.c.c(iotResponse, GetMotionDetectEnableResponse.class)) {
                if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                    return;
                }
                bVarB8.N0(false);
                return;
            }
            Object data = iotResponse.getData();
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse");
            GetMotionDetectEnableResponse getMotionDetectEnableResponse = (GetMotionDetectEnableResponse) data;
            if (!e.this.C8() || (bVarB82 = e.this.B8()) == null) {
                return;
            }
            Boolean enabled = getMotionDetectEnableResponse.getEnabled();
            j.g(enabled, "response.enabled");
            bVarB82.N0(enabled.booleanValue());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            ff.b bVarB8;
            j.h(iotResponse, "iotResponse");
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(iotResponse.getException()));
            if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                return;
            }
            bVarB8.N0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            ff.b bVarB8;
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", "onFailed to load MotionDetect Enable Status");
            if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                return;
            }
            bVarB8.N0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"ff/e$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            ff.b bVarB8;
            ff.b bVarB82;
            j.h(iotResponse, "iotResponse");
            if (!td0.c.c(iotResponse, GetPersonDetectionEnableResponse.class)) {
                if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                    return;
                }
                bVarB8.z0(false);
                return;
            }
            Object data = iotResponse.getData();
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetPersonDetectionEnableResponse");
            GetPersonDetectionEnableResponse getPersonDetectionEnableResponse = (GetPersonDetectionEnableResponse) data;
            if (!e.this.C8() || (bVarB82 = e.this.B8()) == null) {
                return;
            }
            bVarB82.z0(getPersonDetectionEnableResponse.isEnable());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            ff.b bVarB8;
            j.h(iotResponse, "iotResponse");
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", Log.getStackTraceString(iotResponse.getException()));
            if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                return;
            }
            bVarB8.z0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            ff.b bVarB8;
            com.tplink.hellotp.util.r.b("ActivityZoneOverViewSingleAreaSettingPresenter", "onFailed to load Person Detect Enable Status");
            if (!e.this.C8() || (bVarB8 = e.this.B8()) == null) {
                return;
            }
            bVarB8.z0(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
        }
    }
}
