package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_wirelessResponse")
public class SetWirelessResponse {

    @Element(name = "set_wirelessResult", required = false)
    private String setWirelessResult;

    public String getSetWirelessResult() {
        return this.setWirelessResult;
    }

    public void setSetWirelessResult(String str) {
        this.setWirelessResult = str;
    }
}
