package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "reset_downlink_settingResponse")
public class ResetDownlinkSettingResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "reset_downlink_settingResult", required = false)
    private String resetDownlinkSettingResult;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public String getResetDownlinkSettingResult() {
        return this.resetDownlinkSettingResult;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setResetDownlinkSettingResult(String str) {
        this.resetDownlinkSettingResult = str;
    }
}
