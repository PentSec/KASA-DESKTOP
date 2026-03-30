package com.tplink.cloud.bean.webservice.params;

import com.google.gson.j;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class DataCollectRequestParams {
    private String accountId;

    @c("el")
    private List<DataCollectEventBean> eventList;

    @c("ex")
    private j extension;

    @c("lg")
    private String language;

    @c("sr")
    private String source;

    @c("srp")
    private j sourceParams;

    @c("tz")
    private Integer timeZone;
    private String uvi;

    public void addEvent(DataCollectEventBean dataCollectEventBean) {
        if (this.eventList == null) {
            this.eventList = new ArrayList();
        }
        this.eventList.add(dataCollectEventBean);
    }

    public String getAccountId() {
        return this.accountId;
    }

    public List<DataCollectEventBean> getEventList() {
        return this.eventList;
    }

    public j getExtension() {
        return this.extension;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getSource() {
        return this.source;
    }

    public j getSourceParams() {
        return this.sourceParams;
    }

    public Integer getTimeZone() {
        return this.timeZone;
    }

    public String getUvi() {
        return this.uvi;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setEventList(ArrayList<DataCollectEventBean> arrayList) {
        this.eventList = arrayList;
    }

    public void setExtension(j jVar) {
        this.extension = jVar;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setSourceParams(j jVar) {
        this.sourceParams = jVar;
    }

    public void setTimeZone(Integer num) {
        this.timeZone = num;
    }

    public void setUvi(String str) {
        this.uvi = str;
    }
}
