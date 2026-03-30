package com.tplink.hellotp.data.cvr.cvrstatus;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$invoke$2", f = "CameraCVRStatusRepository.kt", l = {110, 115}, m = "invokeSuspend")
final class CameraCVRStatusRepositoryImpl$invoke$2 extends SuspendLambda implements p<j0, c<? super CVRStatus>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    int label;
    final /* synthetic */ CameraCVRStatusRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRStatusRepositoryImpl$invoke$2(CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl, DeviceContext deviceContext, c<? super CameraCVRStatusRepositoryImpl$invoke$2> cVar) {
        super(2, cVar);
        this.this$0 = cameraCVRStatusRepositoryImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CameraCVRStatusRepositoryImpl$invoke$2(this.this$0, this.$deviceContext, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:7:0x0012, B:26:0x005b, B:28:0x0065, B:29:0x0068, B:31:0x0071, B:33:0x0077, B:35:0x008e, B:36:0x0090, B:40:0x00ab, B:11:0x001e, B:19:0x0039, B:21:0x0043, B:22:0x0046, B:16:0x0028), top: B:44:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:7:0x0012, B:26:0x005b, B:28:0x0065, B:29:0x0068, B:31:0x0071, B:33:0x0077, B:35:0x008e, B:36:0x0090, B:40:0x00ab, B:11:0x001e, B:19:0x0039, B:21:0x0043, B:22:0x0046, B:16:0x0028), top: B:44:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:7:0x0012, B:26:0x005b, B:28:0x0065, B:29:0x0068, B:31:0x0071, B:33:0x0077, B:35:0x008e, B:36:0x0090, B:40:0x00ab, B:11:0x001e, B:19:0x0039, B:21:0x0043, B:22:0x0046, B:16:0x0028), top: B:44:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r7.L$0
            com.tplinkra.iot.IOTResponse r0 = (com.tplinkra.iot.IOTResponse) r0
            pf0.g.b(r8)     // Catch: java.lang.Exception -> L22
            goto L5b
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            pf0.g.b(r8)     // Catch: java.lang.Exception -> L22
            goto L39
        L22:
            r8 = move-exception
            goto Laf
        L25:
            pf0.g.b(r8)
            com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl r8 = r7.this$0     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a r8 = com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl.Q0(r8)     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.devices.DeviceContext r1 = r7.$deviceContext     // Catch: java.lang.Exception -> L22
            r7.label = r3     // Catch: java.lang.Exception -> L22
            java.lang.Object r8 = r8.I0(r1, r7)     // Catch: java.lang.Exception -> L22
            if (r8 != r0) goto L39
            return r0
        L39:
            com.tplinkra.iot.IOTResponse r8 = (com.tplinkra.iot.IOTResponse) r8     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.IOTResponseStatus r1 = r8.getStatus()     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.IOTResponseStatus r4 = com.tplinkra.iot.IOTResponseStatus.SUCCESS     // Catch: java.lang.Exception -> L22
            if (r1 == r4) goto L46
            td0.c.b(r8)     // Catch: java.lang.Exception -> L22
        L46:
            com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl r1 = r7.this$0     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.domain.cvr.onoffswitch.a r1 = r1.getCvrSwitchInteractor()     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.devices.DeviceContext r4 = r7.$deviceContext     // Catch: java.lang.Exception -> L22
            r7.L$0 = r8     // Catch: java.lang.Exception -> L22
            r7.label = r2     // Catch: java.lang.Exception -> L22
            java.lang.Object r1 = r1.G0(r4, r7)     // Catch: java.lang.Exception -> L22
            if (r1 != r0) goto L59
            return r0
        L59:
            r0 = r8
            r8 = r1
        L5b:
            com.tplinkra.iot.IOTResponse r8 = (com.tplinkra.iot.IOTResponse) r8     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.IOTResponseStatus r1 = r0.getStatus()     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.IOTResponseStatus r2 = com.tplinkra.iot.IOTResponseStatus.SUCCESS     // Catch: java.lang.Exception -> L22
            if (r1 == r2) goto L68
            td0.c.b(r0)     // Catch: java.lang.Exception -> L22
        L68:
            java.lang.Object r8 = r8.getData()     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.devices.camera.impl.GetCVRStatusResponse r8 = (com.tplinkra.iot.devices.camera.impl.GetCVRStatusResponse) r8     // Catch: java.lang.Exception -> L22
            r1 = 0
            if (r8 == 0) goto L76
            boolean r8 = r8.isEnabled()     // Catch: java.lang.Exception -> L22
            goto L77
        L76:
            r8 = r1
        L77:
            java.lang.Object r0 = r0.getData()     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse r0 = (com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse) r0     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.domain.sdcardsetting.SDCardStatus$a r2 = com.tplink.hellotp.domain.sdcardsetting.SDCardStatus.INSTANCE     // Catch: java.lang.Exception -> L22
            java.lang.String r4 = r0.getState()     // Catch: java.lang.Exception -> L22
            java.lang.String r5 = "getSdCardStateResponse.state"
            kotlin.jvm.internal.j.g(r4, r5)     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.domain.sdcardsetting.SDCardStatus r2 = r2.a(r4)     // Catch: java.lang.Exception -> L22
            if (r2 != 0) goto L90
            com.tplink.hellotp.domain.sdcardsetting.SDCardStatus r2 = com.tplink.hellotp.domain.sdcardsetting.SDCardStatus.IO_ERROR     // Catch: java.lang.Exception -> L22
        L90:
            com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus$a r4 = com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus.INSTANCE     // Catch: java.lang.Exception -> L22
            java.lang.String r0 = r0.getDetect_state()     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus r0 = r4.a(r0)     // Catch: java.lang.Exception -> L22
            com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus r4 = new com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus     // Catch: java.lang.Exception -> L22
            com.tplinkra.iot.devices.DeviceContext r5 = r7.$deviceContext     // Catch: java.lang.Exception -> L22
            java.lang.String r5 = r5.getDeviceId()     // Catch: java.lang.Exception -> L22
            java.lang.String r6 = "deviceContext.deviceId"
            kotlin.jvm.internal.j.g(r5, r6)     // Catch: java.lang.Exception -> L22
            if (r8 == 0) goto Laa
            goto Lab
        Laa:
            r3 = r1
        Lab:
            r4.<init>(r5, r3, r2, r0)     // Catch: java.lang.Exception -> L22
            goto Lb3
        Laf:
            r8.printStackTrace()
            r4 = 0
        Lb3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super CVRStatus> cVar) {
        return ((CameraCVRStatusRepositoryImpl$invoke$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
