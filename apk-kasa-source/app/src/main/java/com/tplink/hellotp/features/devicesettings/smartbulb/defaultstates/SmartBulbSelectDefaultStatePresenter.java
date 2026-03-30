package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import android.util.Log;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorResponse;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: SmartBulbSelectDefaultStatePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J\"\u0010\u000e\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStatePresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/c;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplinkra/iot/devices/common/LightState;", "presets", "Lpf0/j;", "F8", "", "isHardState", "lightState", "I1", "l", "Lcom/tplinkra/iot/UserContext;", "c", "Lcom/tplinkra/iot/UserContext;", "userContext", "Lcom/tplink/hellotp/domain/device/light/preset/b;", "d", "Lcom/tplink/hellotp/domain/device/light/preset/b;", "getLightPresetsInteractor", "<init>", "(Lcom/tplinkra/iot/UserContext;Lcom/tplink/hellotp/domain/device/light/preset/b;)V", "e", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartBulbSelectDefaultStatePresenter extends e<com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c> implements com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17059f = SmartBulbSelectDefaultStatePresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private UserContext userContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.preset.b getLightPresetsInteractor;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.SmartBulbSelectDefaultStatePresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartBulbSelectDefaultStatePresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStatePresenter$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SmartBulbSelectDefaultStatePresenter.f17059f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartBulbSelectDefaultStatePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStatePresenter$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "p0", "g", "f", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SmartBulbSelectDefaultStatePresenter f17062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<LightState> f17063e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(com.tplink.hellotp.util.b bVar, SmartBulbSelectDefaultStatePresenter smartBulbSelectDefaultStatePresenter, List<? extends LightState> list) {
            super(bVar);
            this.f17062d = smartBulbSelectDefaultStatePresenter;
            this.f17063e = list;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            r.a(SmartBulbSelectDefaultStatePresenter.INSTANCE.a(), "onComplete getDefaultBehavior");
            if (td0.c.c(iOTResponse, GetDefaultBehaviorResponse.class)) {
                Object data = iOTResponse != null ? iOTResponse.getData() : null;
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse");
                GetDefaultBehaviorResponse getDefaultBehaviorResponse = (GetDefaultBehaviorResponse) data;
                com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17062d.B8();
                if (cVar != null) {
                    LightState hardOn = getDefaultBehaviorResponse.getHardOn();
                    j.g(hardOn, "getDefaultBehaviorResponse.hardOn");
                    LightState softOn = getDefaultBehaviorResponse.getSoftOn();
                    j.g(softOn, "getDefaultBehaviorResponse.softOn");
                    cVar.hf(hardOn, softOn, this.f17063e);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(SmartBulbSelectDefaultStatePresenter.INSTANCE.a(), Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(SmartBulbSelectDefaultStatePresenter.INSTANCE.a(), "onFailed to getDefaultBehavior");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17062d.B8();
            if (cVar != null) {
                cVar.e(false);
            }
        }
    }

    /* JADX INFO: compiled from: SmartBulbSelectDefaultStatePresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStatePresenter$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "p0", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SmartBulbSelectDefaultStatePresenter f17064d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, SmartBulbSelectDefaultStatePresenter smartBulbSelectDefaultStatePresenter) {
            super(bVar);
            this.f17064d = smartBulbSelectDefaultStatePresenter;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            r.a(SmartBulbSelectDefaultStatePresenter.INSTANCE.a(), "onComplete setDefaultBehavior");
            if (td0.c.c(iOTResponse, SetDefaultBehaviorResponse.class)) {
                com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
                if (cVar != null) {
                    cVar.e(false);
                }
                com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar2 = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
                if (cVar2 != null) {
                    cVar2.T7();
                    return;
                }
                return;
            }
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar3 = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
            if (cVar3 != null) {
                cVar3.e(false);
            }
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar4 = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
            if (cVar4 != null) {
                cVar4.Kd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            r.b(SmartBulbSelectDefaultStatePresenter.INSTANCE.a(), Log.getStackTraceString(iOTResponse != null ? iOTResponse.getException() : null));
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
            if (cVar != null) {
                cVar.e(false);
            }
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar2 = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
            if (cVar2 != null) {
                cVar2.Kd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(SmartBulbSelectDefaultStatePresenter.INSTANCE.a(), "onFailed to setDefaultBehavior");
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
            if (cVar != null) {
                cVar.e(false);
            }
            com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar2 = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) this.f17064d.B8();
            if (cVar2 != null) {
                cVar2.Kd();
            }
        }
    }

    public SmartBulbSelectDefaultStatePresenter(UserContext userContext, com.tplink.hellotp.domain.device.light.preset.b bVar) {
        j.h(userContext, "userContext");
        this.userContext = userContext;
        this.getLightPresetsInteractor = bVar;
        if (bVar != null) {
            bVar.c(this);
        }
    }

    public void F8(DeviceContext deviceContext, List<? extends LightState> list) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDefaultBehaviorRequest()).withIotContext(ContextFactory.b(this.userContext, deviceContext)).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(this.userContext).i(Boolean.FALSE).f(), this, list));
        } catch (Exception e11) {
            r.b(f17059f, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.b
    public void I1(DeviceContext deviceContext, boolean z11, LightState lightState) {
        j.h(lightState, "lightState");
        com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c cVar = (com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c) B8();
        if (cVar != null) {
            cVar.e(true);
        }
        IOTContext iOTContextB = ContextFactory.b(this.userContext, deviceContext);
        SetDefaultBehaviorRequest setDefaultBehaviorRequest = new SetDefaultBehaviorRequest();
        if (lightState.getMode() != LightMode.LAST_STATUS && lightState.getMode() != LightMode.CIRCADIAN) {
            lightState.setMode(LightMode.CUSTOMIZE_PRESET);
        }
        if (z11) {
            setDefaultBehaviorRequest.setHardOn(lightState);
        } else {
            setDefaultBehaviorRequest.setSoftOn(lightState);
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setDefaultBehaviorRequest).withIotContext(iOTContextB).build();
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
            j.g(smartDeviceResolve, "resolve(iotRequest, deviceContext)");
            smartDeviceResolve.invoke(iOTRequestBuild, new c(new b.C0358b().g(deviceContext).j(this.userContext).i(Boolean.FALSE).f(), this));
        } catch (Exception e11) {
            r.b(f17059f, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.b
    public void l(DeviceContext deviceContext) {
        if (deviceContext != null) {
            l.d(this, null, null, new SmartBulbSelectDefaultStatePresenter$loadPresets$1$1(this, deviceContext, deviceContext, null), 3, null);
        }
    }
}
