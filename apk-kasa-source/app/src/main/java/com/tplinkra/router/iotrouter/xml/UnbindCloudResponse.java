package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "unbind_cloudResponse")
public class UnbindCloudResponse {

    @Element(name = "cloud_status", required = false)
    private Integer cloudStatus;

    @Element(name = "unbind_cloudResult", required = false)
    private String unbindCloudResult;

    public Integer getCloudStatus() {
        return this.cloudStatus;
    }

    public String getUnbindCloudResult() {
        return this.unbindCloudResult;
    }

    public void setCloudStatus(Integer num) {
        this.cloudStatus = num;
    }

    public void setUnbindCloudResult(String str) {
        this.unbindCloudResult = str;
    }
}
