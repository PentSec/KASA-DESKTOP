package com.tplink.iot.dailysummary.network.bean.params;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryCreateEventParams {
    private String date;
    private String eventId;

    public String getDate() {
        return this.date;
    }

    public String getEventId() {
        return this.eventId;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public String toString() {
        return "SummaryCreateEventParams{date='" + this.date + "', eventId='" + this.eventId + "'}";
    }
}
