package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "WlanInterface")
public class WlanInterface {

    @Element(name = EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, required = false)
    private Boolean enabled;

    @Element(name = "password_change_frequency", required = false)
    private String passwordChangeFrequency;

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

    public Boolean getEnabled() {
        return this.enabled;
    }

    public String getPasswordChangeFrequency() {
        return this.passwordChangeFrequency;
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

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setPasswordChangeFrequency(String str) {
        this.passwordChangeFrequency = str;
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
