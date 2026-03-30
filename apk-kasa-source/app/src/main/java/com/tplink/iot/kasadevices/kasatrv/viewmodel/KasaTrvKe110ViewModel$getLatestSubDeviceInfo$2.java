package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTrvKe110ViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2", f = "KasaTrvKe110ViewModel.kt", l = {692}, m = "invokeSuspend")
final class KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super List<? extends IoTSubDevice>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KasaTrvKe110ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2(KasaTrvKe110ViewModel kasaTrvKe110ViewModel, kotlin.coroutines.c<? super KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaTrvKe110ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2 kasaTrvKe110ViewModel$getLatestSubDeviceInfo$2 = new KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2(this.this$0, cVar);
        kasaTrvKe110ViewModel$getLatestSubDeviceInfo$2.L$0 = obj;
        return kasaTrvKe110ViewModel$getLatestSubDeviceInfo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<IoTSubDevice> list;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            kotlinx.coroutines.j0 j0Var = (kotlinx.coroutines.j0) this.L$0;
            List<IoTSubDevice> listY2 = this.this$0.y2();
            if (!this.this$0.getMThingBaseRepository().isHttpTMPAvailable()) {
                return listY2;
            }
            List<IoTSubDevice> list2 = listY2;
            KasaTrvKe110ViewModel kasaTrvKe110ViewModel = this.this$0;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.l.b(j0Var, null, null, new KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1(kasaTrvKe110ViewModel, (IoTSubDevice) it.next(), null), 3, null));
            }
            this.L$0 = listY2;
            this.label = 1;
            if (kotlinx.coroutines.f.a(arrayList, this) == objD) {
                return objD;
            }
            list = listY2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$0;
            pf0.g.b(obj);
        }
        return list;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super List<? extends IoTSubDevice>> cVar) {
        return ((KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
