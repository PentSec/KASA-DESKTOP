package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: KasaTrvKe110ViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1", f = "KasaTrvKe110ViewModel.kt", l = {687}, m = "invokeSuspend")
final class KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ IoTSubDevice $subDevice;
    int label;
    final /* synthetic */ KasaTrvKe110ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1(KasaTrvKe110ViewModel kasaTrvKe110ViewModel, IoTSubDevice ioTSubDevice, kotlin.coroutines.c<? super KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaTrvKe110ViewModel;
        this.$subDevice = ioTSubDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1(this.this$0, this.$subDevice, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            KasaTrvKe110ViewModel kasaTrvKe110ViewModel = this.this$0;
            String deviceId = this.$subDevice.getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "subDevice.deviceId");
            ze0.a aVarB0 = kasaTrvKe110ViewModel.s2(deviceId).getDeviceRunningInfo().b0();
            kotlin.jvm.internal.j.g(aVarB0, "repository.deviceRunningInfo.ignoreElements()");
            this.label = 1;
            if (RxAwaitKt.a(aVarB0, this) == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2$deferredResults$1$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
