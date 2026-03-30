package com.tplink.hellotp.domain.device.light.preset;

import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetPreferredStateResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SaveLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/SetPreferredStateResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl$saveLightStatePreset$2", f = "SaveLightPresetInteractor.kt", l = {122}, m = "invokeSuspend")
final class SaveLightPresetInteractorImpl$saveLightStatePreset$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<SetPreferredStateResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ LightState $lightState;
    int label;
    final /* synthetic */ SaveLightPresetInteractorImpl this$0;

    /* JADX INFO: compiled from: SaveLightPresetInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/light/preset/SaveLightPresetInteractorImpl$saveLightStatePreset$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SaveLightPresetInteractorImpl$saveLightStatePreset$2(SaveLightPresetInteractorImpl saveLightPresetInteractorImpl, DeviceContext deviceContext, LightState lightState, kotlin.coroutines.c<? super SaveLightPresetInteractorImpl$saveLightStatePreset$2> cVar) {
        super(2, cVar);
        this.this$0 = saveLightPresetInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$lightState = lightState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SaveLightPresetInteractorImpl$saveLightStatePreset$2(this.this$0, this.$deviceContext, this.$lightState, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            IOTRequest iOTRequestT0 = SaveLightPresetInteractorImpl.T0(this.this$0, this.$deviceContext, this.$lightState, null, 4, null);
            a aVar = new a(new b.C0358b().g(this.$deviceContext).j(td0.c.o(this.this$0.appConfig)).i(kotlin.coroutines.jvm.internal.a.a(true)).f());
            SaveLightPresetInteractorImpl saveLightPresetInteractorImpl = this.this$0;
            this.label = 1;
            obj = saveLightPresetInteractorImpl.p(iOTRequestT0, aVar, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return (IOTResponse) obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<SetPreferredStateResponse>> cVar) {
        return ((SaveLightPresetInteractorImpl$saveLightStatePreset$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
