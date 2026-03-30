package com.tplink.iot.kasadevices.kasatrv.view;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1", f = "KasaTRVKe110DetailActivity.kt", l = {1105, 1110}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaTRVKe110DetailActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1(this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0099 A[RETURN] */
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
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 == r4) goto Lf
            if (r1 != r2) goto L14
        Lf:
            pf0.g.b(r7)     // Catch: java.lang.Exception -> Lab
            goto L9a
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            pf0.g.b(r7)
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r7 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.Utils.extension.l.x(r7, r3, r4, r3)     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r7 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r7 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ci(r7)     // Catch: java.lang.Exception -> Lab
            r1 = 0
            if (r7 == 0) goto L34
            boolean r7 = r7.getBoost()     // Catch: java.lang.Exception -> Lab
            if (r7 != r4) goto L34
            r1 = r4
        L34:
            if (r1 != 0) goto L87
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r7 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r1 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ci(r7)     // Catch: java.lang.Exception -> Lab
            com.tplink.libtapoiotnetwork.enumerate.EnumTRVState r5 = com.tplink.libtapoiotnetwork.enumerate.EnumTRVState.BOOST     // Catch: java.lang.Exception -> Lab
            boolean r7 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.pi(r7, r1, r5)     // Catch: java.lang.Exception -> Lab
            if (r7 == 0) goto L45
            goto L87
        L45:
            com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams r7 = new com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams     // Catch: java.lang.Exception -> Lab
            r7.<init>()     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r1 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r1 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ci(r1)     // Catch: java.lang.Exception -> Lab
            if (r1 == 0) goto L5b
            int r1 = r1.getTargetTemp()     // Catch: java.lang.Exception -> Lab
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.a.b(r1)     // Catch: java.lang.Exception -> Lab
            goto L5c
        L5b:
            r1 = r3
        L5c:
            r7.setTargetTemp(r1)     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r1 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r1 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ci(r1)     // Catch: java.lang.Exception -> Lab
            if (r1 == 0) goto L70
            boolean r1 = r1.isFrostProtectionOn()     // Catch: java.lang.Exception -> Lab
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.a.a(r1)     // Catch: java.lang.Exception -> Lab
            goto L71
        L70:
            r1 = r3
        L71:
            r7.setFrostProtectionOn(r1)     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r1 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel r1 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ei(r1)     // Catch: java.lang.Exception -> Lab
            ze0.a r7 = r1.s3(r7)     // Catch: java.lang.Exception -> Lab
            r6.label = r2     // Catch: java.lang.Exception -> Lab
            java.lang.Object r7 = kotlinx.coroutines.rx2.RxAwaitKt.a(r7, r6)     // Catch: java.lang.Exception -> Lab
            if (r7 != r0) goto L9a
            return r0
        L87:
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r7 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel r7 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ei(r7)     // Catch: java.lang.Exception -> Lab
            ze0.a r7 = r7.r3()     // Catch: java.lang.Exception -> Lab
            r6.label = r4     // Catch: java.lang.Exception -> Lab
            java.lang.Object r7 = kotlinx.coroutines.rx2.RxAwaitKt.a(r7, r6)     // Catch: java.lang.Exception -> Lab
            if (r7 != r0) goto L9a
            return r0
        L9a:
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r7 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r7 = com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ci(r7)     // Catch: java.lang.Exception -> Lab
            if (r7 == 0) goto La7
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r0 = r6.this$0     // Catch: java.lang.Exception -> Lab
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.ni(r0, r7)     // Catch: java.lang.Exception -> Lab
        La7:
            com.tplink.iot.Utils.extension.l.j()     // Catch: java.lang.Exception -> Lab
            goto Lb0
        Lab:
            com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity r7 = r6.this$0
            com.tplink.iot.Utils.extension.l.l(r7, r3, r4, r3)
        Lb0:
            pf0.j r7 = pf0.j.f86523a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
