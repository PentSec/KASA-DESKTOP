package com.tplink.iot.kasadevices.kasatrv.view.setting;

import androidx.fragment.app.FragmentManager;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.SmartControlPreviewDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaKe110CopyScheduleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity$handleItemDetailClicked$1", f = "KasaKe110CopyScheduleActivity.kt", l = {98}, m = "invokeSuspend")
final class KasaKe110CopyScheduleActivity$handleItemDetailClicked$1 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ BaseALIoTDevice $device;
    int label;
    final /* synthetic */ KasaKe110CopyScheduleActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaKe110CopyScheduleActivity$handleItemDetailClicked$1(KasaKe110CopyScheduleActivity kasaKe110CopyScheduleActivity, BaseALIoTDevice baseALIoTDevice, kotlin.coroutines.c<? super KasaKe110CopyScheduleActivity$handleItemDetailClicked$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaKe110CopyScheduleActivity;
        this.$device = baseALIoTDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaKe110CopyScheduleActivity$handleItemDetailClicked$1(this.this$0, this.$device, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
                TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModelUh = this.this$0.uh();
                String deviceIdMD5 = this.$device.getDeviceIdMD5();
                kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                this.label = 1;
                if (tRVSmartControlScheduleViewModelUh.F(deviceIdMD5, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            com.tplink.iot.Utils.extension.l.j();
            SmartControlPreviewDialogFragment.Companion companion = SmartControlPreviewDialogFragment.INSTANCE;
            String deviceIdMD52 = this.$device.getDeviceIdMD5();
            kotlin.jvm.internal.j.g(deviceIdMD52, "device.deviceIdMD5");
            SmartControlPreviewDialogFragment smartControlPreviewDialogFragmentA = companion.a(deviceIdMD52);
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            smartControlPreviewDialogFragmentA.showSingle(supportFragmentManager);
        } catch (Exception unused) {
            com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaKe110CopyScheduleActivity$handleItemDetailClicked$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
