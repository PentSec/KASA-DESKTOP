package com.tplink.iot.kasadevices.kasatrv.view;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleNoUnworkableType$2", f = "KasaTRVKe110DetailActivity.kt", l = {}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$handleNoUnworkableType$2 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ List<es.l> $subDevicesStateList;
    final /* synthetic */ List<es.l> $summerModeSubDeviceList;
    final /* synthetic */ List<Integer> $tipsList;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$handleNoUnworkableType$2(List<Integer> list, KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, List<es.l> list2, List<es.l> list3, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$handleNoUnworkableType$2> cVar) {
        super(2, cVar);
        this.$tipsList = list;
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$summerModeSubDeviceList = list2;
        this.$subDevicesStateList = list3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$handleNoUnworkableType$2(this.$tipsList, this.this$0, this.$summerModeSubDeviceList, this.$subDevicesStateList, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleNoUnworkableType$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$handleNoUnworkableType$2) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
