package com.tplink.hellotp.features.device.schedule.list;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: DeviceScheduleListPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListPresenter", f = "DeviceScheduleListPresenter.kt", l = {BR.onItemClickListener, BR.playProperly}, m = "updateScheduleLightingEffectData")
final class DeviceScheduleListPresenter$updateScheduleLightingEffectData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeviceScheduleListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceScheduleListPresenter$updateScheduleLightingEffectData$1(DeviceScheduleListPresenter deviceScheduleListPresenter, kotlin.coroutines.c<? super DeviceScheduleListPresenter$updateScheduleLightingEffectData$1> cVar) {
        super(cVar);
        this.this$0 = deviceScheduleListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I8(null, this);
    }
}
