package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "remove_iot_deviceResponse")
public class RemoveIotDeviceResponse {

    @Element(name = "remove_iot_deviceResult", required = false)
    private String removeIotDeviceResult;

    public String getRemoveIotDeviceResult() {
        return this.removeIotDeviceResult;
    }

    public void setRemoveIotDeviceResult(String str) {
        this.removeIotDeviceResult = str;
    }
}
