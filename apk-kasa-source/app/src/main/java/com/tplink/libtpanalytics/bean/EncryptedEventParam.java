package com.tplink.libtpanalytics.bean;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class EncryptedEventParam {

    @c("taid")
    private String accountId;

    @c("ac")
    private String action;

    @c("cg")
    private String category;

    @c("ct")
    private String content;

    @c("lb")
    private String label;

    @c("lsc")
    private String lastScreenClass;

    @c("lsn")
    private String lastScreenName;

    @c("lv")
    private String lastVersion;

    @c("nt")
    private String netWorkType;

    @c("sc")
    private String screenClass;

    @c("sn")
    private String screenName;

    @c("va")
    private String value;

    public String getAccountId() {
        return this.accountId;
    }

    public String getAction() {
        return this.action;
    }

    public String getCategory() {
        return this.category;
    }

    public String getContent() {
        return this.content;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLastScreenClass() {
        return this.lastScreenClass;
    }

    public String getLastScreenName() {
        return this.lastScreenName;
    }

    public String getLastVersion() {
        return this.lastVersion;
    }

    public String getNetWorkType() {
        return this.netWorkType;
    }

    public String getScreenClass() {
        return this.screenClass;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public String getValue() {
        return this.value;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setLastScreenClass(String str) {
        this.lastScreenClass = str;
    }

    public void setLastScreenName(String str) {
        this.lastScreenName = str;
    }

    public void setLastVersion(String str) {
        this.lastVersion = str;
    }

    public void setNetWorkType(String str) {
        this.netWorkType = str;
    }

    public void setScreenClass(String str) {
        this.screenClass = str;
    }

    public void setScreenName(String str) {
        this.screenName = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "EncryptedEventParam{screenClass='" + this.screenClass + "', screenName='" + this.screenName + "', netWorkType='" + this.netWorkType + "', lastScreenClass='" + this.lastScreenClass + "', lastScreenName='" + this.lastScreenName + "', category='" + this.category + "', action='" + this.action + "', label='" + this.label + "', value='" + this.value + "', lastVersion='" + this.lastVersion + "', content='" + this.content + "', accountId='" + this.accountId + "'}";
    }
}
