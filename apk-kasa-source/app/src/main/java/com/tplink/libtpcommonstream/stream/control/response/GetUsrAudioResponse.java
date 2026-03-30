package com.tplink.libtpcommonstream.stream.control.response;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetUsrAudioResponse extends Response {

    @c("audio_file_id")
    private String audioFileId;

    @c("audio_file_index")
    private String audioFileIndex;

    @c("processed_len")
    private Integer processedLen;

    @c("session_id")
    private String sessionId;

    public String getAudioFileId() {
        return this.audioFileId;
    }

    public String getAudioFileIndex() {
        return this.audioFileIndex;
    }

    public Integer getProcessedLen() {
        return this.processedLen;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setAudioFileId(String audioFileId) {
        this.audioFileId = audioFileId;
    }

    public void setAudioFileIndex(String audioFileIndex) {
        this.audioFileIndex = audioFileIndex;
    }

    public void setProcessedLen(Integer processedLen) {
        this.processedLen = processedLen;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
