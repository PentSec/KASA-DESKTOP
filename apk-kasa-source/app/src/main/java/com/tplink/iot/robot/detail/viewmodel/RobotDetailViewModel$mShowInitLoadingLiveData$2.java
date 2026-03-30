package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$mShowInitLoadingLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$mShowInitLoadingLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataS3 = robotDetailViewModel.s3();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mShowInitLoadingLiveData$2$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                robotDetailViewModel.C2();
            }
        };
        mediatorLiveData.addSource(liveDataS3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.g4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mShowInitLoadingLiveData$2.e(lVar, obj);
            }
        });
        LiveData liveDataU3 = robotDetailViewModel.u3();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mShowInitLoadingLiveData$2$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                robotDetailViewModel.C2();
            }
        };
        mediatorLiveData.addSource(liveDataU3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.h4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mShowInitLoadingLiveData$2.f(lVar2, obj);
            }
        });
        LiveData liveDataR3 = robotDetailViewModel.r3();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mShowInitLoadingLiveData$2$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                robotDetailViewModel.C2();
            }
        };
        mediatorLiveData.addSource(liveDataR3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.i4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mShowInitLoadingLiveData$2.g(lVar3, obj);
            }
        });
        LiveData liveDataS5 = robotDetailViewModel.S5();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mShowInitLoadingLiveData$2$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                robotDetailViewModel.C2();
            }
        };
        mediatorLiveData.addSource(liveDataS5, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.j4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mShowInitLoadingLiveData$2.h(lVar4, obj);
            }
        });
        return mediatorLiveData;
    }
}
