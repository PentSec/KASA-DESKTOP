package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "remove_failed_iot_deviceResponse")
public class RemoveFailedIotDeviceResponse {

    @Element(name = "remove_failed_iot_deviceResult", required = false)
    private String removeFailedIotDeviceResult;

    public String getRemoveFailedIotDeviceResult() {
        return this.removeFailedIotDeviceResult;
    }

    public void setRemoveFailedIotDeviceResult(String str) {
        this.removeFailedIotDeviceResult = str;
    }
}
