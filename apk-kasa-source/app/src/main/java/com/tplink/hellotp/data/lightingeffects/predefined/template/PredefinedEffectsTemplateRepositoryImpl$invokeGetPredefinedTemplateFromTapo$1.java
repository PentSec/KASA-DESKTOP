package com.tplink.hellotp.data.lightingeffects.predefined.template;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl", f = "PredefinedEffectsTemplateRepository.kt", l = {BR.visibleOfFloodLight}, m = "invokeGetPredefinedTemplateFromTapo")
final class PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PredefinedEffectsTemplateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1(PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl, c<? super PredefinedEffectsTemplateRepositoryImpl$invokeGetPredefinedTemplateFromTapo$1> cVar) {
        super(cVar);
        this.this$0 = predefinedEffectsTemplateRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d1(null, this);
    }
}
