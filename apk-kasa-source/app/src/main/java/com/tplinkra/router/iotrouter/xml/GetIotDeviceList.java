package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_iot_device_list")
public class GetIotDeviceList {

    @Element(name = "devices_count", required = false)
    private Integer devicesCount;

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "network_type", required = false)
    private NetworkType networkType;

    @Element(name = "start_index", required = false)
    private Integer startIndex;

    public Integer getDevicesCount() {
        return this.devicesCount;
    }

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public NetworkType getNetworkType() {
        return this.networkType;
    }

    public Integer getStartIndex() {
        return this.startIndex;
    }

    public void setDevicesCount(Integer num) {
        this.devicesCount = num;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setNetworkType(NetworkType networkType) {
        this.networkType = networkType;
    }

    public void setStartIndex(Integer num) {
        this.startIndex = num;
    }
}
