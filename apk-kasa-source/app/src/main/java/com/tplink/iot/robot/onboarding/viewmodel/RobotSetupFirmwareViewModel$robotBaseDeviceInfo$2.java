package com.tplink.iot.robot.onboarding.viewmodel;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotSetupFirmwareViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotSetupFirmwareViewModel$robotBaseDeviceInfo$2 extends Lambda implements yf0.a<MediatorLiveData<RobotBaseDeviceInfo>> {
    final /* synthetic */ RobotSetupFirmwareViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotSetupFirmwareViewModel$robotBaseDeviceInfo$2(RobotSetupFirmwareViewModel robotSetupFirmwareViewModel) {
        super(0);
        this.this$0 = robotSetupFirmwareViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<RobotBaseDeviceInfo> invoke() {
        final MediatorLiveData<RobotBaseDeviceInfo> mediatorLiveData = new MediatorLiveData<>();
        final RobotSetupFirmwareViewModel robotSetupFirmwareViewModel = this.this$0;
        TPIoTClientManager tPIoTClientManager = robotSetupFirmwareViewModel.mTPIoTClientManager;
        if (tPIoTClientManager == null) {
            kotlin.jvm.internal.j.y("mTPIoTClientManager");
            tPIoTClientManager = null;
        }
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = tPIoTClientManager.Q0();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel$robotBaseDeviceInfo$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> devices) {
                Object next;
                kotlin.jvm.internal.j.g(devices, "devices");
                RobotSetupFirmwareViewModel robotSetupFirmwareViewModel2 = robotSetupFirmwareViewModel;
                Iterator<T> it = devices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) next;
                    if (baseALIoTDevice.isRobot() && kotlin.jvm.internal.j.c(baseALIoTDevice.getDeviceIdMD5(), robotSetupFirmwareViewModel2.deviceIdM5)) {
                        break;
                    }
                }
                BaseALIoTDevice baseALIoTDevice2 = (BaseALIoTDevice) next;
                ALRobotDevice aLRobotDevice = baseALIoTDevice2 instanceof ALRobotDevice ? (ALRobotDevice) baseALIoTDevice2 : null;
                mediatorLiveData.postValue(aLRobotDevice != null ? aLRobotDevice.getRobotBaseDeviceInfo() : null);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.robot.onboarding.viewmodel.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSetupFirmwareViewModel$robotBaseDeviceInfo$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
