package com.tplink.iot.cloud.bean.thing.common;

import com.google.gson.h;
import com.tplink.iot.cloud.bean.common.Base64TypeAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleLightEffect {

    @c("change_mode")
    private String changeMode;

    @c("change_time")
    private long changeTime;

    @c("color_status_list")
    private h colorStatusList;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24866id;

    @b(Base64TypeAdapter.class)
    @c("scene_name")
    private String sceneName;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChangeMode {
        public static final String MODE_BLN = "bln";
        public static final String MODE_DIRECT = "direct";
    }

    public String getChangeMode() {
        return this.changeMode;
    }

    public long getChangeTime() {
        return this.changeTime;
    }

    public h getColorStatusList() {
        return this.colorStatusList;
    }

    public String getId() {
        return this.f24866id;
    }

    public String getSceneName() {
        return this.sceneName;
    }

    public void setChangeMode(String str) {
        this.changeMode = str;
    }

    public void setChangeTime(long j11) {
        this.changeTime = j11;
    }

    public void setColorStatusList(h hVar) {
        this.colorStatusList = hVar;
    }

    public void setId(String str) {
        this.f24866id = str;
    }

    public void setSceneName(String str) {
        this.sceneName = str;
    }
}
