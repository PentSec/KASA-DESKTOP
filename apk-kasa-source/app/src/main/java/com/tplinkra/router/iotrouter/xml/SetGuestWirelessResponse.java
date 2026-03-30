package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_guest_wirelessResponse")
public class SetGuestWirelessResponse {

    @Element(name = "password", required = false)
    private String password;

    @Element(name = "set_guest_wirelessResult", required = false)
    private String setGuestWirelessResult;

    public String getPassword() {
        return this.password;
    }

    public String getSetGuestWirelessResult() {
        return this.setGuestWirelessResult;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSetGuestWirelessResult(String str) {
        this.setGuestWirelessResult = str;
    }
}
