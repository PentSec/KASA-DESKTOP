package com.tplink.libtpcommonstream.stream.control.response;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoPlayResponse extends Response {

    @c("end_time")
    private String endTime;

    @c("scale")
    private String scale;

    @c("start_time")
    private String startTime;

    public String getEndTime() {
        return this.endTime;
    }

    public String getScale() {
        return this.scale;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setScale(String scale) {
        this.scale = scale;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
}
