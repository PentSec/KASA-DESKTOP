package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_locationResponse")
public class SetLocationResponse {

    @Element(name = "set_locationResult", required = false)
    private String setLocationResult;

    public String getSetLocationResult() {
        return this.setLocationResult;
    }

    public void setSetLocationResult(String str) {
        this.setLocationResult = str;
    }
}
