package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2", f = "ActivityZoneOverviewSettingPresenter.kt", l = {393}, m = "invokeSuspend")
final class ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ List<ActivityZoneOverviewItemViewModel> $viewModels;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ActivityZoneOverviewSettingPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2(List<ActivityZoneOverviewItemViewModel> list, ActivityZoneOverviewSettingPresenter activityZoneOverviewSettingPresenter, kotlin.coroutines.c<? super ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2> cVar) {
        super(2, cVar);
        this.$viewModels = list;
        this.this$0 = activityZoneOverviewSettingPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2(this.$viewModels, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:25:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0070 -> B:24:0x0074). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L28
            if (r1 != r2) goto L20
            int r1 = r8.I$0
            java.lang.Object r3 = r8.L$2
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.f r3 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel) r3
            java.lang.Object r4 = r8.L$1
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r8.L$0
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r5 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter) r5
            pf0.g.b(r9)
            r6 = r1
            r1 = r0
            r0 = r8
            goto L74
        L20:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L28:
            pf0.g.b(r9)
            java.util.List<com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.f> r9 = r8.$viewModels
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter r1 = r8.this$0
            java.util.Iterator r9 = r9.iterator()
            r3 = 0
            r4 = r9
            r5 = r1
            r9 = r8
        L39:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r4.next()
            int r6 = r3 + 1
            if (r3 >= 0) goto L4a
            kotlin.collections.p.r()
        L4a:
            r3 = r1
            com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.f r3 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel) r3
            com.tplinkra.iot.devices.camera.impl.PresetAttribute r1 = r3.getPresetAttribute()
            if (r1 == 0) goto L7b
            com.tplinkra.iot.devices.camera.impl.PresetAttribute r1 = r3.getPresetAttribute()
            if (r1 == 0) goto L5e
            java.lang.String r1 = r1.getPresetSnapshotUrl()
            goto L5f
        L5e:
            r1 = 0
        L5f:
            r9.L$0 = r5
            r9.L$1 = r4
            r9.L$2 = r3
            r9.I$0 = r6
            r9.label = r2
            java.lang.Object r1 = com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter.H8(r5, r1, r9)
            if (r1 != r0) goto L70
            return r0
        L70:
            r7 = r0
            r0 = r9
            r9 = r1
            r1 = r7
        L74:
            java.lang.String r9 = (java.lang.String) r9
            r3.j(r9)
            r9 = r0
            r0 = r1
        L7b:
            r3 = r6
            goto L39
        L7d:
            pf0.j r9 = pf0.j.f86523a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((ActivityZoneOverviewSettingPresenter$formatViewModelWithSnapshotRefreshSignature$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
