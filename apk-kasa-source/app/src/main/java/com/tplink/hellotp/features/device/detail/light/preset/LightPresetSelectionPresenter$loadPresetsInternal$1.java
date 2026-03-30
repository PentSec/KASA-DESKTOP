package com.tplink.hellotp.features.device.detail.light.preset;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: LightPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter", f = "LightPresetSelectionPresenter.kt", l = {71}, m = "loadPresetsInternal")
final class LightPresetSelectionPresenter$loadPresetsInternal$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LightPresetSelectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightPresetSelectionPresenter$loadPresetsInternal$1(LightPresetSelectionPresenter lightPresetSelectionPresenter, kotlin.coroutines.c<? super LightPresetSelectionPresenter$loadPresetsInternal$1> cVar) {
        super(cVar);
        this.this$0 = lightPresetSelectionPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.M8(null, false, this);
    }
}
