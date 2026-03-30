package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "close_iot_network_enrollmentResponse")
public class CloseIotNetworkEnrollmentResponse {

    @Element(name = "close_iot_network_enrollmentResult", required = false)
    private String closeIotNetworkEnrollmentResult;

    public String getCloseIotNetworkEnrollmentResult() {
        return this.closeIotNetworkEnrollmentResult;
    }

    public void setCloseIotNetworkEnrollmentResult(String str) {
        this.closeIotNetworkEnrollmentResult = str;
    }
}
