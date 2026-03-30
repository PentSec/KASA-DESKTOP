package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "rebootResponse")
public class RebootResponse {

    @Element(name = "rebootResult", required = false)
    private String rebootResult;

    public String getRebootResult() {
        return this.rebootResult;
    }

    public void setRebootResult(String str) {
        this.rebootResult = str;
    }
}
