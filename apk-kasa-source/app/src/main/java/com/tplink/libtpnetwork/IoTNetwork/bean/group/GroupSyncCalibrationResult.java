package com.tplink.libtpnetwork.IoTNetwork.bean.group;

import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;

/* JADX INFO: loaded from: classes6.dex */
public class GroupSyncCalibrationResult {
    private String deviceId;
    private ProgressCalibrationInfoResult result;

    public GroupSyncCalibrationResult() {
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public ProgressCalibrationInfoResult getResult() {
        return this.result;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setResult(ProgressCalibrationInfoResult progressCalibrationInfoResult) {
        this.result = progressCalibrationInfoResult;
    }

    public GroupSyncCalibrationResult(String str, ProgressCalibrationInfoResult progressCalibrationInfoResult) {
        this.deviceId = str;
        this.result = progressCalibrationInfoResult;
    }
}
