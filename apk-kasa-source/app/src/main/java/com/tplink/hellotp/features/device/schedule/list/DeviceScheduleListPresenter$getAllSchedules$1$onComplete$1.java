package com.tplink.hellotp.features.device.schedule.list;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1", f = "DeviceScheduleListPresenter.kt", l = {84, 91}, m = "invokeSuspend")
final class DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ Ref$ObjectRef<Integer> $fwVersion;
    final /* synthetic */ List<Schedule> $scheduleList;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceScheduleListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1(List<Schedule> list, DeviceScheduleListPresenter deviceScheduleListPresenter, Ref$ObjectRef<Integer> ref$ObjectRef, DeviceContext deviceContext, kotlin.coroutines.c<? super DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1> cVar) {
        super(2, cVar);
        this.$scheduleList = list;
        this.this$0 = deviceScheduleListPresenter;
        this.$fwVersion = ref$ObjectRef;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1(this.$scheduleList, this.this$0, this.$fwVersion, this.$deviceContext, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:6:0x0010, B:41:0x00b7, B:43:0x00bb, B:45:0x00c3, B:47:0x00c9, B:50:0x00d1, B:52:0x00db, B:13:0x0029, B:20:0x004e, B:22:0x0054, B:26:0x0068, B:28:0x0072, B:32:0x0084, B:31:0x0080, B:33:0x0087, B:35:0x0092, B:37:0x009f, B:16:0x0030, B:18:0x003e), top: B:57:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:6:0x0010, B:41:0x00b7, B:43:0x00bb, B:45:0x00c3, B:47:0x00c9, B:50:0x00d1, B:52:0x00db, B:13:0x0029, B:20:0x004e, B:22:0x0054, B:26:0x0068, B:28:0x0072, B:32:0x0084, B:31:0x0080, B:33:0x0087, B:35:0x0092, B:37:0x009f, B:16:0x0030, B:18:0x003e), top: B:57:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((DeviceScheduleListPresenter$getAllSchedules$1$onComplete$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
