package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: CheckActivityZoneSetupInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl", f = "CheckActivityZoneSetupInteractor.kt", l = {60, 67, 76}, m = "isActivityZoneSetupNeeded")
final class CheckActivityZoneSetupInteractorImpl$isActivityZoneSetupNeeded$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckActivityZoneSetupInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckActivityZoneSetupInteractorImpl$isActivityZoneSetupNeeded$1(CheckActivityZoneSetupInteractorImpl checkActivityZoneSetupInteractorImpl, kotlin.coroutines.c<? super CheckActivityZoneSetupInteractorImpl$isActivityZoneSetupNeeded$1> cVar) {
        super(cVar);
        this.this$0 = checkActivityZoneSetupInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S0(null, this);
    }
}
