package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_downlink_onoffResponse")
public class SetDownlinkOnoffResponse {

    @Element(name = "ActionStatus", required = false)
    private String actionStatus;

    @Element(name = "set_downlink_onoffResult", required = false)
    private String setDownlinkOnoffResult;

    public String getActionStatus() {
        return this.actionStatus;
    }

    public String getSetDownlinkOnoffResult() {
        return this.setDownlinkOnoffResult;
    }

    public void setActionStatus(String str) {
        this.actionStatus = str;
    }

    public void setSetDownlinkOnoffResult(String str) {
        this.setDownlinkOnoffResult = str;
    }
}
