package com.tplink.libtpnetwork.IoTNetwork.bean.devicemanager;

import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CloudAndTDPBean implements Serializable {
    private Map<String, TPDiscoverDevice> discoverDeviceMap;
    private IoTResult<List<TCDeviceBean>> tCDeviceListResult;
    private IoTResult<List<ThingDevice>> thingDeviceListResult;

    public CloudAndTDPBean(IoTResult<List<TCDeviceBean>> ioTResult, Map<String, TPDiscoverDevice> map) {
        this.tCDeviceListResult = ioTResult;
        this.discoverDeviceMap = map;
    }

    public Map<String, TPDiscoverDevice> getDiscoverDeviceMap() {
        return this.discoverDeviceMap;
    }

    public IoTResult<List<TCDeviceBean>> getTCDeviceListResult() {
        return this.tCDeviceListResult;
    }

    public IoTResult<List<ThingDevice>> getThingDeviceListResult() {
        return this.thingDeviceListResult;
    }

    public void setDiscoverDeviceMap(Map<String, TPDiscoverDevice> map) {
        this.discoverDeviceMap = map;
    }

    public void setTCDeviceListResult(IoTResult<List<TCDeviceBean>> ioTResult) {
        this.tCDeviceListResult = ioTResult;
    }

    public void setThingDeviceListResult(IoTResult<List<ThingDevice>> ioTResult) {
        this.thingDeviceListResult = ioTResult;
    }

    public CloudAndTDPBean(IoTResult<List<TCDeviceBean>> ioTResult, IoTResult<List<ThingDevice>> ioTResult2, Map<String, TPDiscoverDevice> map) {
        this.tCDeviceListResult = ioTResult;
        this.thingDeviceListResult = ioTResult2;
        this.discoverDeviceMap = map;
    }
}
