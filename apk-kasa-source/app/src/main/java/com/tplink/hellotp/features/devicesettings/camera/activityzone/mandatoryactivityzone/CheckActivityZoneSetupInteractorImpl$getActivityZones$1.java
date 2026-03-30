package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: CheckActivityZoneSetupInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl", f = "CheckActivityZoneSetupInteractor.kt", l = {112}, m = "getActivityZones")
final class CheckActivityZoneSetupInteractorImpl$getActivityZones$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckActivityZoneSetupInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckActivityZoneSetupInteractorImpl$getActivityZones$1(CheckActivityZoneSetupInteractorImpl checkActivityZoneSetupInteractorImpl, kotlin.coroutines.c<? super CheckActivityZoneSetupInteractorImpl$getActivityZones$1> cVar) {
        super(cVar);
        this.this$0 = checkActivityZoneSetupInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Q0(null, null, this);
    }
}
