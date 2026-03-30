package com.tplinkra.iot.devices.common;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class QuickResponseFile implements Serializable {
    private String fileContent;
    private Integer fileId;
    private Integer fileTime;

    public String getFileContent() {
        return this.fileContent;
    }

    public Integer getFileId() {
        return this.fileId;
    }

    public Integer getFileTime() {
        return this.fileTime;
    }

    public void setFileContent(String str) {
        this.fileContent = str;
    }

    public void setFileId(Integer num) {
        this.fileId = num;
    }

    public void setFileTime(Integer num) {
        this.fileTime = num;
    }
}
