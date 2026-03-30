package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_iot_device_nameResponse")
public class SetIotDeviceNameResponse {

    @Element(name = "set_iot_device_nameResult", required = false)
    private String setIotDeviceNameResult;

    public String getSetIotDeviceNameResult() {
        return this.setIotDeviceNameResult;
    }

    public void setSetIotDeviceNameResult(String str) {
        this.setIotDeviceNameResult = str;
    }
}
