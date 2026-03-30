package com.tplink.iot.robot.setting.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotSettingViewModel$isInSpotCleanTaskLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotSettingViewModel$isInSpotCleanTaskLiveData$2(RobotSettingViewModel robotSettingViewModel) {
        super(0);
        this.this$0 = robotSettingViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        LiveData liveDataX = this.this$0.X();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$isInSpotCleanTaskLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                RobotBaseDeviceInfo robotBaseDeviceInfo;
                ALRobotDevice aLRobotDevice = baseALIoTDevice instanceof ALRobotDevice ? (ALRobotDevice) baseALIoTDevice : null;
                if (aLRobotDevice == null || (robotBaseDeviceInfo = aLRobotDevice.getRobotBaseDeviceInfo()) == null) {
                    return;
                }
                mediatorLiveData.postValue(Boolean.valueOf(robotBaseDeviceInfo.getCleanStatus() == RobotCleanModeType.PoseType.INSTANCE.getValue() && ((robotBaseDeviceInfo.getCurRobotState() instanceof CleanState) || (robotBaseDeviceInfo.getCurRobotState() instanceof PauseState))));
            }
        };
        mediatorLiveData.addSource(liveDataX, new Observer() { // from class: com.tplink.iot.robot.setting.viewmodel.q4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSettingViewModel$isInSpotCleanTaskLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
