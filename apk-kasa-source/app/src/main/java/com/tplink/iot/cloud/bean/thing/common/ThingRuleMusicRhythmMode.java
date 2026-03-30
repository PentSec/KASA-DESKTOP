package com.tplink.iot.cloud.bean.thing.common;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleMusicRhythmMode {
    private h config;
    private String mode;

    public ThingRuleMusicRhythmMode() {
    }

    public h getConfig() {
        return this.config;
    }

    public String getMode() {
        return this.mode;
    }

    public void setConfig(h hVar) {
        this.config = hVar;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public ThingRuleMusicRhythmMode(String str, h hVar) {
        this.mode = str;
        this.config = hVar;
    }
}
