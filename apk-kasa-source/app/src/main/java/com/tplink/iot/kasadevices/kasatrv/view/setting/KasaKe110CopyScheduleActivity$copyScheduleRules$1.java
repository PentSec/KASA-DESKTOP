package com.tplink.iot.kasadevices.kasatrv.view.setting;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: KasaKe110CopyScheduleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity$copyScheduleRules$1", f = "KasaKe110CopyScheduleActivity.kt", l = {BR.resolutionEventSubject}, m = "invokeSuspend")
final class KasaKe110CopyScheduleActivity$copyScheduleRules$1 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    int label;
    final /* synthetic */ KasaKe110CopyScheduleActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaKe110CopyScheduleActivity$copyScheduleRules$1(KasaKe110CopyScheduleActivity kasaKe110CopyScheduleActivity, kotlin.coroutines.c<? super KasaKe110CopyScheduleActivity$copyScheduleRules$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaKe110CopyScheduleActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaKe110CopyScheduleActivity$copyScheduleRules$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
                ze0.a aVarT = this.this$0.uh().t(this.this$0.currentSelectedDeviceIdMD5);
                this.label = 1;
                if (RxAwaitKt.a(aVarT, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            com.tplink.iot.Utils.extension.l.j();
            this.this$0.finish();
        } catch (Exception unused) {
            com.tplink.iot.Utils.extension.l.j();
            this.this$0.getMBinding().f27343c.f(3000);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaKe110CopyScheduleActivity$copyScheduleRules$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
