package com.tplink.hellotp.domain.device.light.preset;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: ApplyLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J5\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/preset/ApplyLightPresetInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/device/light/preset/a;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "", "context", "Lcom/tplinkra/iot/IOTResponse;", "", ExifInterface.LONGITUDE_WEST, "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "d0", "Lcom/tplink/hellotp/domain/device/light/a;", "l", "Lcom/tplink/hellotp/domain/device/light/a;", "applyLightStateInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "m", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "applyLightingEffectInteractor", "<init>", "(Lcom/tplink/hellotp/domain/device/light/a;Lcom/tplink/hellotp/domain/lightingeffects/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ApplyLightPresetInteractorImpl extends v8.a implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.a applyLightStateInteractor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor;

    public ApplyLightPresetInteractorImpl(com.tplink.hellotp.domain.device.light.a applyLightStateInteractor, com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor) {
        j.h(applyLightStateInteractor, "applyLightStateInteractor");
        j.h(applyLightingEffectInteractor, "applyLightingEffectInteractor");
        this.applyLightStateInteractor = applyLightStateInteractor;
        this.applyLightingEffectInteractor = applyLightingEffectInteractor;
    }

    @Override // com.tplink.hellotp.domain.device.light.preset.a
    public Object W(DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c<? super IOTResponse<? extends Object>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new ApplyLightPresetInteractorImpl$executePreset$2(lightState, this, deviceContext, str, null), cVar);
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.applyLightStateInteractor.c(scope);
        this.applyLightingEffectInteractor.c(scope);
    }

    @Override // com.tplink.hellotp.domain.device.light.preset.a
    public p000do.b<IOTResponse<?>> d0(DeviceContext deviceContext, LightState lightState, String context) {
        j.h(deviceContext, "deviceContext");
        j.h(lightState, "lightState");
        return io.b.b(M0(), null, null, new ApplyLightPresetInteractorImpl$executePresetCompat$1(this, deviceContext, lightState, context, null), 3, null);
    }
}
