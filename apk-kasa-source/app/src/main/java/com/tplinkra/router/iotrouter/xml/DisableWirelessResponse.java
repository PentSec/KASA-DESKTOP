package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "disable_wirelessResponse")
public class DisableWirelessResponse {

    @Element(name = "disable_wirelessResult", required = false)
    private String disableWirelessResult;

    public String getDisableWirelessResult() {
        return this.disableWirelessResult;
    }

    public void setDisableWirelessResult(String str) {
        this.disableWirelessResult = str;
    }
}
