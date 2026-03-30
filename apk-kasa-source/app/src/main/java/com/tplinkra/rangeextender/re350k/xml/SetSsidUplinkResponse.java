package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_ssid_uplinkResponse")
public class SetSsidUplinkResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "set_ssid_uplinkResult", required = false)
    private String setSsidUplinkResult;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public String getSetSsidUplinkResult() {
        return this.setSsidUplinkResult;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setSetSsidUplinkResult(String str) {
        this.setSsidUplinkResult = str;
    }
}
