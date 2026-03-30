package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import android.util.Log;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartControlPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0018B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/d;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/c;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "smartMode", "Lpf0/j;", "F1", "w5", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/a;", "d", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/a;", "smartControlAndSensorStateInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/a;)V", "e", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends e<com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c> implements com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f13589f = d.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a smartControlAndSensorStateInteractor;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartControlPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/d$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return d.f13589f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartControlPresenter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/d$b", "Ldo/c;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "result", "Lpf0/j;", "b", "", "t", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements p000do.c<SmartModeState> {
        b() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8();
            if (cVar != null) {
                cVar.Y6(null, null, null);
            }
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(SmartModeState smartModeState) {
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8();
            if (cVar != null) {
                cVar.Y6(smartModeState != null ? smartModeState.getSmartMode() : null, smartModeState != null ? smartModeState.getMotionSensorEnabled() : null, smartModeState != null ? smartModeState.getLightSensorEnabled() : null);
            }
        }
    }

    /* JADX INFO: compiled from: SmartControlPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/d$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13594d;

        c(boolean z11) {
            this.f13594d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar;
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, EditWeekdayRoutineResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse");
                if (!d.this.C8() || (cVar = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8()) == null) {
                    return;
                }
                cVar.R5(this.f13594d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(d.INSTANCE.a(), "onException: " + iotResponse.getException().getMessage());
            if (d.this.C8()) {
                com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8();
                if (cVar != null) {
                    cVar.i();
                }
                com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar2 = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8();
                if (cVar2 != null) {
                    cVar2.R5(!this.f13594d);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Log.e(d.INSTANCE.a(), "onFailed: " + iotResponse.getMsg());
            if (d.this.C8()) {
                com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8();
                if (cVar != null) {
                    cVar.i();
                }
                com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c cVar2 = (com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c) d.this.B8();
                if (cVar2 != null) {
                    cVar2.R5(!this.f13594d);
                }
            }
        }
    }

    public d(zd0.a appConfig, a smartControlAndSensorStateInteractor) {
        j.h(appConfig, "appConfig");
        j.h(smartControlAndSensorStateInteractor, "smartControlAndSensorStateInteractor");
        this.appConfig = appConfig;
        this.smartControlAndSensorStateInteractor = smartControlAndSensorStateInteractor;
        smartControlAndSensorStateInteractor.c(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.b
    public void F1(DeviceContext deviceContext, boolean z11, SmartMode smartMode) {
        SmartDevice smartDeviceResolve;
        j.h(deviceContext, "deviceContext");
        j.h(smartMode, "smartMode");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        EditWeekdayRoutineRequest editWeekdayRoutineRequest = new EditWeekdayRoutineRequest();
        editWeekdayRoutineRequest.setSmartMode(smartMode);
        if (z11) {
            editWeekdayRoutineRequest.getSmartMode().setEnable(1);
        } else {
            editWeekdayRoutineRequest.getSmartMode().setEnable(0);
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(editWeekdayRoutineRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f13589f, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new c(z11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.b
    public void w5(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.smartControlAndSensorStateInteractor.i0(deviceContext).c(new b());
    }
}
