package com.tplink.hellotp.domain.device.authentication;

import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SetDeviceLocalPasswordInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lvd0/c;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$execute$2", f = "SetDeviceLocalPasswordInteractor.kt", l = {78}, m = "invokeSuspend")
final class SetDeviceLocalPasswordInteractorImpl$execute$2 extends SuspendLambda implements p<j0, c<? super IOTResponse<vd0.c>>, Object> {
    final /* synthetic */ String $rawPassword;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SetDeviceLocalPasswordInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SetDeviceLocalPasswordInteractorImpl$execute$2(String str, SetDeviceLocalPasswordInteractorImpl setDeviceLocalPasswordInteractorImpl, c<? super SetDeviceLocalPasswordInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.$rawPassword = str;
        this.this$0 = setDeviceLocalPasswordInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new SetDeviceLocalPasswordInteractorImpl$execute$2(this.$rawPassword, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008d -> B:24:0x0095). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<vd0.c>> cVar) {
        return ((SetDeviceLocalPasswordInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
