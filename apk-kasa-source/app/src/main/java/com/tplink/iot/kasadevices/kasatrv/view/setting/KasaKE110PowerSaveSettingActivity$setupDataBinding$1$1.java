package com.tplink.iot.kasadevices.kasatrv.view.setting;

import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: KasaKE110PowerSaveSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1", f = "KasaKE110PowerSaveSettingActivity.kt", l = {46}, m = "invokeSuspend")
final class KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ boolean $isCheck;
    int label;
    final /* synthetic */ KasaKE110PowerSaveSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1(KasaKE110PowerSaveSettingActivity kasaKE110PowerSaveSettingActivity, boolean z11, kotlin.coroutines.c<? super KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaKE110PowerSaveSettingActivity;
        this.$isCheck = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1(this.this$0, this.$isCheck, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
                ze0.a aVarR = this.this$0.lh().r(this.$isCheck ? EnumTHSReportMode.LONG_BATTERY_LIFE : EnumTHSReportMode.HIGH_SENSITIVITY);
                this.label = 1;
                if (RxAwaitKt.a(aVarR, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            com.tplink.iot.Utils.extension.l.o(this.this$0, null, 1, null);
        } catch (Exception unused) {
            com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaKE110PowerSaveSettingActivity$setupDataBinding$1$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
