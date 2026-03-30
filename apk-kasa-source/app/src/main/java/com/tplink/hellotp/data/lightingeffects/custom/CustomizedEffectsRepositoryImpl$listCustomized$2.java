package com.tplink.hellotp.data.lightingeffects.custom;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import w8.e;
import yf0.p;

/* JADX INFO: compiled from: CustomizedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$listCustomized$2", f = "CustomizedEffectsRepository.kt", l = {81, 83}, m = "invokeSuspend")
final class CustomizedEffectsRepositoryImpl$listCustomized$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super List<? extends CustomizedEffect>>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ e $filter;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CustomizedEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomizedEffectsRepositoryImpl$listCustomized$2(CustomizedEffectsRepositoryImpl customizedEffectsRepositoryImpl, e eVar, CachePolicy.Type type, kotlin.coroutines.c<? super CustomizedEffectsRepositoryImpl$listCustomized$2> cVar) {
        super(2, cVar);
        this.this$0 = customizedEffectsRepositoryImpl;
        this.$filter = eVar;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CustomizedEffectsRepositoryImpl$listCustomized$2(this.this$0, this.$filter, this.$cachePolicyType, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl$listCustomized$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super List<? extends CustomizedEffect>> cVar) {
        return ((CustomizedEffectsRepositoryImpl$listCustomized$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
