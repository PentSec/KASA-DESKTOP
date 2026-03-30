package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "get_device_nameResponse")
public class GetDeviceNameResponse {

    @Element(name = "DeviceName", required = false)
    private String deviceName;

    @Element(name = "get_device_nameResult", required = false)
    private String getDeviceNameResult;

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getGetDeviceNameResult() {
        return this.getDeviceNameResult;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setGetDeviceNameResult(String str) {
        this.getDeviceNameResult = str;
    }
}
