package com.tplink.hellotp.features.lightingeffects.createedit;

import com.tplink.hellotp.domain.device.light.preset.a;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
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
@d(c = "com.tplink.hellotp.features.lightingeffects.createedit.CreateEditCustomEffectPresenter$restoreInitialState$1", f = "CreateEditCustomEffectPresenter.kt", l = {65}, m = "invokeSuspend")
final class CreateEditCustomEffectPresenter$restoreInitialState$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    int label;
    final /* synthetic */ CreateEditCustomEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomEffectPresenter$restoreInitialState$1(DeviceContext deviceContext, CreateEditCustomEffectPresenter createEditCustomEffectPresenter, c<? super CreateEditCustomEffectPresenter$restoreInitialState$1> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = createEditCustomEffectPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CreateEditCustomEffectPresenter$restoreInitialState$1(this.$deviceContext, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CreateEditCustomEffectPresenter createEditCustomEffectPresenter;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            DeviceContext deviceContext = this.$deviceContext;
            LightState lightState = this.this$0.initialLightState;
            CreateEditCustomEffectPresenter createEditCustomEffectPresenter2 = this.this$0;
            if (deviceContext != null && lightState != null) {
                r.a(CreateEditCustomEffectPresenter.f17971g, "restoreInitialState() - " + createEditCustomEffectPresenter2.initialLightState);
                com.tplink.hellotp.domain.device.light.preset.a aVar = createEditCustomEffectPresenter2.applyLightPresetInteractor;
                this.L$0 = createEditCustomEffectPresenter2;
                this.label = 1;
                Object objA = a.C0227a.a(aVar, deviceContext, lightState, null, this, 4, null);
                if (objA == objD) {
                    return objD;
                }
                createEditCustomEffectPresenter = createEditCustomEffectPresenter2;
                obj = objA;
            }
            return j.f86523a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        createEditCustomEffectPresenter = (CreateEditCustomEffectPresenter) this.L$0;
        g.b(obj);
        IOTResponse iOTResponse = (IOTResponse) obj;
        if (!td0.c.q(iOTResponse)) {
            r.g(CreateEditCustomEffectPresenter.f17971g, "restoreInitialState() - " + iOTResponse.getMsg());
        }
        createEditCustomEffectPresenter.initialLightState = null;
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((CreateEditCustomEffectPresenter$restoreInitialState$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
