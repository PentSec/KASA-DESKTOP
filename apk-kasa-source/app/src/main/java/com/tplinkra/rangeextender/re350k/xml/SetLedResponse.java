package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_ledResponse")
public class SetLedResponse {

    @Element(name = "RouterLedStatus", required = false)
    private String routerLedStatus;

    @Element(name = "set_ledResult", required = false)
    private String setLedResult;

    public String getRouterLedStatus() {
        return this.routerLedStatus;
    }

    public String getSetLedResult() {
        return this.setLedResult;
    }

    public void setRouterLedStatus(String str) {
        this.routerLedStatus = str;
    }

    public void setSetLedResult(String str) {
        this.setLedResult = str;
    }
}
