package com.tplink.hellotp.features.lightingeffects.overview.predefined;

import com.tplink.hellotp.features.lightingeffects.overview.predefined.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PredefinedEffectsSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.overview.predefined.PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1", f = "PredefinedEffectsSectionPresenter.kt", l = {122}, m = "invokeSuspend")
final class PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContextImpl $deviceContextImpl;
    final /* synthetic */ PredefinedEffect $predefinedEffect;
    int label;
    final /* synthetic */ PredefinedEffectsSectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1(PredefinedEffectsSectionPresenter predefinedEffectsSectionPresenter, DeviceContextImpl deviceContextImpl, PredefinedEffect predefinedEffect, kotlin.coroutines.c<? super PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1> cVar) {
        super(2, cVar);
        this.this$0 = predefinedEffectsSectionPresenter;
        this.$deviceContextImpl = deviceContextImpl;
        this.$predefinedEffect = predefinedEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1(this.this$0, this.$deviceContextImpl, this.$predefinedEffect, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                com.tplink.hellotp.domain.lightingeffects.a aVar = this.this$0.applyLightingEffectInteractor;
                DeviceContextImpl deviceContextImpl = this.$deviceContextImpl;
                PredefinedEffect predefinedEffect = this.$predefinedEffect;
                this.label = 1;
                obj = aVar.J0(deviceContextImpl, predefinedEffect, "lighting_effects", this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            IOTResponse iOTResponse = (IOTResponse) obj;
            if (!ae.f.a(this.$deviceContextImpl, iOTResponse)) {
                IOTUtils.a(iOTResponse);
            }
            b bVar = (b) this.this$0.B8();
            if (bVar != null) {
                bVar.eb(d.i.f18306a);
            }
        } catch (Exception e11) {
            r.b(PredefinedEffectsSectionPresenter.INSTANCE.a(), r.d(e11));
            this.this$0.deviceRateLimiter.b();
            b bVar2 = (b) this.this$0.B8();
            if (bVar2 != null) {
                bVar2.eb(new d.ErrorState(e11));
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
