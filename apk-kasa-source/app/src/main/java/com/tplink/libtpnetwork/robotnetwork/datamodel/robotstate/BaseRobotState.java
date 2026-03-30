package com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate;

import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BaseRobotState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016R\u001a\u0010\u0011\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/BaseRobotState;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "Lpf0/j;", "buildMap", "buildMapDone", "startClean", "pauseClean", "gotoCharge", "remoteMoveTo", "remoteMoving", "arriveAtBaseStation", "startCollectDust", "stopCollectDust", "arriveAtPosition", "stopGotoCharge", "stopClean", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "mDevice", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "getMDevice", "()Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;)V", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class BaseRobotState implements RobotState {
    public static final String EXCEPTION_INFO = "当前状态无法执行此操作！";
    private final RobotBaseDeviceInfo mDevice;

    public BaseRobotState(RobotBaseDeviceInfo mDevice) {
        j.h(mDevice, "mDevice");
        this.mDevice = mDevice;
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void arriveAtBaseStation() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void arriveAtPosition() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void buildMap() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void buildMapDone() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    protected final RobotBaseDeviceInfo getMDevice() {
        return this.mDevice;
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void gotoCharge() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public boolean operate(RobotState.RobotOperation robotOperation) {
        return RobotState.DefaultImpls.operate(this, robotOperation);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void pauseClean() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void remoteMoveTo() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void remoteMoving() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void startClean() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void startCollectDust() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void stopClean() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void stopCollectDust() {
        throw new RuntimeException(EXCEPTION_INFO);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void stopGotoCharge() {
        throw new RuntimeException(EXCEPTION_INFO);
    }
}
