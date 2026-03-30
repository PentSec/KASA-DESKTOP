package com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartModeBackgroundInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2", f = "SmartModeBackgroundInteractor.kt", l = {96, 97, 98}, m = "invokeSuspend")
final class SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ SmartModeBackgroundInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2(SmartModeBackgroundInteractorImpl smartModeBackgroundInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2> cVar) {
        super(2, cVar);
        this.this$0 = smartModeBackgroundInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2(this.this$0, this.$deviceContext, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            pf0.g.b(r6)
            goto L4f
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            pf0.g.b(r6)
            goto L42
        L21:
            pf0.g.b(r6)
            goto L35
        L25:
            pf0.g.b(r6)
            com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl r6 = r5.this$0
            com.tplinkra.iot.devices.DeviceContext r1 = r5.$deviceContext
            r5.label = r4
            java.lang.Object r6 = r6.S0(r1, r5)
            if (r6 != r0) goto L35
            return r0
        L35:
            com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl r6 = r5.this$0
            com.tplinkra.iot.devices.DeviceContext r1 = r5.$deviceContext
            r5.label = r3
            java.lang.Object r6 = r6.R0(r1, r5)
            if (r6 != r0) goto L42
            return r0
        L42:
            com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl r6 = r5.this$0
            com.tplinkra.iot.devices.DeviceContext r1 = r5.$deviceContext
            r5.label = r2
            java.lang.Object r6 = r6.Q0(r1, r5)
            if (r6 != r0) goto L4f
            return r0
        L4f:
            pf0.j r6 = pf0.j.f86523a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((SmartModeBackgroundInteractorImpl$doSmartModeBackgroundTasks$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
