package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lvd0/c;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$execute$2", f = "GetLightingEffectUsageInteractor.kt", l = {53}, m = "invokeSuspend")
final class GetLightingEffectUsageInteractorImpl$execute$2 extends SuspendLambda implements p<j0, c<? super IOTResponse<vd0.c>>, Object> {
    final /* synthetic */ String $targetId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GetLightingEffectUsageInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightingEffectUsageInteractorImpl$execute$2(GetLightingEffectUsageInteractorImpl getLightingEffectUsageInteractorImpl, String str, c<? super GetLightingEffectUsageInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.this$0 = getLightingEffectUsageInteractorImpl;
        this.$targetId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new GetLightingEffectUsageInteractorImpl$execute$2(this.this$0, this.$targetId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0061 -> B:15:0x0068). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L28
            if (r1 != r2) goto L20
            java.lang.Object r1 = r9.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r9.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r9.L$0
            java.util.List r4 = (java.util.List) r4
            pf0.g.b(r10)
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r9
            goto L68
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L28:
            pf0.g.b(r10)
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl r10 = r9.this$0
            java.util.List r10 = com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl.P0(r10)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r10 = r10.iterator()
            r4 = r1
            r1 = r10
            r10 = r9
        L42:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L90
            java.lang.Object r5 = r1.next()
            com.tplinkra.iot.devices.DeviceContext r5 = (com.tplinkra.iot.devices.DeviceContext) r5
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl r6 = r10.this$0
            java.lang.String r7 = r10.$targetId
            r10.L$0 = r4
            r10.L$1 = r3
            r10.L$2 = r1
            r10.label = r2
            java.lang.Object r5 = com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl.Q0(r6, r5, r7, r10)
            if (r5 != r0) goto L61
            return r0
        L61:
            r8 = r0
            r0 = r10
            r10 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r8
        L68:
            com.tplinkra.iot.IOTResponse r10 = (com.tplinkra.iot.IOTResponse) r10
            boolean r6 = com.tplinkra.iot.util.IOTUtils.Q(r10)
            if (r6 == 0) goto L87
            java.lang.Object r6 = r10.getData()
            com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse r6 = (com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse) r6
            java.lang.Integer r6 = r6.getUsed()
            if (r6 != 0) goto L7d
            goto L8a
        L7d:
            int r6 = r6.intValue()
            if (r6 != r2) goto L8a
            r5.add(r10)
            goto L8a
        L87:
            r4.add(r10)
        L8a:
            r10 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            r4 = r5
            goto L42
        L90:
            vd0.c r10 = new vd0.c
            r10.<init>()
            r10.c(r4)
            r10.d(r3)
            com.tplinkra.iot.IOTResponse$IOTResponseBuilder r0 = com.tplinkra.iot.IOTResponse.builder()
            com.tplinkra.iot.IOTResponseStatus r1 = com.tplinkra.iot.IOTResponseStatus.SUCCESS
            com.tplinkra.iot.IOTResponse$IOTResponseBuilder r0 = r0.status(r1)
            com.tplinkra.iot.IOTResponse$IOTResponseBuilder r10 = r0.data(r10)
            com.tplinkra.iot.IOTResponse r10 = r10.build()
            java.lang.String r0 = "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<com.tplink.sdk_shim.iot.multicommand.MultiCommandResponse>"
            kotlin.jvm.internal.j.f(r10, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<vd0.c>> cVar) {
        return ((GetLightingEffectUsageInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
