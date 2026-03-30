package com.tplink.hellotp.domain.device.light;

import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import td0.c;

/* JADX INFO: compiled from: GetLightStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\"\u0010#J%\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J%\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\tJ \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/GetLightStateInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/light/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "fromStorage", "Lcom/tplinkra/iot/devices/common/LightState;", "W0", "(Lcom/tplinkra/iot/devices/DeviceContext;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "X0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/IOTRequest;", "Lcom/tplinkra/iot/devices/light/impl/GetLightStateRequest;", "V0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "e", "Ldo/b;", "b", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "n", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "o", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GetLightStateInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final DeviceLightingEffectsHelper deviceLightingEffectsHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLightStateInteractorImpl(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.deviceLightingEffectsHelper = new DeviceLightingEffectsHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOTRequest<GetLightStateRequest> V0(DeviceContext deviceContext) {
        IOTContext iOTContextI = c.i(this.appConfig, deviceContext);
        IOTRequest<GetLightStateRequest> iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(new GetLightStateRequest()).build();
        j.g(iOTRequestBuild, "builder<GetLightStateReq…\n                .build()");
        return iOTRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object W0(DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super LightState> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetLightStateInteractorImpl$getLightState$2(deviceContext, z11, this, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object X0(DeviceContext deviceContext, kotlin.coroutines.c<? super LightState> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetLightStateInteractorImpl$getLightStateFromDevice$2(this, deviceContext, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.device.light.b
    public p000do.b<LightState> b(DeviceContext deviceContext, boolean fromStorage) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new GetLightStateInteractorImpl$executeCompat$1(this, deviceContext, fromStorage, null), 3, null);
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }

    @Override // com.tplink.hellotp.domain.device.light.b
    public Object e(DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super LightState> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetLightStateInteractorImpl$execute$2(this, deviceContext, z11, null), cVar);
    }
}
