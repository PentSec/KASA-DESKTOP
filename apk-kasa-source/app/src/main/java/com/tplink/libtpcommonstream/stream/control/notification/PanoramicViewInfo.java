package com.tplink.libtpcommonstream.stream.control.notification;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class PanoramicViewInfo {

    @c("channel")
    private Integer channel;

    @c(FirebaseAnalytics.Param.INDEX)
    private Integer index;

    @c("position")
    private Float position;

    @c("pts")
    private Long pts;

    public Integer getChannel() {
        return this.channel;
    }

    public int getChannelValue() {
        Integer num = this.channel;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public Integer getIndex() {
        return this.index;
    }

    public int getIndexValue() {
        Integer num = this.index;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public Float getPosition() {
        return this.position;
    }

    public float getPositionValue() {
        Float f11 = this.position;
        if (f11 != null) {
            return f11.floatValue();
        }
        return 0.0f;
    }

    public Long getPts() {
        return this.pts;
    }

    public long getPtsValue() {
        Long l11 = this.pts;
        if (l11 != null) {
            return l11.longValue();
        }
        return -1L;
    }

    public void setChannel(Integer channel) {
        this.channel = channel;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public void setPosition(Float position) {
        this.position = position;
    }

    public void setPts(Long pts) {
        this.pts = pts;
    }
}
