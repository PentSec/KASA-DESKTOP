package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "remove_failed_iot_device")
public class RemoveFailedIotDevice {

    @Element(name = "device_address", required = false)
    private DeviceAddress deviceAddress;

    @Element(name = "device_uid", required = false)
    private String deviceUid;

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    public DeviceAddress getDeviceAddress() {
        return this.deviceAddress;
    }

    public String getDeviceUid() {
        return this.deviceUid;
    }

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public void setDeviceAddress(DeviceAddress deviceAddress) {
        this.deviceAddress = deviceAddress;
    }

    public void setDeviceUid(String str) {
        this.deviceUid = str;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }
}
