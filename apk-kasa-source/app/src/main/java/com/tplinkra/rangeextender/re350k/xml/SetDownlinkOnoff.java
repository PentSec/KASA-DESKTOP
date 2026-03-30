package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_downlink_onoff")
public class SetDownlinkOnoff {

    @Element(name = "Band", required = false)
    private String band;

    @Element(name = "Enable", required = false)
    private Boolean enable;

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    public String getBand() {
        return this.band;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }
}
