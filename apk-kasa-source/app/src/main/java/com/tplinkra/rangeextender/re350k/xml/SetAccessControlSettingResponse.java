package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_access_control_settingResponse")
public class SetAccessControlSettingResponse {

    @Element(name = "ActionStatus", required = false)
    private String actionStatus;

    @Element(name = "set_access_control_settingResult", required = false)
    private String setAccessControlSettingResult;

    public String getActionStatus() {
        return this.actionStatus;
    }

    public String getSetAccessControlSettingResult() {
        return this.setAccessControlSettingResult;
    }

    public void setActionStatus(String str) {
        this.actionStatus = str;
    }

    public void setSetAccessControlSettingResult(String str) {
        this.setAccessControlSettingResult = str;
    }
}
