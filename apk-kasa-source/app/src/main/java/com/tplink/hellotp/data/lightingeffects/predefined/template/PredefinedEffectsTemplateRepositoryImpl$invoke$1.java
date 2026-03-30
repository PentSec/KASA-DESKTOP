package com.tplink.hellotp.data.lightingeffects.predefined.template;

import com.tplinkra.iot.common.Request;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: PredefinedEffectsTemplateRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl", f = "PredefinedEffectsTemplateRepository.kt", l = {234}, m = "invoke")
final class PredefinedEffectsTemplateRepositoryImpl$invoke$1<T extends Request> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PredefinedEffectsTemplateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsTemplateRepositoryImpl$invoke$1(PredefinedEffectsTemplateRepositoryImpl predefinedEffectsTemplateRepositoryImpl, c<? super PredefinedEffectsTemplateRepositoryImpl$invoke$1> cVar) {
        super(cVar);
        this.this$0 = predefinedEffectsTemplateRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c1(null, this);
    }
}
