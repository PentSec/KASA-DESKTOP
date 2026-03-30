package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_wan_configResponse")
public class GetWanConfigResponse {

    @Element(name = "get_wan_configResult", required = false)
    private String getWanConfigResult;

    @Element(name = "WanConfig", required = false)
    private WanConfig wanConfig;

    public String getGetWanConfigResult() {
        return this.getWanConfigResult;
    }

    public WanConfig getWanConfig() {
        return this.wanConfig;
    }

    public void setGetWanConfigResult(String str) {
        this.getWanConfigResult = str;
    }

    public void setWanConfig(WanConfig wanConfig) {
        this.wanConfig = wanConfig;
    }
}
