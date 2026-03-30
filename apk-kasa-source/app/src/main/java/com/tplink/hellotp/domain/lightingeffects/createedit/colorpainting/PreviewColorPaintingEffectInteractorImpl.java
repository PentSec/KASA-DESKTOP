package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;
import pf0.f;

/* JADX INFO: compiled from: PreviewColorPaintingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/PreviewColorPaintingEffectInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/b;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "colorPaintingSegment", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/light/impl/TransitionLightStateResponse;", "z0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "effectId", "", "colorPaintingSegments", "", "editMode", "D0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/lightingeffects/b;", "m", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/device/light/a;", "n", "Lcom/tplink/hellotp/domain/device/light/a;", "applyLightStateInteractor", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "o", "Lpf0/f;", "getDeviceLightingEffectsHelper", "()Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/device/light/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreviewColorPaintingEffectInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.a applyLightStateInteractor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f deviceLightingEffectsHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewColorPaintingEffectInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.device.light.a applyLightStateInteractor) {
        super(null, 1, null);
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(applyLightStateInteractor, "applyLightStateInteractor");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.applyLightStateInteractor = applyLightStateInteractor;
        this.deviceLightingEffectsHelper = kotlin.b.b(new yf0.a<DeviceLightingEffectsHelper>() { // from class: com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.PreviewColorPaintingEffectInteractorImpl$deviceLightingEffectsHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceLightingEffectsHelper invoke() {
                return new DeviceLightingEffectsHelper();
            }
        });
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b
    public Object D0(DeviceContext deviceContext, String str, List<ColorPaintingSegment> list, boolean z11, kotlin.coroutines.c<? super IOTResponse<TransitionLightStateResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new PreviewColorPaintingEffectInteractorImpl$execute$4(list, this, deviceContext, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
        this.applyLightStateInteractor.c(scope);
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b
    public Object z0(DeviceContext deviceContext, ColorPaintingSegment colorPaintingSegment, kotlin.coroutines.c<? super IOTResponse<TransitionLightStateResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new PreviewColorPaintingEffectInteractorImpl$execute$2(colorPaintingSegment, this, deviceContext, null), cVar);
    }
}
