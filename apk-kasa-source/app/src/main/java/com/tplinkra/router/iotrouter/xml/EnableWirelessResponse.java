package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "enable_wirelessResponse")
public class EnableWirelessResponse {

    @Element(name = "enable_wirelessResult", required = false)
    private String enableWirelessResult;

    public String getEnableWirelessResult() {
        return this.enableWirelessResult;
    }

    public void setEnableWirelessResult(String str) {
        this.enableWirelessResult = str;
    }
}
