package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_device_nameResponse")
public class SetDeviceNameResponse {

    @Element(name = "set_device_nameResult", required = false)
    private String setDeviceNameResult;

    public String getSetDeviceNameResult() {
        return this.setDeviceNameResult;
    }

    public void setSetDeviceNameResult(String str) {
        this.setDeviceNameResult = str;
    }
}
