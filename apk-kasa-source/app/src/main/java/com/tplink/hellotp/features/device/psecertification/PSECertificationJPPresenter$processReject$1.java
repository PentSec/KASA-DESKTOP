package com.tplink.hellotp.features.device.psecertification;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PSECertificationJPPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter$processReject$1", f = "PSECertificationJPPresenter.kt", l = {60}, m = "invokeSuspend")
final class PSECertificationJPPresenter$processReject$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $deviceId;
    int label;
    final /* synthetic */ PSECertificationJPPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PSECertificationJPPresenter$processReject$1(PSECertificationJPPresenter pSECertificationJPPresenter, String str, kotlin.coroutines.c<? super PSECertificationJPPresenter$processReject$1> cVar) {
        super(2, cVar);
        this.this$0 = pSECertificationJPPresenter;
        this.$deviceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new PSECertificationJPPresenter$processReject$1(this.this$0, this.$deviceId, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            pf0.g.b(r4)
            goto L33
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L17:
            pf0.g.b(r4)
            com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter r4 = r3.this$0
            java.lang.String r1 = r3.$deviceId
            com.tplinkra.iot.devices.DeviceContext r4 = com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter.D8(r4, r1)
            if (r4 == 0) goto L35
            com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter r1 = r3.this$0
            com.tplink.hellotp.domain.device.psecertification.a r1 = com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter.E8(r1)
            r3.label = r2
            java.lang.Object r4 = r1.r0(r4, r3)
            if (r4 != r0) goto L33
            return r0
        L33:
            ko.b r4 = (ko.b) r4
        L35:
            com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter r4 = r3.this$0
            com.tplink.hellotp.ui.mvp.c r4 = r4.B8()
            com.tplink.hellotp.features.device.psecertification.b r4 = (com.tplink.hellotp.features.device.psecertification.b) r4
            if (r4 == 0) goto L44
            com.tplink.hellotp.features.device.psecertification.d$b r0 = com.tplink.hellotp.features.device.psecertification.d.b.f15420a
            r4.af(r0)
        L44:
            pf0.j r4 = pf0.j.f86523a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.psecertification.PSECertificationJPPresenter$processReject$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((PSECertificationJPPresenter$processReject$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
