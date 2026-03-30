package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_wan_configResponse")
public class SetWanConfigResponse {

    @Element(name = "set_wan_configResult", required = false)
    private String setWanConfigResult;

    public String getSetWanConfigResult() {
        return this.setWanConfigResult;
    }

    public void setSetWanConfigResult(String str) {
        this.setWanConfigResult = str;
    }
}
