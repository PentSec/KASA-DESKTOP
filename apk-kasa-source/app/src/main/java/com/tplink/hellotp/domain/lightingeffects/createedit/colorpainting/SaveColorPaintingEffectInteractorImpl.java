package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.LightStateGroup;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;
import pf0.f;

/* JADX INFO: compiled from: SaveColorPaintingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010#J+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J1\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/SaveColorPaintingEffectInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/c;", "", "effectId", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/UpdateCustomizedEffectResponse;", "T0", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "Q0", "(Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lpf0/j;", "S0", "inputData", "", "editMode", "d", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/hellotp/data/lightingeffects/b;", "l", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "m", "Lpf0/f;", "R0", "()Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SaveColorPaintingEffectInteractorImpl extends v8.a implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final f deviceLightingEffectsHelper;

    public SaveColorPaintingEffectInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.deviceLightingEffectsHelper = kotlin.b.b(new yf0.a<DeviceLightingEffectsHelper>() { // from class: com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.SaveColorPaintingEffectInteractorImpl$deviceLightingEffectsHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceLightingEffectsHelper invoke() {
                return new DeviceLightingEffectsHelper();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Q0(CustomEffectViewModelData customEffectViewModelData, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar) {
        List<ColorPaintingSegment> listC = customEffectViewModelData.c();
        ArrayList arrayList = new ArrayList(s.s(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((ColorPaintingSegment) it.next()).getLightState());
        }
        DeviceLightingEffect deviceLightingEffectConvertToStaticEffect = R0().convertToStaticEffect(LightStateGroup.builder().relayState(kotlin.coroutines.jvm.internal.a.b(1)).lightStates(arrayList).build());
        CustomizedEffect customEffect = CustomizedEffect.builder().colorRegistry(deviceLightingEffectConvertToStaticEffect.getColorRegistry()).customization(deviceLightingEffectConvertToStaticEffect.getCustomization()).expansionStrategy(deviceLightingEffectConvertToStaticEffect.getExpansionStrategy()).segments(deviceLightingEffectConvertToStaticEffect.getSegments()).type(deviceLightingEffectConvertToStaticEffect.getType()).settings(deviceLightingEffectConvertToStaticEffect.getSettings()).build();
        j.g(customEffect, "customEffect");
        S0(customEffect, customEffectViewModelData.getName());
        AbstractLightingEffect abstractLightingEffectM = com.tplink.hellotp.domain.lightingeffects.c.m(customEffect);
        j.f(abstractLightingEffectM, "null cannot be cast to non-null type com.tplinkra.lightingeffects.model.CustomizedEffect");
        return this.lightingEffectsRepository.m((CustomizedEffect) abstractLightingEffectM, cVar);
    }

    private final DeviceLightingEffectsHelper R0() {
        return (DeviceLightingEffectsHelper) this.deviceLightingEffectsHelper.getValue();
    }

    private final void S0(CustomizedEffect customizedEffect, String str) {
        customizedEffect.setMeta(LightingEffectMeta.builder().alias(str).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object T0(java.lang.String r11, com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData r12, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectResponse>> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.SaveColorPaintingEffectInteractorImpl.T0(java.lang.String, com.tplink.hellotp.domain.lightingeffects.createedit.a, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c
    public Object d(String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SaveColorPaintingEffectInteractorImpl$execute$2(z11, this, str, customEffectViewModelData, null), cVar);
    }
}
