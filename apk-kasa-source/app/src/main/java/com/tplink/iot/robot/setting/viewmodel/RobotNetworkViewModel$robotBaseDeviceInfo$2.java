package com.tplink.iot.robot.setting.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotNetworkViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotNetworkViewModel$robotBaseDeviceInfo$2 extends Lambda implements yf0.a<LiveData<RobotBaseDeviceInfo>> {
    final /* synthetic */ RobotNetworkViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotNetworkViewModel$robotBaseDeviceInfo$2(RobotNetworkViewModel robotNetworkViewModel) {
        super(0);
        this.this$0 = robotNetworkViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RobotBaseDeviceInfo b(BaseALIoTDevice baseALIoTDevice) {
        ALRobotDevice aLRobotDevice = baseALIoTDevice instanceof ALRobotDevice ? (ALRobotDevice) baseALIoTDevice : null;
        if (aLRobotDevice != null) {
            return aLRobotDevice.getRobotBaseDeviceInfo();
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<RobotBaseDeviceInfo> invoke() {
        return Transformations.map(this.this$0.n1(), new Function() { // from class: com.tplink.iot.robot.setting.viewmodel.r1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotNetworkViewModel$robotBaseDeviceInfo$2.b((BaseALIoTDevice) obj);
            }
        });
    }
}
