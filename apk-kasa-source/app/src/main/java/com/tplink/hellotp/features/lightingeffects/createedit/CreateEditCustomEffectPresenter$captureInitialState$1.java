package com.tplink.hellotp.features.lightingeffects.createedit;

import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditCustomEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.lightingeffects.createedit.CreateEditCustomEffectPresenter$captureInitialState$1", f = "CreateEditCustomEffectPresenter.kt", l = {42}, m = "invokeSuspend")
final class CreateEditCustomEffectPresenter$captureInitialState$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    int label;
    final /* synthetic */ CreateEditCustomEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomEffectPresenter$captureInitialState$1(DeviceContext deviceContext, CreateEditCustomEffectPresenter createEditCustomEffectPresenter, c<? super CreateEditCustomEffectPresenter$captureInitialState$1> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = createEditCustomEffectPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CreateEditCustomEffectPresenter$captureInitialState$1(this.$deviceContext, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CreateEditCustomEffectPresenter createEditCustomEffectPresenter;
        LightingEffectStateMeta lightingEffectState;
        LightState lightState;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            DeviceContext deviceContext = this.$deviceContext;
            if (deviceContext != null) {
                CreateEditCustomEffectPresenter createEditCustomEffectPresenter2 = this.this$0;
                if (createEditCustomEffectPresenter2.initialLightState == null) {
                    com.tplink.hellotp.domain.device.light.b bVar = createEditCustomEffectPresenter2.getLightStateInteractor;
                    this.L$0 = createEditCustomEffectPresenter2;
                    this.label = 1;
                    obj = bVar.e(deviceContext, false, this);
                    if (obj == objD) {
                        return objD;
                    }
                    createEditCustomEffectPresenter = createEditCustomEffectPresenter2;
                }
            }
            return j.f86523a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        createEditCustomEffectPresenter = (CreateEditCustomEffectPresenter) this.L$0;
        g.b(obj);
        LightState lightState2 = (LightState) obj;
        createEditCustomEffectPresenter.initialLightState = new LightState();
        if (lightState2 != null && (lightState = createEditCustomEffectPresenter.initialLightState) != null) {
            lightState.merge(lightState2);
        }
        LightState lightState3 = createEditCustomEffectPresenter.initialLightState;
        String id2 = (lightState3 == null || (lightingEffectState = lightState3.getLightingEffectState()) == null) ? null : lightingEffectState.getId();
        if (id2 == null || id2.length() == 0) {
            LightState lightState4 = createEditCustomEffectPresenter.initialLightState;
            if (lightState4 != null) {
                lightState4.setLightingEffectState(null);
            }
            LightState lightState5 = createEditCustomEffectPresenter.initialLightState;
            if (lightState5 != null) {
                lightState5.setMode(LightMode.NORMAL);
            }
        }
        r.a(CreateEditCustomEffectPresenter.f17971g, "captureInitialState() - " + createEditCustomEffectPresenter.initialLightState);
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((CreateEditCustomEffectPresenter$captureInitialState$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
