package com.tplink.iot.cloud.bean.thing.common;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingFirmware {

    @c("file_size")
    private int fileSize;
    private transient String fwUrl;

    @c("fw_ver")
    private String fwVer;

    @c("hw_id")
    private String hwId;

    @c("need_to_upgrade")
    private boolean needToUpgrade;

    @c("oem_id")
    private String oemId;

    @c("release_date")
    private String releaseDate;

    @c("release_note")
    private String releaseNote;
    private int type;

    public int getFileSize() {
        return this.fileSize;
    }

    public String getFwUrl() {
        return this.fwUrl;
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getOemId() {
        return this.oemId;
    }

    public String getReleaseDate() {
        return this.releaseDate;
    }

    public String getReleaseNote() {
        return this.releaseNote;
    }

    public int getType() {
        return this.type;
    }

    public boolean isNeedToUpgrade() {
        return this.needToUpgrade;
    }

    public void setFileSize(int i11) {
        this.fileSize = i11;
    }

    public void setFwUrl(String str) {
        this.fwUrl = str;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setNeedToUpgrade(boolean z11) {
        this.needToUpgrade = z11;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public void setReleaseNote(String str) {
        this.releaseNote = str;
    }

    public void setType(int i11) {
        this.type = i11;
    }
}
