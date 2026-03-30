package com.tplink.hellotp.domain.device.light.preset;

import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\"\u0010#J#\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016J)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/preset/GetLightPresetsInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/light/preset/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplinkra/iot/devices/common/LightState;", "S0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", EnumAutoLightControlType.TYPE_PRESET, "Lpf0/j;", "T0", "(Lcom/tplinkra/iot/devices/common/LightState;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/j0;", "scope", "c", "", "fromStorage", "e", "(Lcom/tplinkra/iot/devices/DeviceContext;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "b", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "n", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "o", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GetLightPresetsInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final DeviceLightingEffectsHelper deviceLightingEffectsHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLightPresetsInteractorImpl(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.deviceLightingEffectsHelper = new DeviceLightingEffectsHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object S0(DeviceContext deviceContext, kotlin.coroutines.c<? super List<? extends LightState>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2(this, deviceContext, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:13:0x0035, B:49:0x00e0, B:51:0x00e4, B:53:0x00fb, B:55:0x0103, B:56:0x011d, B:18:0x004f, B:39:0x00ab, B:41:0x00af, B:43:0x00bf, B:33:0x008e, B:35:0x0094, B:45:0x00c7), top: B:63:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4 A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:13:0x0035, B:49:0x00e0, B:51:0x00e4, B:53:0x00fb, B:55:0x0103, B:56:0x011d, B:18:0x004f, B:39:0x00ab, B:41:0x00af, B:43:0x00bf, B:33:0x008e, B:35:0x0094, B:45:0x00c7), top: B:63:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0103 A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:13:0x0035, B:49:0x00e0, B:51:0x00e4, B:53:0x00fb, B:55:0x0103, B:56:0x011d, B:18:0x004f, B:39:0x00ab, B:41:0x00af, B:43:0x00bf, B:33:0x008e, B:35:0x0094, B:45:0x00c7), top: B:63:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object T0(com.tplinkra.iot.devices.common.LightState r12, kotlin.coroutines.c<? super pf0.j> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl.T0(com.tplinkra.iot.devices.common.LightState, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.device.light.preset.b
    public p000do.b<List<LightState>> b(DeviceContext deviceContext, boolean fromStorage) {
        j.h(deviceContext, "deviceContext");
        return io.b.b(M0(), null, null, new GetLightPresetsInteractorImpl$executeCompat$1(this, deviceContext, fromStorage, null), 3, null);
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }

    @Override // com.tplink.hellotp.domain.device.light.preset.b
    public Object e(DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super List<? extends LightState>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetLightPresetsInteractorImpl$execute$2(z11, deviceContext, this, null), cVar);
    }
}
