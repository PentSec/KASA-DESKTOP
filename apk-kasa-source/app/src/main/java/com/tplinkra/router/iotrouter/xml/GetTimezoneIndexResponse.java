package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_timezone_indexResponse")
public class GetTimezoneIndexResponse {

    @Element(name = "get_timezone_indexResult", required = false)
    private String getTimezoneIndexResult;

    @Element(name = "timezone_index", required = false)
    private Integer timezoneIndex;

    public String getGetTimezoneIndexResult() {
        return this.getTimezoneIndexResult;
    }

    public Integer getTimezoneIndex() {
        return this.timezoneIndex;
    }

    public void setGetTimezoneIndexResult(String str) {
        this.getTimezoneIndexResult = str;
    }

    public void setTimezoneIndex(Integer num) {
        this.timezoneIndex = num;
    }
}
