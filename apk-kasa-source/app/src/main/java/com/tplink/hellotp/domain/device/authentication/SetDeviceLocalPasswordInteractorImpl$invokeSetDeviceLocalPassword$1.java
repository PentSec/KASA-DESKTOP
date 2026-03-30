package com.tplink.hellotp.domain.device.authentication;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: SetDeviceLocalPasswordInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl", f = "SetDeviceLocalPasswordInteractor.kt", l = {121}, m = "invokeSetDeviceLocalPassword")
final class SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SetDeviceLocalPasswordInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1(SetDeviceLocalPasswordInteractorImpl setDeviceLocalPasswordInteractorImpl, c<? super SetDeviceLocalPasswordInteractorImpl$invokeSetDeviceLocalPassword$1> cVar) {
        super(cVar);
        this.this$0 = setDeviceLocalPasswordInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.V0(null, null, this);
    }
}
