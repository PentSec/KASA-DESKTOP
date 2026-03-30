package com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate;

import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RemoteMovingState;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/BaseRobotState;", "Lpf0/j;", "arriveAtPosition", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "device", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RemoteMovingState extends BaseRobotState {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteMovingState(RobotBaseDeviceInfo device) {
        super(device);
        j.h(device, "device");
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void arriveAtPosition() {
        RobotBaseDeviceInfo mDevice = getMDevice();
        mDevice.setCurRobotState(mDevice.getPauseState());
    }
}
