package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

/* JADX INFO: loaded from: classes6.dex */
public class AutoUpdateBean {
    private boolean enable;
    private int random_range;
    private int time;

    public AutoUpdateBean(boolean z11, int i11, int i12) {
        this.enable = z11;
        this.time = i11;
        this.random_range = i12;
    }

    public int getRandom_range() {
        return this.random_range;
    }

    public int getTime() {
        return this.time;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }

    public void setRandom_range(int i11) {
        this.random_range = i11;
    }

    public void setTime(int i11) {
        this.time = i11;
    }
}
