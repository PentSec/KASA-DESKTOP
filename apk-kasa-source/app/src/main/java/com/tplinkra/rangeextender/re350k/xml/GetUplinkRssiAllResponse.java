package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "get_uplink_rssi_allResponse")
public class GetUplinkRssiAllResponse {

    @Element(name = "ActionStatus", required = false)
    private ActionStatus actionStatus;

    @Element(name = "get_uplink_rssi_allResult", required = false)
    private String getUplinkRssiAllResult;

    @Element(name = "Rssi2G", required = false)
    private Integer rssi2G;

    @Element(name = "Rssi5G", required = false)
    private Integer rssi5G;

    public ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public String getGetUplinkRssiAllResult() {
        return this.getUplinkRssiAllResult;
    }

    public Integer getRssi2G() {
        return this.rssi2G;
    }

    public Integer getRssi5G() {
        return this.rssi5G;
    }

    public void setActionStatus(ActionStatus actionStatus) {
        this.actionStatus = actionStatus;
    }

    public void setGetUplinkRssiAllResult(String str) {
        this.getUplinkRssiAllResult = str;
    }

    public void setRssi2G(Integer num) {
        this.rssi2G = num;
    }

    public void setRssi5G(Integer num) {
        this.rssi5G = num;
    }
}
