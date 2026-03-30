package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model.ColorPreset;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ColorPresetSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionPresenter$applyColorPreset$1", f = "ColorPresetSectionPresenter.kt", l = {53}, m = "invokeSuspend")
final class ColorPresetSectionPresenter$applyColorPreset$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ ColorPreset $colorPreset;
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ColorPresetSectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ColorPresetSectionPresenter$applyColorPreset$1(DeviceContext deviceContext, ColorPresetSectionPresenter colorPresetSectionPresenter, ColorPreset colorPreset, kotlin.coroutines.c<? super ColorPresetSectionPresenter$applyColorPreset$1> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = colorPresetSectionPresenter;
        this.$colorPreset = colorPreset;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ColorPresetSectionPresenter$applyColorPreset$1(this.$deviceContext, this.this$0, this.$colorPreset, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        DeviceContext deviceContext;
        ColorPresetSectionPresenter colorPresetSectionPresenter;
        ColorPreset colorPreset;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
        } catch (Exception e11) {
            c cVar = (c) this.this$0.B8();
            if (cVar != null) {
                cVar.I6(new e.ErrorState(e11));
            }
        }
        if (i11 == 0) {
            pf0.g.b(obj);
            DeviceContext deviceContext2 = this.$deviceContext;
            if (deviceContext2 != null) {
                ColorPresetSectionPresenter colorPresetSectionPresenter2 = this.this$0;
                ColorPreset colorPreset2 = this.$colorPreset;
                com.tplink.hellotp.domain.device.light.a aVar = colorPresetSectionPresenter2.applyLightStateInteractor;
                LightState lightState = colorPreset2.getLightState();
                this.L$0 = colorPresetSectionPresenter2;
                this.L$1 = colorPreset2;
                this.L$2 = deviceContext2;
                this.label = 1;
                Object objJ = aVar.j(deviceContext2, lightState, "lighting_effects", this);
                if (objJ == objD) {
                    return objD;
                }
                deviceContext = deviceContext2;
                obj = objJ;
                colorPresetSectionPresenter = colorPresetSectionPresenter2;
                colorPreset = colorPreset2;
            }
            return j.f86523a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        deviceContext = (DeviceContext) this.L$2;
        colorPreset = (ColorPreset) this.L$1;
        colorPresetSectionPresenter = (ColorPresetSectionPresenter) this.L$0;
        pf0.g.b(obj);
        IOTUtils.a((IOTResponse) obj);
        ae.f.t(deviceContext, colorPreset.getLightState());
        c cVar2 = (c) colorPresetSectionPresenter.B8();
        if (cVar2 != null) {
            cVar2.I6(e.C0308e.f18210a);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((ColorPresetSectionPresenter$applyColorPreset$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
