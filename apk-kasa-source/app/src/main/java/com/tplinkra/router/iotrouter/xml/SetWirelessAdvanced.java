package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_wireless_advanced")
public class SetWirelessAdvanced {

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "security_type", required = false)
    private SecurityType securityType;

    @Element(name = "ssid", required = false)
    private String ssid;

    @Element(name = "WepInfo", required = false)
    private WepInfo wepInfo;

    @Element(name = "wireless_band", required = false)
    private String wirelessBand;

    @Element(name = "WpaInfo", required = false)
    private WpaInfo wpaInfo;

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public SecurityType getSecurityType() {
        return this.securityType;
    }

    public String getSsid() {
        return this.ssid;
    }

    public WepInfo getWepInfo() {
        return this.wepInfo;
    }

    public String getWirelessBand() {
        return this.wirelessBand;
    }

    public WpaInfo getWpaInfo() {
        return this.wpaInfo;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setSecurityType(SecurityType securityType) {
        this.securityType = securityType;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setWepInfo(WepInfo wepInfo) {
        this.wepInfo = wepInfo;
    }

    public void setWirelessBand(String str) {
        this.wirelessBand = str;
    }

    public void setWpaInfo(WpaInfo wpaInfo) {
        this.wpaInfo = wpaInfo;
    }
}
