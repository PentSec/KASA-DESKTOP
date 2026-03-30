package com.tplink.iot.robot.mapmanage.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageViewModel$supportAutoSwitchMapLiveData$2 extends Lambda implements yf0.a<LiveData<Boolean>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$supportAutoSwitchMapLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
        super(0);
        this.this$0 = robotMapManageViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b(BaseALIoTDevice baseALIoTDevice) {
        RobotBaseDeviceInfo robotBaseDeviceInfo;
        RobotComponent robotComponent;
        ALRobotDevice aLRobotDevice = baseALIoTDevice instanceof ALRobotDevice ? (ALRobotDevice) baseALIoTDevice : null;
        return Boolean.valueOf((aLRobotDevice == null || (robotBaseDeviceInfo = aLRobotDevice.getRobotBaseDeviceInfo()) == null || (robotComponent = robotBaseDeviceInfo.getRobotComponent()) == null) ? false : robotComponent.isSupportAutoSwitchMap());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Boolean> invoke() {
        return Transformations.map(this.this$0.Q0(), new Function() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.d1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotMapManageViewModel$supportAutoSwitchMapLiveData$2.b((BaseALIoTDevice) obj);
            }
        });
    }
}
