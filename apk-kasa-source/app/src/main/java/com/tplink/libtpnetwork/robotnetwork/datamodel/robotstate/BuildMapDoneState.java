package com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate;

import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/BuildMapDoneState;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/BaseRobotState;", "Lpf0/j;", "buildMap", "buildMapDone", "startClean", "pauseClean", "gotoCharge", "remoteMoveTo", "remoteMoving", "arriveAtBaseStation", "startCollectDust", "stopCollectDust", "arriveAtPosition", "stopGotoCharge", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/GotoChargeState;", "mGotoChargeState", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/GotoChargeState;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "device", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BuildMapDoneState extends BaseRobotState {
    private final GotoChargeState mGotoChargeState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildMapDoneState(RobotBaseDeviceInfo device) {
        super(device);
        j.h(device, "device");
        this.mGotoChargeState = new GotoChargeState(device);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void arriveAtBaseStation() {
        this.mGotoChargeState.arriveAtBaseStation();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void arriveAtPosition() {
        this.mGotoChargeState.arriveAtPosition();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void buildMap() {
        this.mGotoChargeState.buildMap();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void buildMapDone() {
        this.mGotoChargeState.buildMapDone();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void gotoCharge() {
        this.mGotoChargeState.gotoCharge();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void pauseClean() {
        this.mGotoChargeState.pauseClean();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void remoteMoveTo() {
        this.mGotoChargeState.remoteMoveTo();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void remoteMoving() {
        this.mGotoChargeState.remoteMoving();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void startClean() {
        this.mGotoChargeState.startClean();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void startCollectDust() {
        this.mGotoChargeState.startCollectDust();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void stopCollectDust() {
        this.mGotoChargeState.stopCollectDust();
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BaseRobotState, com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState
    public void stopGotoCharge() {
        this.mGotoChargeState.stopGotoCharge();
    }
}
