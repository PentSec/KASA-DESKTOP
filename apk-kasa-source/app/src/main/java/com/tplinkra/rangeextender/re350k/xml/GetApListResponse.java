package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "get_ap_listResponse")
public class GetApListResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "ApList", required = false)
    private ApList apList;

    @Element(name = "get_ap_listResult", required = false)
    private String getApListResult;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public ApList getApList() {
        return this.apList;
    }

    public String getGetApListResult() {
        return this.getApListResult;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setApList(ApList apList) {
        this.apList = apList;
    }

    public void setGetApListResult(String str) {
        this.getApListResult = str;
    }
}
