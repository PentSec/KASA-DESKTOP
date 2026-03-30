package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_screen_access_pinResponse")
public class GetScreenAccessPinResponse {

    @Element(name = EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, required = false)
    private Boolean enabled;

    @Element(name = "get_screen_access_pinResult", required = false)
    private String getScreenAccessPinResult;

    @Element(name = "pincode", required = false)
    private String pincode;

    public Boolean getEnabled() {
        return this.enabled;
    }

    public String getGetScreenAccessPinResult() {
        return this.getScreenAccessPinResult;
    }

    public String getPincode() {
        return this.pincode;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setGetScreenAccessPinResult(String str) {
        this.getScreenAccessPinResult = str;
    }

    public void setPincode(String str) {
        this.pincode = str;
    }
}
