package com.tplink.hellotp.domain.device.light;

import ae.f;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightStateGroup;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: ApplyLightStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J3\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J1\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0012J,\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u001a2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/ApplyLightStateInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/light/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/LightStateGroup;", "lightStateGroup", "Lcom/tplinkra/iot/IOTRequest;", "Lcom/tplinkra/iot/devices/light/impl/TransitionLightStateRequest;", "U0", "", "X0", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "", "context", "Lcom/tplinkra/iot/IOTResponse;", "V0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "W0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/common/SetBrightnessRequest;", "S0", "o0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightStateGroup;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "j", "Ldo/b;", "O", "T0", "Lzd0/a;", "m", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ApplyLightStateInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements com.tplink.hellotp.domain.device.light.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: ApplyLightStateInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/light/ApplyLightStateInteractorImpl$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: ApplyLightStateInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/light/ApplyLightStateInteractorImpl$b", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: ApplyLightStateInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/light/ApplyLightStateInteractorImpl$c", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {
        c(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyLightStateInteractorImpl(zd0.a appConfig) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    private final IOTRequest<SetBrightnessRequest> S0(DeviceContext deviceContext, LightState lightState) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(lightState != null ? lightState.getBrightness() : null);
        setBrightnessRequest.setTransitionPeriod(null);
        IOTRequest<SetBrightnessRequest> iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(setBrightnessRequest).build();
        j.g(iOTRequestBuild, "builder<SetBrightnessReq…\n                .build()");
        return iOTRequestBuild;
    }

    private final IOTRequest<TransitionLightStateRequest> U0(DeviceContext deviceContext, LightStateGroup lightStateGroup) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        int relayState = lightStateGroup.getRelayState();
        if (relayState == null) {
            relayState = 1;
        }
        transitionLightStateRequest.setRelayState(relayState);
        transitionLightStateRequest.setLightStateGroup(lightStateGroup);
        IOTRequest<TransitionLightStateRequest> iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(transitionLightStateRequest).build();
        j.g(iOTRequestBuild, "builder<TransitionLightS…\n                .build()");
        return iOTRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object V0(com.tplinkra.iot.devices.DeviceContext r5, com.tplinkra.iot.devices.common.LightState r6, java.lang.String r7, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<?>> r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$executeForBulbs$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$executeForBulbs$1 r0 = (com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$executeForBulbs$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$executeForBulbs$1 r0 = new com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$executeForBulbs$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.L$2
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.L$1
            r6 = r5
            com.tplinkra.iot.devices.common.LightState r6 = (com.tplinkra.iot.devices.common.LightState) r6
            java.lang.Object r5 = r0.L$0
            com.tplinkra.iot.devices.DeviceContext r5 = (com.tplinkra.iot.devices.DeviceContext) r5
            pf0.g.b(r8)
            goto L79
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            pf0.g.b(r8)
            com.tplink.hellotp.util.b$b r8 = com.tplink.hellotp.util.b.a()
            com.tplink.hellotp.util.b$b r8 = r8.g(r5)
            zd0.a r2 = r4.appConfig
            com.tplinkra.iot.UserContext r2 = td0.c.o(r2)
            com.tplink.hellotp.util.b$b r8 = r8.j(r2)
            r2 = 0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.a.a(r2)
            com.tplink.hellotp.util.b$b r8 = r8.i(r2)
            com.tplink.hellotp.util.b r8 = r8.f()
            com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$b r2 = new com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$b
            r2.<init>(r8)
            com.tplinkra.iot.IOTRequest r8 = r4.T0(r5, r6)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r8 = r4.p(r8, r2, r0)
            if (r8 != r1) goto L79
            return r1
        L79:
            com.tplinkra.iot.IOTResponse r8 = (com.tplinkra.iot.IOTResponse) r8
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L84
            com.tplink.hellotp.tpanalytics.AnalyticsUtil.m(r5, r6, r8, r7)
        L84:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl.V0(com.tplinkra.iot.devices.DeviceContext, com.tplinkra.iot.devices.common.LightState, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object W0(DeviceContext deviceContext, LightState lightState, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return p(S0(deviceContext, lightState), new c(com.tplink.hellotp.util.b.a().g(deviceContext).j(td0.c.o(this.appConfig)).i(kotlin.coroutines.jvm.internal.a.a(false)).f()), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean X0(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
        return deviceTypeFrom == DeviceType.SMART_DIMMER || (deviceTypeFrom == DeviceType.SMART_PLUG && j.c(DeviceRegistry.SmartPlug.KP405, deviceContext.getModel()));
    }

    @Override // com.tplink.hellotp.domain.device.light.a
    public p000do.b<IOTResponse<?>> O(DeviceContext deviceContext, LightState lightState, String context) {
        j.h(deviceContext, "deviceContext");
        j.h(lightState, "lightState");
        return io.b.b(M0(), null, null, new ApplyLightStateInteractorImpl$executeCompat$1(this, deviceContext, lightState, context, null), 3, null);
    }

    public IOTRequest<TransitionLightStateRequest> T0(DeviceContext deviceContext, LightState lightState) {
        Integer numValueOf;
        j.h(deviceContext, "deviceContext");
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(f.h(lightState) ? LightMode.CIRCADIAN : LightMode.NORMAL);
        if (lightState == null || (numValueOf = lightState.getTransitionPeriod()) == null) {
            numValueOf = Integer.valueOf(BR.onBoardingViewModel);
        }
        transitionLightStateRequest.setTransitionPeriod(numValueOf);
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setRelayState((lightState != null ? lightState.getRelayState() : null) != null ? lightState.getRelayState() : 1);
        if (lightState != null) {
            if (lightState.getBrightness() != null) {
                transitionLightStateRequest.setBrightness(lightState.getBrightness());
            }
            if (f.p(lightState)) {
                transitionLightStateRequest.setColorTemperature(lightState.getColorTemperature());
                transitionLightStateRequest.setHue(0);
                transitionLightStateRequest.setSaturation(0);
            } else if (f.j(lightState)) {
                transitionLightStateRequest.setColorTemperature(0);
                transitionLightStateRequest.setHue(lightState.getHue());
                transitionLightStateRequest.setSaturation(lightState.getSaturation());
            } else if (f.n(deviceContext, lightState)) {
                transitionLightStateRequest.setColorTemperature(lightState.getColorTemperature());
                transitionLightStateRequest.setHue(lightState.getHue());
                transitionLightStateRequest.setSaturation(lightState.getSaturation());
            }
            transitionLightStateRequest.setStartIndex(lightState.getStartIndex());
            transitionLightStateRequest.setEndIndex(lightState.getEndIndex());
        }
        IOTRequest<TransitionLightStateRequest> iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(transitionLightStateRequest).build();
        j.g(iOTRequestBuild, "builder<TransitionLightS…\n                .build()");
        return iOTRequestBuild;
    }

    @Override // com.tplink.hellotp.domain.device.light.a
    public Object j(DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ApplyLightStateInteractorImpl$execute$3(this, deviceContext, lightState, str, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.device.light.a
    public Object o0(DeviceContext deviceContext, LightStateGroup lightStateGroup, String str, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return p(U0(deviceContext, lightStateGroup), new a(com.tplink.hellotp.util.b.a().g(deviceContext).j(td0.c.o(this.appConfig)).i(kotlin.coroutines.jvm.internal.a.a(false)).f()), cVar);
    }
}
