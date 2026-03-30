package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_wireless_advancedResponse")
public class SetWirelessAdvancedResponse {

    @Element(name = "set_wireless_advancedResult", required = false)
    private String setWirelessAdvancedResult;

    public String getSetWirelessAdvancedResult() {
        return this.setWirelessAdvancedResult;
    }

    public void setSetWirelessAdvancedResult(String str) {
        this.setWirelessAdvancedResult = str;
    }
}
