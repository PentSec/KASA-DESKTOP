package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_regionResponse")
public class GetRegionResponse {

    @Element(name = "get_regionResult", required = false)
    private String getRegionResult;

    @Element(name = AuthenticationConstants.FACET_REGION, required = false)
    private String region;

    public String getGetRegionResult() {
        return this.getRegionResult;
    }

    public String getRegion() {
        return this.region;
    }

    public void setGetRegionResult(String str) {
        this.getRegionResult = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }
}
