package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_wireless_configResponse")
public class GetWirelessConfigResponse {

    @Element(name = "get_wireless_configResult", required = false)
    private String getWirelessConfigResult;

    @Element(name = "WlanConfig", required = false)
    private WlanConfig wlanConfig;

    public String getGetWirelessConfigResult() {
        return this.getWirelessConfigResult;
    }

    public WlanConfig getWlanConfig() {
        return this.wlanConfig;
    }

    public void setGetWirelessConfigResult(String str) {
        this.getWirelessConfigResult = str;
    }

    public void setWlanConfig(WlanConfig wlanConfig) {
        this.wlanConfig = wlanConfig;
    }
}
