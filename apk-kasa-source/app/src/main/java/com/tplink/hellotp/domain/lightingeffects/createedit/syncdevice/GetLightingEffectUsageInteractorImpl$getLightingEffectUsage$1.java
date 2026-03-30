package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl", f = "GetLightingEffectUsageInteractor.kt", l = {BR.macAddress}, m = DeviceLightingEffects.getLightingEffectUsage)
final class GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetLightingEffectUsageInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1(GetLightingEffectUsageInteractorImpl getLightingEffectUsageInteractorImpl, c<? super GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1> cVar) {
        super(cVar);
        this.this$0 = getLightingEffectUsageInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S0(null, null, this);
    }
}
