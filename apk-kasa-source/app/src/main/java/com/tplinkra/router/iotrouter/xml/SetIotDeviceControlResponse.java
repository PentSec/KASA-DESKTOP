package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_iot_device_controlResponse")
public class SetIotDeviceControlResponse {

    @Element(name = "set_iot_device_controlResult", required = false)
    private String setIotDeviceControlResult;

    public String getSetIotDeviceControlResult() {
        return this.setIotDeviceControlResult;
    }

    public void setSetIotDeviceControlResult(String str) {
        this.setIotDeviceControlResult = str;
    }
}
