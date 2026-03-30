package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "get_uplink_rssiResponse")
public class GetUplinkRssiResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "get_uplink_rssiResult", required = false)
    private String getUplinkRssiResult;

    @Element(name = "Rssi", required = false)
    private Integer rssi;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public String getGetUplinkRssiResult() {
        return this.getUplinkRssiResult;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setGetUplinkRssiResult(String str) {
        this.getUplinkRssiResult = str;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }
}
