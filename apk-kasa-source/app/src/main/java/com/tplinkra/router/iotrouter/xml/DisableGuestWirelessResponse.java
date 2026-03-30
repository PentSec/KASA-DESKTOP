package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "disable_guest_wirelessResponse")
public class DisableGuestWirelessResponse {

    @Element(name = "disable_guest_wirelessResult", required = false)
    private String disableGuestWirelessResult;

    public String getDisableGuestWirelessResult() {
        return this.disableGuestWirelessResult;
    }

    public void setDisableGuestWirelessResult(String str) {
        this.disableGuestWirelessResult = str;
    }
}
