package com.tplink.iot.firebase;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class CloudMessageBean implements Serializable {
    private String alias;
    private String content;
    private String date;
    private int deviceCount;
    private String deviceId;
    private String eventId;
    private String imgUrl;
    private String localTime;
    private String messageId;
    private String messageType;
    private String pushMsgMethod;
    private String repeatedEventTag;
    private String summaryDate;
    private String taskId;
    private String timestamp;
    private String title;
    private String tssProvisionees;
    private String userName;
    private String uuid;
    private String verificationCode;

    public CloudMessageBean(String str, String str2, String str3) {
        this.messageId = str;
        this.messageType = str2;
        this.timestamp = str3;
    }

    public void copy(CloudMessageBean cloudMessageBean) {
        this.messageId = cloudMessageBean.getMessageId();
        this.title = cloudMessageBean.getTitle();
        this.content = cloudMessageBean.getContent();
        this.messageType = cloudMessageBean.getMessageType();
        this.timestamp = cloudMessageBean.getTimestamp();
        this.deviceCount = cloudMessageBean.getDeviceCount();
        this.userName = cloudMessageBean.getUserName();
        this.deviceId = cloudMessageBean.getDeviceId();
        this.imgUrl = cloudMessageBean.getImgUrl();
        this.alias = cloudMessageBean.getAlias();
        this.uuid = cloudMessageBean.getUuid();
        this.taskId = cloudMessageBean.getTaskId();
        this.verificationCode = cloudMessageBean.getVerificationCode();
        this.summaryDate = cloudMessageBean.getSummaryDate();
        this.date = cloudMessageBean.getDate();
        this.tssProvisionees = cloudMessageBean.getTssProvisionees();
        this.localTime = cloudMessageBean.getLocalTime();
        this.pushMsgMethod = this.pushMsgMethod;
    }

    public String getAlias() {
        return this.alias;
    }

    public String getContent() {
        return this.content;
    }

    public String getDate() {
        return this.date;
    }

    public int getDeviceCount() {
        return this.deviceCount;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getLocalTime() {
        return this.localTime;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getPushMsgMethod() {
        return this.pushMsgMethod;
    }

    public String getRepeatedEventTag() {
        return this.repeatedEventTag;
    }

    public String getSummaryDate() {
        return this.summaryDate;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTssProvisionees() {
        return this.tssProvisionees;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getVerificationCode() {
        return this.verificationCode;
    }

    public boolean isMuteMsg() {
        return "mute".equals(this.pushMsgMethod);
    }

    public boolean isRepeated() {
        return "1".equals(this.repeatedEventTag);
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDeviceCount(int i11) {
        this.deviceCount = i11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setLocalTime(String str) {
        this.localTime = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setPushMsgMethod(String str) {
        this.pushMsgMethod = str;
    }

    public void setRepeatedEventTag(String str) {
        this.repeatedEventTag = str;
    }

    public void setSummaryDate(String str) {
        this.summaryDate = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTssProvisionees(String str) {
        this.tssProvisionees = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setVerificationCode(String str) {
        this.verificationCode = str;
    }
}
