package af;

import android.util.Log;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ReviewActivityZonePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0017B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Laf/f;", "Lcom/tplink/hellotp/ui/mvp/a;", "Laf/b;", "Laf/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "presetIndex", "Lpf0/j;", "d", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)V", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "u6", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;Ljava/lang/Integer;)V", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f extends com.tplink.hellotp.ui.mvp.a<af.b> implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f413d = f.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: af.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReviewActivityZonePresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Laf/f$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return f.f413d;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ReviewActivityZonePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"af/f$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f415d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, f fVar) {
            super(bVar);
            this.f415d = fVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            af.b bVarB8 = this.f415d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
            if (td0.c.c(iOTResponse, SetMotionDetectAreaResponse.class)) {
                af.b bVarB82 = this.f415d.B8();
                if (bVarB82 != null) {
                    bVarB82.xa();
                    return;
                }
                return;
            }
            af.b bVarB83 = this.f415d.B8();
            if (bVarB83 != null) {
                bVarB83.cf();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(f.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            af.b bVarB8 = this.f415d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
            af.b bVarB82 = this.f415d.B8();
            if (bVarB82 != null) {
                bVarB82.cf();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(f.INSTANCE.a(), "onFailed to set Activity Zones");
            af.b bVarB8 = this.f415d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
            af.b bVarB82 = this.f415d.B8();
            if (bVarB82 != null) {
                bVarB82.cf();
            }
        }
    }

    /* JADX INFO: compiled from: ReviewActivityZonePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"af/f$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f416d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, f fVar) {
            super(bVar);
            this.f416d = fVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetMotionDetectAreaResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse");
                List<DetectArea> detectAreaList = ((GetMotionDetectAreaResponse) data).getDetectAreaList();
                if (detectAreaList == null) {
                    detectAreaList = kotlin.collections.r.i();
                }
                af.b bVarB8 = this.f416d.B8();
                if (bVarB8 != null) {
                    bVarB8.e(false);
                }
                af.b bVarB82 = this.f416d.B8();
                if (bVarB82 != null) {
                    j.g(detectAreaList, "detectAreaList");
                    bVarB82.r(detectAreaList);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(f.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            af.b bVarB8 = this.f416d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(f.INSTANCE.a(), "onFailed to get Activity Zones");
            af.b bVarB8 = this.f416d.B8();
            if (bVarB8 != null) {
                bVarB8.e(false);
            }
        }
    }

    public f(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // af.a
    public void d(DeviceContext deviceContext, Integer presetIndex) {
        j.h(deviceContext, "deviceContext");
        af.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.e(true);
        }
        GetMotionDetectAreaRequest getMotionDetectAreaRequest = new GetMotionDetectAreaRequest();
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        if (presetIndex != null) {
            getMotionDetectAreaRequest.setViewPointIndex(Integer.valueOf(presetIndex.intValue()));
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(getMotionDetectAreaRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), this));
        } catch (UnknownDeviceException e11) {
            r.b(f413d, Log.getStackTraceString(e11));
            af.b bVarB82 = B8();
            if (bVarB82 != null) {
                bVarB82.e(false);
            }
        }
    }

    @Override // af.a
    public void u6(DeviceContext deviceContext, List<DetectArea> detectAreaList, Integer presetIndex) {
        j.h(deviceContext, "deviceContext");
        j.h(detectAreaList, "detectAreaList");
        af.b bVarB8 = B8();
        if (bVarB8 != null) {
            bVarB8.e(true);
        }
        SetMotionDetectAreaRequest setMotionDetectAreaRequest = new SetMotionDetectAreaRequest();
        if (presetIndex != null) {
            setMotionDetectAreaRequest.setViewPointIndex(Integer.valueOf(presetIndex.intValue()));
        }
        if (detectAreaList.isEmpty()) {
            DetectArea detectArea = new DetectArea();
            detectArea.setXCoordinates(xe.c.f92732a);
            detectArea.setYCoordinates(xe.c.f92733b);
            detectAreaList.add(detectArea);
        }
        setMotionDetectAreaRequest.setDetectAreaList(detectAreaList);
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(setMotionDetectAreaRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), this));
        } catch (UnknownDeviceException e11) {
            r.b(f413d, Log.getStackTraceString(e11));
            af.b bVarB82 = B8();
            if (bVarB82 != null) {
                bVarB82.e(false);
            }
            af.b bVarB83 = B8();
            if (bVarB83 != null) {
                bVarB83.cf();
            }
        }
    }
}
