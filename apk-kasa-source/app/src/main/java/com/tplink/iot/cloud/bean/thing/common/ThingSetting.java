package com.tplink.iot.cloud.bean.thing.common;

import com.google.gson.h;
import com.tplink.iot.cloud.bean.common.Base64TypeAdapter;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class ThingSetting {
    private String avatarUrl;
    private Boolean commonDevice;
    private h defaultStates;
    private String lang;
    private Integer latitude;
    private Integer longitude;

    @b(Base64TypeAdapter.class)
    private String nickname;
    private String region;
    private String specs;
    private Integer timeDiff;

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public Boolean getCommonDevice() {
        return this.commonDevice;
    }

    public h getDefaultStates() {
        return this.defaultStates;
    }

    public String getLang() {
        return this.lang;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getRegion() {
        return this.region;
    }

    public String getSpecs() {
        return this.specs;
    }

    public Integer getTimeDiff() {
        return this.timeDiff;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCommonDevice(Boolean bool) {
        this.commonDevice = bool;
    }

    public void setDefaultStates(h hVar) {
        this.defaultStates = hVar;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setSpecs(String str) {
        this.specs = str;
    }

    public void setTimeDiff(Integer num) {
        this.timeDiff = num;
    }
}
