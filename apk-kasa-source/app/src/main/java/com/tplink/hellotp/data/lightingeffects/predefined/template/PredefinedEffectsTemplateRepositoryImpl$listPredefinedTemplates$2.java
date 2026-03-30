package com.tplink.hellotp.data.lightingeffects.predefined.template;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2", f = "PredefinedEffectsTemplateRepository.kt", l = {BR.name, BR.onClickListener}, m = "invokeSuspend")
final class PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2 extends SuspendLambda implements p<j0, c<? super List<? extends PredefinedEffectTemplate>>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    int label;
    final /* synthetic */ PredefinedEffectsTemplateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2(PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl, CachePolicy.Type type, c<? super PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2> cVar) {
        super(2, cVar);
        this.this$0 = predefinedEffectsTemplateRepositoryImpl;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2(this.this$0, this.$cachePolicyType, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super List<? extends PredefinedEffectTemplate>> cVar) {
        return ((PredefinedEffectsTemplateRepositoryImpl$listPredefinedTemplates$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
