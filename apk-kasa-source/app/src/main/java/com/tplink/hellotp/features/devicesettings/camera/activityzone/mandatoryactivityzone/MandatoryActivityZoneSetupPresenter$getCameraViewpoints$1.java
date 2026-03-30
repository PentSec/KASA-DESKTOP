package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: MandatoryActivityZoneSetupPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1", f = "MandatoryActivityZoneSetupPresenter.kt", l = {38}, m = "invokeSuspend")
final class MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ MandatoryActivityZoneSetupPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1(MandatoryActivityZoneSetupPresenter mandatoryActivityZoneSetupPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1> cVar) {
        super(2, cVar);
        this.this$0 = mandatoryActivityZoneSetupPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1(this.this$0, this.$deviceContext, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[Catch: all -> 0x0010, Exception -> 0x0013, TryCatch #1 {Exception -> 0x0013, blocks: (B:5:0x000c, B:20:0x003f, B:22:0x004c, B:24:0x0052, B:29:0x0064, B:32:0x006d, B:34:0x0077, B:14:0x0021, B:16:0x002b, B:17:0x002e), top: B:50:0x0008, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086 A[DONT_GENERATE, PHI: r5
  0x0086: PHI (r5v11 com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) = 
  (r5v8 com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e)
  (r5v28 com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e)
 binds: [B:42:0x00ac, B:36:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r4.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            if (r1 != r2) goto L16
            pf0.g.b(r5)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L3f
        L10:
            r5 = move-exception
            goto Lb2
        L13:
            r5 = move-exception
            goto L8a
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1e:
            pf0.g.b(r5)
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r5 = r4.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r5 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r5     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r5 == 0) goto L2e
            r5.e(r2)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
        L2e:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r5 = r4.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.domain.device.camera.preset.a r5 = com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter.D8(r5)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplinkra.iot.devices.DeviceContext r1 = r4.$deviceContext     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            r4.label = r2     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.lang.Object r5 = r5.v0(r1, r4)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r5 != r0) goto L3f
            return r0
        L3f:
            com.tplinkra.iot.IOTResponse r5 = (com.tplinkra.iot.IOTResponse) r5     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplinkra.iot.util.IOTUtils.a(r5)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.lang.Object r5 = r5.getData()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse r5 = (com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse) r5     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r5 == 0) goto L6d
            java.util.List r5 = r5.getListing()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r5 == 0) goto L6d
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r0 = r4.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r0 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r0 == 0) goto L6a
            if (r5 <= 0) goto L63
            goto L64
        L63:
            r2 = r3
        L64:
            r0.Be(r2)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            pf0.j r5 = pf0.j.f86523a     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L6b
        L6a:
            r5 = 0
        L6b:
            if (r5 != 0) goto L7c
        L6d:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r5 = r4.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r5 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r5     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r5 == 0) goto L7c
            r5.Be(r3)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            pf0.j r5 = pf0.j.f86523a     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
        L7c:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r5 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r5 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r5
            if (r5 == 0) goto Laf
        L86:
            r5.e(r3)
            goto Laf
        L8a:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter$a r0 = com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter.INSTANCE     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = r0.a()     // Catch: java.lang.Throwable -> L10
            java.lang.String r5 = com.tplink.hellotp.util.r.d(r5)     // Catch: java.lang.Throwable -> L10
            com.tplink.hellotp.util.r.b(r0, r5)     // Catch: java.lang.Throwable -> L10
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r5 = r4.this$0     // Catch: java.lang.Throwable -> L10
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()     // Catch: java.lang.Throwable -> L10
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r5 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r5     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto La4
            r5.Be(r3)     // Catch: java.lang.Throwable -> L10
        La4:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r5 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r5 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r5
            if (r5 == 0) goto Laf
            goto L86
        Laf:
            pf0.j r5 = pf0.j.f86523a
            return r5
        Lb2:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter r0 = r4.this$0
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e r0 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e) r0
            if (r0 == 0) goto Lbf
            r0.e(r3)
        Lbf:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
