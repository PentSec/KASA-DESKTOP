package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RunShortCutResultBean {
    private int code;
    private List<String> failedDeviceNames;
    private String smartId;
    private String smartName;

    public RunShortCutResultBean(String str, int i11) {
        this.smartId = str;
        this.code = i11;
    }

    public int getCode() {
        return this.code;
    }

    @Nullable
    public List<String> getFailedDeviceNames() {
        return this.failedDeviceNames;
    }

    public String getSmartId() {
        return this.smartId;
    }

    @Nullable
    public String getSmartName() {
        return this.smartName;
    }

    public boolean isSuccess() {
        return this.code == 0;
    }

    public void setCode(int i11) {
        this.code = i11;
    }

    public void setFailedDeviceNames(@Nullable List<String> list) {
        this.failedDeviceNames = list;
    }

    public void setSmartId(String str) {
        this.smartId = str;
    }

    public void setSmartName(@Nullable String str) {
        this.smartName = str;
    }

    public RunShortCutResultBean(String str, int i11, List<String> list) {
        this.smartId = str;
        this.code = i11;
        this.failedDeviceNames = list;
    }
}
