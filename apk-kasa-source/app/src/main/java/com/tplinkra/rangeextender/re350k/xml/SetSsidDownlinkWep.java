package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_ssid_downlink_wep")
public class SetSsidDownlinkWep {

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "WirelessWepSetting", required = false)
    private WirelessWepSetting wirelessWepSetting;

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public WirelessWepSetting getWirelessWepSetting() {
        return this.wirelessWepSetting;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setWirelessWepSetting(WirelessWepSetting wirelessWepSetting) {
        this.wirelessWepSetting = wirelessWepSetting;
    }
}
