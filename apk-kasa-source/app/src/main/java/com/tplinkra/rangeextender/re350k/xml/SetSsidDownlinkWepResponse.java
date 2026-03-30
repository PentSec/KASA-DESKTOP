package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_ssid_downlink_wepResponse")
public class SetSsidDownlinkWepResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "set_ssid_downlink_wepResult", required = false)
    private String setSsidDownlinkWepResult;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public String getSetSsidDownlinkWepResult() {
        return this.setSsidDownlinkWepResult;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setSetSsidDownlinkWepResult(String str) {
        this.setSsidDownlinkWepResult = str;
    }
}
