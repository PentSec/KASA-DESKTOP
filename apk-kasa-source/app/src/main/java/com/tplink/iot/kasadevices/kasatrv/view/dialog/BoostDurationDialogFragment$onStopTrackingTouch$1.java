package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: BoostDurationDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostDurationDialogFragment$onStopTrackingTouch$1", f = "BoostDurationDialogFragment.kt", l = {124}, m = "invokeSuspend")
final class BoostDurationDialogFragment$onStopTrackingTouch$1 extends SuspendLambda implements yf0.p<j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ int $duration;
    int label;
    final /* synthetic */ BoostDurationDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BoostDurationDialogFragment$onStopTrackingTouch$1(BoostDurationDialogFragment boostDurationDialogFragment, int i11, kotlin.coroutines.c<? super BoostDurationDialogFragment$onStopTrackingTouch$1> cVar) {
        super(2, cVar);
        this.this$0 = boostDurationDialogFragment;
        this.$duration = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BoostDurationDialogFragment$onStopTrackingTouch$1(this.this$0, this.$duration, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                com.tplink.iot.Utils.extension.l.x(fragmentActivityRequireActivity, null, 1, null);
                KasaTrvKe110ViewModel kasaTrvKe110ViewModelQd = this.this$0.qd();
                int i12 = this.$duration;
                this.label = 1;
                if (KasaTrvKe110ViewModel.i3(kasaTrvKe110ViewModelQd, i12, false, this, 2, null) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            com.tplink.iot.Utils.extension.l.j();
            this.this$0.choiceResult = kotlin.coroutines.jvm.internal.a.b(this.$duration);
            LiveData<String> liveDataN1 = this.this$0.qd().N1();
            LifecycleOwner viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
            Observer<? super String> observer = this.this$0.boostCountdownObserver;
            if (observer == null) {
                kotlin.jvm.internal.j.y("boostCountdownObserver");
                observer = null;
            }
            liveDataN1.observe(viewLifecycleOwner, observer);
        } catch (Exception unused) {
            FragmentActivity fragmentActivityRequireActivity2 = this.this$0.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity2, "requireActivity()");
            com.tplink.iot.Utils.extension.l.l(fragmentActivityRequireActivity2, null, 1, null);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((BoostDurationDialogFragment$onStopTrackingTouch$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
