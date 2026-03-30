package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import es.ScheduleRule;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTrvKe110ViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Les/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$getNextSmartControlRule$1$result$1", f = "KasaTrvKe110ViewModel.kt", l = {}, m = "invokeSuspend")
final class KasaTrvKe110ViewModel$getNextSmartControlRule$1$result$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super ScheduleRule>, Object> {
    int label;
    final /* synthetic */ KasaTrvKe110ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTrvKe110ViewModel$getNextSmartControlRule$1$result$1(KasaTrvKe110ViewModel kasaTrvKe110ViewModel, kotlin.coroutines.c<? super KasaTrvKe110ViewModel$getNextSmartControlRule$1$result$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaTrvKe110ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTrvKe110ViewModel$getNextSmartControlRule$1$result$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pf0.g.b(obj);
        if (this.this$0._scheduleRuleListLivaData.getValue() == 0) {
            List<ScheduleRule> listM = es.k.m(this.this$0.getMDeviceIdMD5());
            this.this$0._scheduleRuleListLivaData.postValue(listM);
            return es.k.f(listM, this.this$0.getDeviceRegion());
        }
        List list = (List) this.this$0._scheduleRuleListLivaData.getValue();
        if (list != null) {
            return es.k.f(list, this.this$0.getDeviceRegion());
        }
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super ScheduleRule> cVar) {
        return ((KasaTrvKe110ViewModel$getNextSmartControlRule$1$result$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
