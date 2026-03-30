package com.tplink.libtpstreampreconnect.bean;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NatBean {
    private String deviceIdMD5;
    private DeviceModel deviceModel;
    private int errorCode;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    private String f71364ip;
    private int port;
    private int portId;
    private List<NatStatistics> statistics;

    public void addStatistics(NatStatistics natStatistics) {
        if (this.statistics == null) {
            this.statistics = new ArrayList();
        }
        this.statistics.add(natStatistics);
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public DeviceModel getDeviceModel() {
        return this.deviceModel;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getIp() {
        return this.f71364ip;
    }

    public int getPort() {
        return this.port;
    }

    public int getPortId() {
        return this.portId;
    }

    public List<NatStatistics> getStatistics() {
        return this.statistics;
    }

    public void setDeviceIdMD5(String deviceIdMD5) {
        this.deviceIdMD5 = deviceIdMD5;
    }

    public void setDeviceModel(DeviceModel deviceModel) {
        this.deviceModel = deviceModel;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setIp(String ip2) {
        this.f71364ip = ip2;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setPortId(int portId) {
        this.portId = portId;
    }

    public String toString() {
        return "MAC : " + this.deviceIdMD5 + "\nIP : " + this.f71364ip + "\nportId : " + this.portId + "\nport : " + this.port + "\nerrorCode : " + this.errorCode + "\nDeviceModel : " + this.deviceModel.value() + "\n";
    }
}
