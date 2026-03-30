package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter$getAllPresets$1", f = "ActivityZoneOverviewPresenter.kt", l = {56, 59, 60}, m = "invokeSuspend")
final class ActivityZoneOverviewPresenter$getAllPresets$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ Integer $detectionType;
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ActivityZoneOverviewPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityZoneOverviewPresenter$getAllPresets$1(ActivityZoneOverviewPresenter activityZoneOverviewPresenter, DeviceContext deviceContext, Integer num, kotlin.coroutines.c<? super ActivityZoneOverviewPresenter$getAllPresets$1> cVar) {
        super(2, cVar);
        this.this$0 = activityZoneOverviewPresenter;
        this.$deviceContext = deviceContext;
        this.$detectionType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ActivityZoneOverviewPresenter$getAllPresets$1(this.this$0, this.$deviceContext, this.$detectionType, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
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
            if (r1 == 0) goto L3a
            if (r1 == r4) goto L32
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r0 = r5.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r5.L$0
            com.tplinkra.iot.IOTResponse r1 = (com.tplinkra.iot.IOTResponse) r1
            pf0.g.b(r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            goto L7b
        L1d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L25:
            java.lang.Object r1 = r5.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r3 = r5.L$0
            com.tplinkra.iot.IOTResponse r3 = (com.tplinkra.iot.IOTResponse) r3
            pf0.g.b(r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r6 = r3
            goto L68
        L32:
            pf0.g.b(r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            goto L4e
        L36:
            r6 = move-exception
            goto L98
        L38:
            r6 = move-exception
            goto L85
        L3a:
            pf0.g.b(r6)
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r6 = r5.this$0     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplink.hellotp.domain.device.camera.preset.a r6 = r6.getGetCameraPresetsInteractor()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplinkra.iot.devices.DeviceContext r1 = r5.$deviceContext     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.label = r4     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.lang.Object r6 = r6.v0(r1, r5)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            if (r6 != r0) goto L4e
            return r0
        L4e:
            com.tplinkra.iot.IOTResponse r6 = (com.tplinkra.iot.IOTResponse) r6     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplinkra.iot.util.IOTUtils.a(r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r1 = r5.this$0     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.util.List r1 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.D8(r1, r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r4 = r5.this$0     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.label = r3     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.lang.Object r3 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.G8(r4, r1, r5)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            if (r3 != r0) goto L68
            return r0
        L68:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r3 = r5.this$0     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.lang.Integer r4 = r5.$detectionType     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r5.label = r2     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.lang.Object r2 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.F8(r3, r1, r4, r5)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            if (r2 != r0) goto L79
            return r0
        L79:
            r0 = r1
            r1 = r6
        L7b:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r6 = r5.this$0     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplinkra.iot.devices.DeviceContext r2 = r5.$deviceContext     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.lang.Integer r3 = r5.$detectionType     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.E8(r6, r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            goto L90
        L85:
            java.lang.String r0 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.J8()     // Catch: java.lang.Throwable -> L36
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L36
            com.tplink.hellotp.util.r.b(r0, r6)     // Catch: java.lang.Throwable -> L36
        L90:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r6 = r5.this$0
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.O8(r6)
            pf0.j r6 = pf0.j.f86523a
            return r6
        L98:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter r0 = r5.this$0
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter.O8(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter$getAllPresets$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((ActivityZoneOverviewPresenter$getAllPresets$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
