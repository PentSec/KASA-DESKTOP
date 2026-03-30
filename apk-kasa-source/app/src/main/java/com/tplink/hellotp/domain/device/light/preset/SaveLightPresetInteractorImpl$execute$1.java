package com.tplink.hellotp.domain.device.light.preset;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: SaveLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl", f = "SaveLightPresetInteractor.kt", l = {58, 67, 69}, m = "execute")
final class SaveLightPresetInteractorImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveLightPresetInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SaveLightPresetInteractorImpl$execute$1(SaveLightPresetInteractorImpl saveLightPresetInteractorImpl, kotlin.coroutines.c<? super SaveLightPresetInteractorImpl$execute$1> cVar) {
        super(cVar);
        this.this$0 = saveLightPresetInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.F0(null, null, this);
    }
}
