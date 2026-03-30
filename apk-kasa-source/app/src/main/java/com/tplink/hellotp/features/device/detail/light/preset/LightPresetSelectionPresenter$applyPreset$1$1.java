package com.tplink.hellotp.features.device.detail.light.preset;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$applyPreset$1$1", f = "LightPresetSelectionPresenter.kt", l = {BR.relayEventSubject}, m = "invokeSuspend")
final class LightPresetSelectionPresenter$applyPreset$1$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $context;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ LightState $lightState;
    int label;
    final /* synthetic */ LightPresetSelectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightPresetSelectionPresenter$applyPreset$1$1(LightPresetSelectionPresenter lightPresetSelectionPresenter, DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c<? super LightPresetSelectionPresenter$applyPreset$1$1> cVar) {
        super(2, cVar);
        this.this$0 = lightPresetSelectionPresenter;
        this.$deviceContext = deviceContext;
        this.$lightState = lightState;
        this.$context = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LightPresetSelectionPresenter$applyPreset$1$1(this.this$0, this.$deviceContext, this.$lightState, this.$context, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.domain.device.light.preset.a aVar = this.this$0.applyLightPresetInteractor;
            DeviceContext deviceContext = this.$deviceContext;
            LightState lightState = this.$lightState;
            String str = this.$context;
            this.label = 1;
            obj = aVar.W(deviceContext, lightState, str, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        if (IOTUtils.Q((IOTResponse) obj)) {
            ae.f.t(this.$deviceContext, this.$lightState);
            this.this$0.getAppManager().i0(this.$deviceContext);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((LightPresetSelectionPresenter$applyPreset$1$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
