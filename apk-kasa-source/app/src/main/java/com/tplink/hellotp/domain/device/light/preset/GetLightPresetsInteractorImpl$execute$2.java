package com.tplink.hellotp.domain.device.light.preset;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/iot/devices/common/LightState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl$execute$2", f = "GetLightPresetsInteractor.kt", l = {59, 67}, m = "invokeSuspend")
final class GetLightPresetsInteractorImpl$execute$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super List<? extends LightState>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $fromStorage;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GetLightPresetsInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightPresetsInteractorImpl$execute$2(boolean z11, DeviceContext deviceContext, GetLightPresetsInteractorImpl getLightPresetsInteractorImpl, kotlin.coroutines.c<? super GetLightPresetsInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.$fromStorage = z11;
        this.$deviceContext = deviceContext;
        this.this$0 = getLightPresetsInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new GetLightPresetsInteractorImpl$execute$2(this.$fromStorage, this.$deviceContext, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r6.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r6.L$0
            java.util.List r3 = (java.util.List) r3
            pf0.g.b(r7)
            goto L5f
        L1a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L22:
            pf0.g.b(r7)
            goto L48
        L26:
            pf0.g.b(r7)
            boolean r7 = r6.$fromStorage
            if (r7 == 0) goto L3b
            com.tplinkra.iot.devices.DeviceContext r7 = r6.$deviceContext
            java.util.List r7 = ae.f.r(r7)
            if (r7 != 0) goto L5a
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L3b:
            com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl r7 = r6.this$0
            com.tplinkra.iot.devices.DeviceContext r1 = r6.$deviceContext
            r6.label = r3
            java.lang.Object r7 = com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl.Q0(r7, r1, r6)
            if (r7 != r0) goto L48
            return r0
        L48:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L5a
            com.tplinkra.iot.devices.DeviceContext r7 = r6.$deviceContext
            java.util.List r7 = ae.f.r(r7)
            if (r7 != 0) goto L5a
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L5a:
            java.util.Iterator r1 = r7.iterator()
            r3 = r7
        L5f:
            r7 = r6
        L60:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L86
            java.lang.Object r4 = r1.next()
            java.lang.String r5 = "presets"
            kotlin.jvm.internal.j.g(r4, r5)
            com.tplinkra.iot.devices.common.LightState r4 = (com.tplinkra.iot.devices.common.LightState) r4
            boolean r5 = ae.d.e(r4)
            if (r5 == 0) goto L60
            com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl r5 = r7.this$0
            r7.L$0 = r3
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r4 = com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl.R0(r5, r4, r7)
            if (r4 != r0) goto L60
            return r0
        L86:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super List<? extends LightState>> cVar) {
        return ((GetLightPresetsInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
