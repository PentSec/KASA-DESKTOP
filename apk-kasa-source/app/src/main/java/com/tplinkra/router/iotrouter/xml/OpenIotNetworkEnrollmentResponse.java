package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "open_iot_network_enrollmentResponse")
public class OpenIotNetworkEnrollmentResponse {

    @Element(name = "open_iot_network_enrollmentResult", required = false)
    private String openIotNetworkEnrollmentResult;

    public String getOpenIotNetworkEnrollmentResult() {
        return this.openIotNetworkEnrollmentResult;
    }

    public void setOpenIotNetworkEnrollmentResult(String str) {
        this.openIotNetworkEnrollmentResult = str;
    }
}
