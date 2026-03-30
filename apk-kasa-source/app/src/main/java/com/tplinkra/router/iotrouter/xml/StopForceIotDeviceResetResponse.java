package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "stop_force_iot_device_resetResponse")
public class StopForceIotDeviceResetResponse {

    @Element(name = "stop_force_iot_device_resetResult", required = false)
    private String stopForceIotDeviceResetResult;

    public String getStopForceIotDeviceResetResult() {
        return this.stopForceIotDeviceResetResult;
    }

    public void setStopForceIotDeviceResetResult(String str) {
        this.stopForceIotDeviceResetResult = str;
    }
}
