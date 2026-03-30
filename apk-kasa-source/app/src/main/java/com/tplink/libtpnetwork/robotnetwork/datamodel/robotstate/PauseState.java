package com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate;

import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/PauseState;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/BaseRobotState;", "Lpf0/j;", "startClean", "gotoCharge", "stopClean", "pauseClean", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "device", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PauseState extends BaseRobotState {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PauseState(RobotBaseDeviceInfo device) {
        super(device);
        j.h(device, "device");
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void gotoCharge() {
        RobotBaseDeviceInfo mDevice = getMDevice();
        mDevice.setCurRobotState(mDevice.getGotoChargeState());
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void pauseClean() {
        RobotBaseDeviceInfo mDevice = getMDevice();
        mDevice.setCurRobotState(mDevice.getBuildMapPauseState());
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void startClean() {
        RobotBaseDeviceInfo mDevice = getMDevice();
        mDevice.setCurRobotState(mDevice.getCleanState());
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void stopClean() {
        RobotBaseDeviceInfo mDevice = getMDevice();
        mDevice.setCurRobotState(mDevice.getStandbyState());
    }
}
