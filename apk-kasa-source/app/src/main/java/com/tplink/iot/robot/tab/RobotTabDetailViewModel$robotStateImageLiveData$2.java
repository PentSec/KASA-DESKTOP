package com.tplink.iot.robot.tab;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$robotStateImageLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Integer>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$robotStateImageLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Integer> invoke() {
        final MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        LiveData liveDataL6 = robotTabDetailViewModel.l6();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotStateImageLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                MediatorLiveData<Integer> mediatorLiveData2 = mediatorLiveData;
                RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                mediatorLiveData2.postValue(Integer.valueOf(robotTabDetailViewModel2.y9(bool, robotTabDetailViewModel2.B5().getValue())));
            }
        };
        mediatorLiveData.addSource(liveDataL6, new Observer() { // from class: com.tplink.iot.robot.tab.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$robotStateImageLiveData$2.d(lVar, obj);
            }
        });
        LiveData liveDataB5 = robotTabDetailViewModel.B5();
        final yf0.l<RobotState, pf0.j> lVar2 = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotStateImageLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState robotState) {
                MediatorLiveData<Integer> mediatorLiveData2 = mediatorLiveData;
                RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                mediatorLiveData2.postValue(Integer.valueOf(robotTabDetailViewModel2.y9(robotTabDetailViewModel2.l6().getValue(), robotState)));
            }
        };
        mediatorLiveData.addSource(liveDataB5, new Observer() { // from class: com.tplink.iot.robot.tab.t1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$robotStateImageLiveData$2.e(lVar2, obj);
            }
        });
        LiveData liveDataB6 = robotTabDetailViewModel.b6();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotStateImageLiveData$2$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                MediatorLiveData<Integer> mediatorLiveData2 = mediatorLiveData;
                RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                mediatorLiveData2.postValue(Integer.valueOf(robotTabDetailViewModel2.y9(robotTabDetailViewModel2.l6().getValue(), robotTabDetailViewModel.B5().getValue())));
            }
        };
        mediatorLiveData.addSource(liveDataB6, new Observer() { // from class: com.tplink.iot.robot.tab.u1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$robotStateImageLiveData$2.f(lVar3, obj);
            }
        });
        return mediatorLiveData;
    }
}
