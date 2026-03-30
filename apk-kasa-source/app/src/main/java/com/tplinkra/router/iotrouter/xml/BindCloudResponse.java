package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "bind_cloudResponse")
public class BindCloudResponse {

    @Element(name = "bind_cloudResult", required = false)
    private String bindCloudResult;

    @Element(name = "cloud_status", required = false)
    private Integer cloudStatus;

    public String getBindCloudResult() {
        return this.bindCloudResult;
    }

    public Integer getCloudStatus() {
        return this.cloudStatus;
    }

    public void setBindCloudResult(String str) {
        this.bindCloudResult = str;
    }

    public void setCloudStatus(Integer num) {
        this.cloudStatus = num;
    }
}
