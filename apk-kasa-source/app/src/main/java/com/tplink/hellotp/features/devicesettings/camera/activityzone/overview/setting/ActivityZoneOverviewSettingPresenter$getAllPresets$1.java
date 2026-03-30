package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter$getAllPresets$1", f = "ActivityZoneOverviewSettingPresenter.kt", l = {BR.presenter, BR.privacyOnHintText}, m = "invokeSuspend")
final class ActivityZoneOverviewSettingPresenter$getAllPresets$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $motionEnableStatus;
    final /* synthetic */ boolean $personEnableStatus;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ActivityZoneOverviewSettingPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityZoneOverviewSettingPresenter$getAllPresets$1(ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, DeviceContext deviceContext, boolean z11, boolean z12, kotlin.coroutines.c<? super ActivityZoneOverviewSettingPresenter$getAllPresets$1> cVar) {
        super(2, cVar);
        this.this$0 = activityZoneOverviewSettingPresenter;
        this.$deviceContext = deviceContext;
        this.$motionEnableStatus = z11;
        this.$personEnableStatus = z12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ActivityZoneOverviewSettingPresenter$getAllPresets$1(this.this$0, this.$deviceContext, this.$motionEnableStatus, this.$personEnableStatus, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073 A[Catch: all -> 0x0028, Exception -> 0x002a, TRY_LEAVE, TryCatch #0 {Exception -> 0x002a, blocks: (B:7:0x0016, B:26:0x005d, B:28:0x0061, B:30:0x0065, B:32:0x006f, B:33:0x0073, B:12:0x0024, B:22:0x0040, B:19:0x002f), top: B:40:0x0008, outer: #1 }] */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r0 = r9.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r9.L$0
            com.tplinkra.iot.IOTResponse r1 = (com.tplinkra.iot.IOTResponse) r1
            pf0.g.b(r10)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r5 = r0
        L1a:
            r6 = r1
            goto L5d
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L24:
            pf0.g.b(r10)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            goto L40
        L28:
            r10 = move-exception
            goto L90
        L2a:
            r10 = move-exception
            goto L7d
        L2c:
            pf0.g.b(r10)
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r10 = r9.this$0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplink.hellotp.domain.device.camera.preset.a r10 = r10.getGetCameraPresetsInteractor()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplinkra.iot.devices.DeviceContext r1 = r9.$deviceContext     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r9.label = r3     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.lang.Object r10 = r10.v0(r1, r9)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r10 != r0) goto L40
            return r0
        L40:
            r1 = r10
            com.tplinkra.iot.IOTResponse r1 = (com.tplinkra.iot.IOTResponse) r1     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplinkra.iot.util.IOTUtils.a(r1)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r10 = r9.this$0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.util.List r10 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.D8(r10, r1)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r3 = r9.this$0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r9.L$0 = r1     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r9.L$1 = r10     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r9.label = r2     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.lang.Object r2 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.F8(r3, r10, r9)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r2 != r0) goto L5b
            return r0
        L5b:
            r5 = r10
            goto L1a
        L5d:
            boolean r7 = r9.$motionEnableStatus     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r7 != 0) goto L73
            boolean r10 = r9.$personEnableStatus     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r10 != 0) goto L73
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r10 = r9.this$0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplink.hellotp.ui.mvp.c r10 = r10.B8()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d r10 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d) r10     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r10 == 0) goto L88
            r10.rg(r5)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            goto L88
        L73:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r3 = r9.this$0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplinkra.iot.devices.DeviceContext r4 = r9.$deviceContext     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            boolean r8 = r9.$personEnableStatus     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.E8(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            goto L88
        L7d:
            java.lang.String r0 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.I8()     // Catch: java.lang.Throwable -> L28
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L28
            com.tplink.hellotp.util.r.b(r0, r10)     // Catch: java.lang.Throwable -> L28
        L88:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r10 = r9.this$0
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.N8(r10)
            pf0.j r10 = pf0.j.f86523a
            return r10
        L90:
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r0 = r9.this$0
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.N8(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter$getAllPresets$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((ActivityZoneOverviewSettingPresenter$getAllPresets$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
