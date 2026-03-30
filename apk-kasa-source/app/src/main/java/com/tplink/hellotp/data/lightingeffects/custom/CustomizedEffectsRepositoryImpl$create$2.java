package com.tplink.hellotp.data.lightingeffects.custom;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CustomizedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/lightingeffects/impl/CreateCustomizedEffectResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$create$2", f = "CustomizedEffectsRepository.kt", l = {BR.tabIndex}, m = "invokeSuspend")
final class CustomizedEffectsRepositoryImpl$create$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>>, Object> {
    final /* synthetic */ CustomizedEffect $effect;
    int label;
    final /* synthetic */ CustomizedEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomizedEffectsRepositoryImpl$create$2(CustomizedEffectsRepositoryImpl customizedEffectsRepositoryImpl, CustomizedEffect customizedEffect, kotlin.coroutines.c<? super CustomizedEffectsRepositoryImpl$create$2> cVar) {
        super(2, cVar);
        this.this$0 = customizedEffectsRepositoryImpl;
        this.$effect = customizedEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CustomizedEffectsRepositoryImpl$create$2(this.this$0, this.$effect, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            CustomizedEffectsRepositoryImpl customizedEffectsRepositoryImpl = this.this$0;
            CustomizedEffect customizedEffect = this.$effect;
            this.label = 1;
            obj = customizedEffectsRepositoryImpl.Z0(customizedEffect, this);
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
        if (IOTUtils.Q(iOTResponse)) {
            Object data = iOTResponse.getData();
            CreateCustomizedEffectResponse createCustomizedEffectResponse = data instanceof CreateCustomizedEffectResponse ? (CreateCustomizedEffectResponse) data : null;
            CustomizedEffect effect = createCustomizedEffectResponse != null ? createCustomizedEffectResponse.getEffect() : null;
            if (effect != null) {
                CoroutinesCache coroutinesCacheB1 = this.this$0.b1();
                String id2 = effect.getId();
                kotlin.jvm.internal.j.g(id2, "it.id");
                coroutinesCacheB1.d(id2, effect);
            }
        }
        kotlin.jvm.internal.j.f(iOTResponse, "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse>");
        return iOTResponse;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<CreateCustomizedEffectResponse>> cVar) {
        return ((CustomizedEffectsRepositoryImpl$create$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
