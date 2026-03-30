package com.tplink.libtapoiotnetwork.bean.colorbulb;

/* JADX INFO: loaded from: classes6.dex */
public class AutoLightBean {
    public static final String MODE_LIGHT_COMPENSATE = "light_compensate";
    public static final String MODE_LIGHT_TRACK = "light_track";
    private boolean enable;
    private String mode;

    public AutoLightBean() {
    }

    public String getMode() {
        return this.mode;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public AutoLightBean(boolean z11) {
        this.enable = z11;
    }

    public AutoLightBean(boolean z11, String str) {
        this.enable = z11;
        this.mode = str;
    }
}
