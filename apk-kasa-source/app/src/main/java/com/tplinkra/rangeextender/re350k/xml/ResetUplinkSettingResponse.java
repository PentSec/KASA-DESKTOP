package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "reset_uplink_settingResponse")
public class ResetUplinkSettingResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "reset_uplink_settingResult", required = false)
    private String resetUplinkSettingResult;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public String getResetUplinkSettingResult() {
        return this.resetUplinkSettingResult;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setResetUplinkSettingResult(String str) {
        this.resetUplinkSettingResult = str;
    }
}
