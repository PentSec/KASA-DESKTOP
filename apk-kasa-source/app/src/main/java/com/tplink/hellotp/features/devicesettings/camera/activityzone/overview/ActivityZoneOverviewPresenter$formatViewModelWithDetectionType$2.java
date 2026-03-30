package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ActivityZoneOverviewPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2", f = "ActivityZoneOverviewPresenter.kt", l = {}, m = "invokeSuspend")
final class ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ Integer $detectionType;
    final /* synthetic */ List<ActivityZoneOverviewItemViewModel> $viewModels;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2(List<ActivityZoneOverviewItemViewModel> list, Integer num, kotlin.coroutines.c<? super ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2> cVar) {
        super(2, cVar);
        this.$viewModels = list;
        this.$detectionType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2(this.$viewModels, this.$detectionType, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pf0.g.b(obj);
        List<ActivityZoneOverviewItemViewModel> list = this.$viewModels;
        Integer num = this.$detectionType;
        int i11 = 0;
        for (Object obj2 : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            ((ActivityZoneOverviewItemViewModel) obj2).h(num);
            i11 = i12;
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((ActivityZoneOverviewPresenter$formatViewModelWithDetectionType$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
