package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_device_nameResponse")
public class GetDeviceNameResponse {

    @Element(name = "device_name", required = false)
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
