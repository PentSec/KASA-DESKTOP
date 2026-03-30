package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_regionResponse")
public class SetRegionResponse {

    @Element(name = "ActionStatus", required = false)
    private String actionStatus;

    @Element(name = "set_regionResult", required = false)
    private String setRegionResult;

    public String getActionStatus() {
        return this.actionStatus;
    }

    public String getSetRegionResult() {
        return this.setRegionResult;
    }

    public void setActionStatus(String str) {
        this.actionStatus = str;
    }

    public void setSetRegionResult(String str) {
        this.setRegionResult = str;
    }
}
