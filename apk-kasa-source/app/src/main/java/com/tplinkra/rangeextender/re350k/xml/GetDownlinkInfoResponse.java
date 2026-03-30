package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "get_downlink_infoResponse")
public class GetDownlinkInfoResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "DownlinkList", required = false)
    private DownlinkList downlinkList;

    @Element(name = "get_downlink_infoResult", required = false)
    private String getDownlinkInfoResult;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public DownlinkList getDownlinkList() {
        return this.downlinkList;
    }

    public String getGetDownlinkInfoResult() {
        return this.getDownlinkInfoResult;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setDownlinkList(DownlinkList downlinkList) {
        this.downlinkList = downlinkList;
    }

    public void setGetDownlinkInfoResult(String str) {
        this.getDownlinkInfoResult = str;
    }
}
