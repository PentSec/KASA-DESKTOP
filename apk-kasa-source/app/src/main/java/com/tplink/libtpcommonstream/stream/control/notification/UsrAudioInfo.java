package com.tplink.libtpcommonstream.stream.control.notification;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class UsrAudioInfo {

    @c("audio_file_id")
    private String audioFileId;

    @c("processed_len")
    private Integer processedLen;

    public String getAudioFileId() {
        return this.audioFileId;
    }

    public Integer getProcessedLen() {
        return this.processedLen;
    }

    public void setAudioFileId(String audioFileId) {
        this.audioFileId = audioFileId;
    }

    public void setProcessedLen(Integer processedLen) {
        this.processedLen = processedLen;
    }
}
