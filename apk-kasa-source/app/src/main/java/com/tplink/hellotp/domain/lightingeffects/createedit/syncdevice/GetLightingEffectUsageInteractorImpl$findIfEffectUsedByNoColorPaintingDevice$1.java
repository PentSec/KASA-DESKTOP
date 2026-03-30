package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl", f = "GetLightingEffectUsageInteractor.kt", l = {82}, m = "findIfEffectUsedByNoColorPaintingDevice")
final class GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetLightingEffectUsageInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1(GetLightingEffectUsageInteractorImpl getLightingEffectUsageInteractorImpl, c<? super GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1> cVar) {
        super(cVar);
        this.this$0 = getLightingEffectUsageInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e0(null, this);
    }
}
