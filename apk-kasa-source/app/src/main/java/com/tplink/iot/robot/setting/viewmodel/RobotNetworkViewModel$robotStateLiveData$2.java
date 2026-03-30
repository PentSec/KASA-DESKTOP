package com.tplink.iot.robot.setting.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotNetworkViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotNetworkViewModel$robotStateLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<RobotState>> {
    final /* synthetic */ RobotNetworkViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotNetworkViewModel$robotStateLiveData$2(RobotNetworkViewModel robotNetworkViewModel) {
        super(0);
        this.this$0 = robotNetworkViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<RobotState> invoke() {
        final MediatorLiveData<RobotState> mediatorLiveData = new MediatorLiveData<>();
        LiveData liveDataS1 = this.this$0.s1();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel$robotStateLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                RobotState curRobotState;
                if (robotBaseDeviceInfo == null || (curRobotState = robotBaseDeviceInfo.getCurRobotState()) == null) {
                    return;
                }
                MediatorLiveData<RobotState> mediatorLiveData2 = mediatorLiveData;
                if (kotlin.jvm.internal.j.c(mediatorLiveData2.getValue(), curRobotState)) {
                    return;
                }
                mediatorLiveData2.postValue(curRobotState);
            }
        };
        mediatorLiveData.addSource(liveDataS1, new Observer() { // from class: com.tplink.iot.robot.setting.viewmodel.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkViewModel$robotStateLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
