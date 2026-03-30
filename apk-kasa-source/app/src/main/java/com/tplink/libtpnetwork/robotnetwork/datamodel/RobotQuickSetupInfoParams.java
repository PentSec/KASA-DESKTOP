package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.LoginAccountParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotQuickSetupInfoParams;", "", "wireless", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "account", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/LoginAccountParams;", "time", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/DeviceTimeParams;", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/LoginAccountParams;Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/DeviceTimeParams;)V", "getAccount", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/LoginAccountParams;", AbstractSmartDevice.getTime, "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/DeviceTimeParams;", "getWireless", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotQuickSetupInfoParams {
    private final LoginAccountParams account;
    private final DeviceTimeParams time;
    private final WirelessScanInfoBean wireless;

    public RobotQuickSetupInfoParams(WirelessScanInfoBean wireless, LoginAccountParams account, DeviceTimeParams time) {
        j.h(wireless, "wireless");
        j.h(account, "account");
        j.h(time, "time");
        this.wireless = wireless;
        this.account = account;
        this.time = time;
    }

    public static /* synthetic */ RobotQuickSetupInfoParams copy$default(RobotQuickSetupInfoParams robotQuickSetupInfoParams, WirelessScanInfoBean wirelessScanInfoBean, LoginAccountParams loginAccountParams, DeviceTimeParams deviceTimeParams, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            wirelessScanInfoBean = robotQuickSetupInfoParams.wireless;
        }
        if ((i11 & 2) != 0) {
            loginAccountParams = robotQuickSetupInfoParams.account;
        }
        if ((i11 & 4) != 0) {
            deviceTimeParams = robotQuickSetupInfoParams.time;
        }
        return robotQuickSetupInfoParams.copy(wirelessScanInfoBean, loginAccountParams, deviceTimeParams);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WirelessScanInfoBean getWireless() {
        return this.wireless;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LoginAccountParams getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeviceTimeParams getTime() {
        return this.time;
    }

    public final RobotQuickSetupInfoParams copy(WirelessScanInfoBean wireless, LoginAccountParams account, DeviceTimeParams time) {
        j.h(wireless, "wireless");
        j.h(account, "account");
        j.h(time, "time");
        return new RobotQuickSetupInfoParams(wireless, account, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotQuickSetupInfoParams)) {
            return false;
        }
        RobotQuickSetupInfoParams robotQuickSetupInfoParams = (RobotQuickSetupInfoParams) other;
        return j.c(this.wireless, robotQuickSetupInfoParams.wireless) && j.c(this.account, robotQuickSetupInfoParams.account) && j.c(this.time, robotQuickSetupInfoParams.time);
    }

    public final LoginAccountParams getAccount() {
        return this.account;
    }

    public final DeviceTimeParams getTime() {
        return this.time;
    }

    public final WirelessScanInfoBean getWireless() {
        return this.wireless;
    }

    public int hashCode() {
        return (((this.wireless.hashCode() * 31) + this.account.hashCode()) * 31) + this.time.hashCode();
    }

    public String toString() {
        return "RobotQuickSetupInfoParams(wireless=" + this.wireless + ", account=" + this.account + ", time=" + this.time + ')';
    }
}
