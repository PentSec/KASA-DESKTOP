package com.tplink.cloud.bean.push;

import com.google.gson.h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationMsgBean {
    private h attachments;
    private String content;
    private boolean impMsgReadFlag;
    private String msgCategory;
    private String msgId;
    private String msgType;
    private boolean readFlag;
    private long time;
    private String title;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MsgType {
        public static final String AUDIO = "Audio";
        public static final String CRYING = "BabyCry";
        public static final String MOTION = "Motion";
        public static final String NEW_FIRMWARE = "tapoNewFirmware";
        public static final String PERSON_DETECTED = "PersonDetected";
        public static final String PERSON_ENHANCED = "PersonEnhanced";
        public static final String SHARE_LAUNCH = "tapoShareLaunch";
    }

    public h getAttachments() {
        return this.attachments;
    }

    public String getContent() {
        return this.content;
    }

    public String getMsgCategory() {
        return this.msgCategory;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getMsgUniqueID() {
        return this.msgId + "_" + this.msgType;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isImpMsgReadFlag() {
        return this.impMsgReadFlag;
    }

    public boolean isReadFlag() {
        return this.readFlag;
    }

    public void setAttachments(h hVar) {
        this.attachments = hVar;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setImpMsgReadFlag(boolean z11) {
        this.impMsgReadFlag = z11;
    }

    public void setMsgCategory(String str) {
        this.msgCategory = str;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public void setReadFlag(boolean z11) {
        this.readFlag = z11;
    }

    public void setTime(long j11) {
        this.time = j11;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
