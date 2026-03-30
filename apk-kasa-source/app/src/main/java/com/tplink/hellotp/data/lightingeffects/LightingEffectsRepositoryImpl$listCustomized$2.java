package com.tplink.hellotp.data.lightingeffects;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import w8.e;
import yf0.p;

/* JADX INFO: compiled from: LightingEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl$listCustomized$2", f = "LightingEffectsRepository.kt", l = {107}, m = "invokeSuspend")
final class LightingEffectsRepositoryImpl$listCustomized$2 extends SuspendLambda implements p<j0, c<? super List<? extends CustomizedEffect>>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ e $filter;
    int label;
    final /* synthetic */ LightingEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightingEffectsRepositoryImpl$listCustomized$2(LightingEffectsRepositoryImpl lightingEffectsRepositoryImpl, CachePolicy.Type type, e eVar, c<? super LightingEffectsRepositoryImpl$listCustomized$2> cVar) {
        super(2, cVar);
        this.this$0 = lightingEffectsRepositoryImpl;
        this.$cachePolicyType = type;
        this.$filter = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new LightingEffectsRepositoryImpl$listCustomized$2(this.this$0, this.$cachePolicyType, this.$filter, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.data.lightingeffects.custom.c cVar = this.this$0.customizedEffectRepository;
            CachePolicy.Type type = this.$cachePolicyType;
            e eVar = this.$filter;
            this.label = 1;
            obj = cVar.i(type, eVar, this);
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
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super List<? extends CustomizedEffect>> cVar) {
        return ((LightingEffectsRepositoryImpl$listCustomized$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
