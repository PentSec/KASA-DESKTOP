package com.tplink.iot.cloud.bean.thing.common;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingUsageDetail {

    @c("past30")
    private int past30;

    @c("past7")
    private int past7;

    @c("today")
    private int today;

    public int getPast30() {
        return this.past30;
    }

    public int getPast7() {
        return this.past7;
    }

    public int getToday() {
        return this.today;
    }

    public void setPast30(int i11) {
        this.past30 = i11;
    }

    public void setPast7(int i11) {
        this.past7 = i11;
    }

    public void setToday(int i11) {
        this.today = i11;
    }
}
