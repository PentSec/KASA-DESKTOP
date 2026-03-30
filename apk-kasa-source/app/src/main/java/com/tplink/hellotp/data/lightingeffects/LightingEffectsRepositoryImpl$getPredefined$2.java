package com.tplink.hellotp.data.lightingeffects;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightingEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl$getPredefined$2", f = "LightingEffectsRepository.kt", l = {79}, m = "invokeSuspend")
final class LightingEffectsRepositoryImpl$getPredefined$2 extends SuspendLambda implements p<j0, c<? super PredefinedEffect>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ String $id;
    final /* synthetic */ String $name;
    int label;
    final /* synthetic */ LightingEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightingEffectsRepositoryImpl$getPredefined$2(LightingEffectsRepositoryImpl lightingEffectsRepositoryImpl, String str, String str2, CachePolicy.Type type, c<? super LightingEffectsRepositoryImpl$getPredefined$2> cVar) {
        super(2, cVar);
        this.this$0 = lightingEffectsRepositoryImpl;
        this.$id = str;
        this.$name = str2;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new LightingEffectsRepositoryImpl$getPredefined$2(this.this$0, this.$id, this.$name, this.$cachePolicyType, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.data.lightingeffects.predefined.a aVar = this.this$0.predefinedEffectsRepository;
            String str = this.$id;
            String str2 = this.$name;
            CachePolicy.Type type = this.$cachePolicyType;
            this.label = 1;
            obj = aVar.g(str, str2, type, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super PredefinedEffect> cVar) {
        return ((LightingEffectsRepositoryImpl$getPredefined$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
