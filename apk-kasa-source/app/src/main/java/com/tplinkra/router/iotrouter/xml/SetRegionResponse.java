package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_regionResponse")
public class SetRegionResponse {

    @Element(name = "set_regionResult", required = false)
    private String setRegionResult;

    public String getSetRegionResult() {
        return this.setRegionResult;
    }

    public void setSetRegionResult(String str) {
        this.setRegionResult = str;
    }
}
