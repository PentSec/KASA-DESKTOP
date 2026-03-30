package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1", f = "KasaTRVKe110DetailActivity.kt", l = {1881}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ float $temp;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, float f11, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$temp = f11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1(this.this$0, this.$temp, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
                ze0.a aVarX3 = this.this$0.oj().x3();
                this.label = 1;
                if (RxAwaitKt.a(aVarX3, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            IoTSubDevice ioTSubDevice = this.this$0.mTRVDevice;
            if (ioTSubDevice != null) {
                this.this$0.Cj(ioTSubDevice);
            }
            this.this$0.oj().Z2(ag0.c.b(this.$temp), this.this$0.mTempUnit).C();
            com.tplink.iot.Utils.extension.l.j();
        } catch (Exception unused) {
            com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
