package com.tplink.hellotp.domain.device.light.preset;

import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.devices.common.SetPreferredStateResponse;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: SaveLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020 ¢\u0006\u0004\b$\u0010%J)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\nR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/preset/SaveLightPresetInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/light/preset/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/SetPreferredStateResponse;", "W0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Lkotlin/coroutines/c;)Ljava/lang/Object;", "V0", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", MigrationParams.Trait.LIGHTING_EFFECT, "Lcom/tplinkra/iot/IOTRequest;", "Lcom/tplinkra/iot/devices/common/SetPreferredStateRequest;", "S0", "U0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "F0", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "n", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/device/light/b;", "o", "Lcom/tplink/hellotp/domain/device/light/b;", "getLightStateInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/device/light/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SaveLightPresetInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements c {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.b getLightStateInteractor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLightPresetInteractorImpl(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.device.light.b getLightStateInteractor) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(getLightStateInteractor, "getLightStateInteractor");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.getLightStateInteractor = getLightStateInteractor;
    }

    private final IOTRequest<SetPreferredStateRequest> S0(DeviceContext deviceContext, LightState lightState, DeviceLightingEffect lightingEffect) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        SetPreferredStateRequest setPreferredStateRequest = new SetPreferredStateRequest();
        setPreferredStateRequest.setLightState(lightState);
        setPreferredStateRequest.setLightingEffect(lightingEffect);
        IOTRequest<SetPreferredStateRequest> iOTRequestBuild = IOTRequest.builder().request(setPreferredStateRequest).iotContext(iOTContextI).build();
        j.g(iOTRequestBuild, "builder<SetPreferredStat…\n                .build()");
        return iOTRequestBuild;
    }

    static /* synthetic */ IOTRequest T0(SaveLightPresetInteractorImpl saveLightPresetInteractorImpl, DeviceContext deviceContext, LightState lightState, DeviceLightingEffect deviceLightingEffect, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lightState = null;
        }
        if ((i11 & 4) != 0) {
            deviceLightingEffect = null;
        }
        return saveLightPresetInteractorImpl.S0(deviceContext, lightState, deviceLightingEffect);
    }

    private final Object U0(DeviceContext deviceContext, kotlin.coroutines.c<? super LightState> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SaveLightPresetInteractorImpl$executeGetLightState$2(this, deviceContext, null), cVar);
    }

    private final Object V0(DeviceContext deviceContext, LightState lightState, kotlin.coroutines.c<? super IOTResponse<SetPreferredStateResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SaveLightPresetInteractorImpl$saveLightStatePreset$2(this, deviceContext, lightState, null), cVar);
    }

    private final Object W0(DeviceContext deviceContext, LightState lightState, kotlin.coroutines.c<? super IOTResponse<SetPreferredStateResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SaveLightPresetInteractorImpl$saveLightingEffectPreset$2(lightState, this, deviceContext, null), cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v4, types: [T, com.tplinkra.iot.devices.common.LightState] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.tplinkra.iot.devices.common.LightState] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    @Override // com.tplink.hellotp.domain.device.light.preset.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object F0(com.tplinkra.iot.devices.DeviceContext r8, com.tplinkra.iot.devices.common.LightState r9, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.common.SetPreferredStateResponse>> r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r10
            com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$execute$1 r0 = (com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$execute$1 r0 = new com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$execute$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            pf0.g.b(r10)
            goto Lad
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            pf0.g.b(r10)
            goto L99
        L3c:
            java.lang.Object r8 = r0.L$2
            r9 = r8
            com.tplinkra.iot.devices.common.LightState r9 = (com.tplinkra.iot.devices.common.LightState) r9
            java.lang.Object r8 = r0.L$1
            com.tplinkra.iot.devices.DeviceContext r8 = (com.tplinkra.iot.devices.DeviceContext) r8
            java.lang.Object r2 = r0.L$0
            com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl r2 = (com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl) r2
            pf0.g.b(r10)
            goto L60
        L4d:
            pf0.g.b(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r5
            java.lang.Object r10 = r7.U0(r8, r0)
            if (r10 != r1) goto L5f
            return r1
        L5f:
            r2 = r7
        L60:
            com.tplinkra.iot.devices.common.LightState r10 = (com.tplinkra.iot.devices.common.LightState) r10
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            r5.element = r9
            if (r10 == 0) goto L7b
            r5.element = r10
            java.lang.Integer r6 = r9.getIndex()
            r10.setIndex(r6)
            T r10 = r5.element
            com.tplinkra.iot.devices.common.LightState r10 = (com.tplinkra.iot.devices.common.LightState) r10
            ae.f.q(r10, r9)
        L7b:
            T r9 = r5.element
            com.tplinkra.iot.devices.common.LightState r9 = (com.tplinkra.iot.devices.common.LightState) r9
            boolean r9 = ae.d.e(r9)
            r10 = 0
            if (r9 == 0) goto L9a
            T r9 = r5.element
            com.tplinkra.iot.devices.common.LightState r9 = (com.tplinkra.iot.devices.common.LightState) r9
            r0.L$0 = r10
            r0.L$1 = r10
            r0.L$2 = r10
            r0.label = r4
            java.lang.Object r10 = r2.W0(r8, r9, r0)
            if (r10 != r1) goto L99
            return r1
        L99:
            return r10
        L9a:
            T r9 = r5.element
            com.tplinkra.iot.devices.common.LightState r9 = (com.tplinkra.iot.devices.common.LightState) r9
            r0.L$0 = r10
            r0.L$1 = r10
            r0.L$2 = r10
            r0.label = r3
            java.lang.Object r10 = r2.V0(r8, r9, r0)
            if (r10 != r1) goto Lad
            return r1
        Lad:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl.F0(com.tplinkra.iot.devices.DeviceContext, com.tplinkra.iot.devices.common.LightState, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
        this.getLightStateInteractor.c(scope);
    }
}
