package com.tplink.hellotp.domain.lightingeffects;

import ae.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import com.tplinkra.iot.devices.light.impl.ApplyPresetRequest;
import com.tplinkra.iot.devices.light.impl.ApplyPresetResponse;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010*\u001a\u00020%\u0012\u0006\u00100\u001a\u00020+\u0012\u0006\u00104\u001a\u000201¢\u0006\u0004\b9\u0010:J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tH\u0002J \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J2\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J3\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J3\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006;"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/ApplyLightingEffectInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", MigrationParams.Trait.LIGHTING_EFFECT, "Lpf0/j;", "c1", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "b1", "Lcom/tplinkra/iot/IOTRequest;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectRequest;", "X0", "Lcom/tplinkra/iot/devices/light/impl/ApplyPresetRequest;", "iotRequest", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/light/impl/ApplyPresetResponse;", "Y0", "(Lcom/tplinkra/iot/IOTRequest;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", FirebaseAnalytics.Param.INDEX, "W0", "iotResponse", "", "context", "a1", "Lkotlinx/coroutines/j0;", "scope", "c", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectResponse;", "j", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "J0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "m", "Lzd0/a;", "Z0", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "n", "Lcom/tplink/hellotp/model/AppManager;", "getAppManager", "()Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplink/hellotp/data/lightingeffects/b;", "o", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "p", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;Lcom/tplink/hellotp/data/lightingeffects/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ApplyLightingEffectInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final DeviceLightingEffectsHelper deviceLightingEffectsHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyLightingEffectInteractorImpl(zd0.a appConfig, AppManager appManager, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.appConfig = appConfig;
        this.appManager = appManager;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.deviceLightingEffectsHelper = new DeviceLightingEffectsHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOTRequest<ApplyPresetRequest> W0(DeviceContext deviceContext, int index) {
        ApplyPresetRequest applyPresetRequest = new ApplyPresetRequest();
        applyPresetRequest.setIndex(Integer.valueOf(index));
        IOTRequest<ApplyPresetRequest> iOTRequestBuild = IOTRequest.builder().request(applyPresetRequest).iotContext(td0.c.i(this.appConfig, deviceContext)).build();
        j.g(iOTRequestBuild, "builder<ApplyPresetReque…\n                .build()");
        return iOTRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOTRequest<ExecuteLightingEffectRequest> X0(DeviceContext deviceContext, DeviceLightingEffect lightingEffect) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        ExecuteLightingEffectRequest executeLightingEffectRequest = new ExecuteLightingEffectRequest();
        executeLightingEffectRequest.setLightingEffect(lightingEffect);
        IOTRequest<ExecuteLightingEffectRequest> iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(executeLightingEffectRequest).build();
        j.g(iOTRequestBuild, "builder<ExecuteLightingE…\n                .build()");
        return iOTRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Y0(IOTRequest<ApplyPresetRequest> iOTRequest, kotlin.coroutines.c<? super IOTResponse<ApplyPresetResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ApplyLightingEffectInteractorImpl$executeByPresetIndex$2(iOTRequest, this, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a1(DeviceContext deviceContext, DeviceLightingEffect deviceLightingEffect, IOTResponse<?> iOTResponse, String str) {
        LightingEffectMeta meta;
        com.tplink.hellotp.tpanalytics.b bVarH = com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, DeviceLightingEffects.executeLightingEffect).e("value", (deviceLightingEffect == null || (meta = deviceLightingEffect.getMeta()) == null) ? null : meta.getAlias()).e("value_3", deviceLightingEffect != null ? deviceLightingEffect.getId() : null).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", str).g(AnalyticsUtil.a(deviceContext)).h();
        boolean z11 = false;
        if (deviceLightingEffect != null && c.j(deviceLightingEffect)) {
            z11 = true;
        }
        if (z11) {
            bVarH.a("value_2", "static");
        } else {
            bVarH.a("value_2", deviceLightingEffect != null ? deviceLightingEffect.getSourceType() : null);
        }
        com.tplink.hellotp.tpanalytics.a.c(bVarH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceLightingEffect b1(AbstractLightingEffect lightingEffect) {
        return lightingEffect instanceof PredefinedEffect ? c.t((PredefinedEffect) lightingEffect) : lightingEffect instanceof CustomizedEffect ? c.s((CustomizedEffect) lightingEffect) : lightingEffect instanceof DeviceLightingEffect ? (DeviceLightingEffect) lightingEffect : c.r(lightingEffect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c1(DeviceContext deviceContext, DeviceLightingEffect deviceLightingEffect) {
        String id2 = deviceLightingEffect.getId();
        boolean z11 = true;
        if (id2 != null && id2.length() != 0) {
            z11 = false;
        }
        if (z11) {
            r.g(a.INSTANCE.a(), "Do not update state when id is not present");
            return;
        }
        LightState lightStateS = f.s(deviceContext);
        if (lightStateS != null) {
            lightStateS.setRelayState(1);
            LightingEffectStateMeta lightingEffectMeta = this.deviceLightingEffectsHelper.convertLightingEffectStateMeta(deviceLightingEffect);
            if (lightingEffectMeta != null) {
                j.g(lightingEffectMeta, "lightingEffectMeta");
                lightingEffectMeta.setOnOff(1);
                lightStateS.setLightingEffectState(lightingEffectMeta);
            }
            this.appManager.i0(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.a
    public Object J0(DeviceContext deviceContext, AbstractLightingEffect abstractLightingEffect, String str, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ApplyLightingEffectInteractorImpl$execute$4(deviceContext, this, abstractLightingEffect, str, null), cVar);
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final zd0.a getAppConfig() {
        return this.appConfig;
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.a
    public Object j(DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ApplyLightingEffectInteractorImpl$execute$2(lightState, this, deviceContext, str, null), cVar);
    }
}
