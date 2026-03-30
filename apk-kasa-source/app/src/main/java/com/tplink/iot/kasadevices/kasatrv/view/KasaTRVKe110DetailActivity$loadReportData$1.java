package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$loadReportData$1", f = "KasaTRVKe110DetailActivity.kt", l = {1619}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$loadReportData$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$loadReportData$1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$loadReportData$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaTRVKe110DetailActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$loadReportData$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                KasaTrvKe110ViewModel kasaTrvKe110ViewModelOj = this.this$0.oj();
                this.label = 1;
                if (kasaTrvKe110ViewModelOj.z2(this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            KasaTRVKe110DetailActivity.ai(this.this$0).f27389v2.setVisibility(0);
            KasaTRVKe110DetailActivity.ai(this.this$0).f27376p2.f37129b.setVisibility(8);
        } catch (Exception unused) {
            KasaTRVKe110DetailActivity.ai(this.this$0).f27389v2.setVisibility(8);
            KasaTRVKe110DetailActivity.ai(this.this$0).f27376p2.f37129b.setVisibility(0);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$loadReportData$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
