package com.tplink.hellotp.domain.device.light.preset;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SaveLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/devices/common/LightState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$executeGetLightState$2", f = "SaveLightPresetInteractor.kt", l = {BR.memoriesFilterViewModel}, m = "invokeSuspend")
final class SaveLightPresetInteractorImpl$executeGetLightState$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super LightState>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ SaveLightPresetInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SaveLightPresetInteractorImpl$executeGetLightState$2(SaveLightPresetInteractorImpl saveLightPresetInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SaveLightPresetInteractorImpl$executeGetLightState$2> cVar) {
        super(2, cVar);
        this.this$0 = saveLightPresetInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SaveLightPresetInteractorImpl$executeGetLightState$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                com.tplink.hellotp.domain.device.light.b bVar = this.this$0.getLightStateInteractor;
                DeviceContext deviceContext = this.$deviceContext;
                this.label = 1;
                obj = bVar.e(deviceContext, false, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return obj;
        } catch (Exception e11) {
            r.b(c.INSTANCE.a(), r.d(e11));
            return null;
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super LightState> cVar) {
        return ((SaveLightPresetInteractorImpl$executeGetLightState$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
