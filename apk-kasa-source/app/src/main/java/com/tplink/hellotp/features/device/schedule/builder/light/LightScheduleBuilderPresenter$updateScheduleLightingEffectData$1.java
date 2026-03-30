package com.tplink.hellotp.features.device.schedule.builder.light;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: LightScheduleBuilderPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.features.device.schedule.builder.light.LightScheduleBuilderPresenter", f = "LightScheduleBuilderPresenter.kt", l = {78, 81}, m = "updateScheduleLightingEffectData")
final class LightScheduleBuilderPresenter$updateScheduleLightingEffectData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LightScheduleBuilderPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightScheduleBuilderPresenter$updateScheduleLightingEffectData$1(LightScheduleBuilderPresenter lightScheduleBuilderPresenter, c<? super LightScheduleBuilderPresenter$updateScheduleLightingEffectData$1> cVar) {
        super(cVar);
        this.this$0 = lightScheduleBuilderPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N8(null, this);
    }
}
