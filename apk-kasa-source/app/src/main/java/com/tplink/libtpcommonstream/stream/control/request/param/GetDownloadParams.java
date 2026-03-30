package com.tplink.libtpcommonstream.stream.control.request.param;

import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetDownloadParams {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("client_id")
    private int clientId;

    @c("end_time")
    private String endTime;

    @c("event_type")
    private int[] eventType;

    @c(FontsContractCompat.Columns.FILE_ID)
    private String fileId;

    @c("media_type")
    private Integer mediaType;

    @c("range")
    private String range;

    @c("start_time")
    private String startTime;

    public List<Integer> getChannels() {
        return this.channels;
    }

    public int getClientId() {
        return this.clientId;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public int[] getEventType() {
        return this.eventType;
    }

    public String getFileId() {
        return this.fileId;
    }

    public Integer getMediaType() {
        return this.mediaType;
    }

    public String getRange() {
        return this.range;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setEventType(int[] eventType) {
        this.eventType = eventType;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public void setMediaType(Integer mediaType) {
        this.mediaType = mediaType;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
}
