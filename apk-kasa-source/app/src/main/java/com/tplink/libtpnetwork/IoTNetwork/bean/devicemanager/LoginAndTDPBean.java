package com.tplink.libtpnetwork.IoTNetwork.bean.devicemanager;

import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LoginAndTDPBean implements Serializable {
    private Boolean loginResult;
    private Map<String, TPDiscoverDevice> tDPIoTDeviceMap;

    public LoginAndTDPBean(Boolean bool, Map<String, TPDiscoverDevice> map) {
        this.loginResult = bool;
        this.tDPIoTDeviceMap = map;
    }

    public Boolean getLoginResult() {
        return this.loginResult;
    }

    public Map<String, TPDiscoverDevice> getTDPIoTDeviceMap() {
        return this.tDPIoTDeviceMap;
    }

    public void setLoginResult(Boolean bool) {
        this.loginResult = bool;
    }

    public void setTDPIoTDeviceMap(Map<String, TPDiscoverDevice> map) {
        this.tDPIoTDeviceMap = map;
    }
}
