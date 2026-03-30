package com.tplink.libtpnetwork.robotnetwork.thingcloud.bean;

import com.google.gson.h;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ThingMapData {
    public static final int MAP_DATA_TYPE_FULL_MAP = 0;
    public static final int MAP_DATA_TYPE_FULL_PATH = 2;
    public static final int MAP_DATA_TYPE_UPDATE_MAP = 1;
    public static final int MAP_DATA_TYPE_UPDATE_PATH = 3;
    private String clientToken;

    @c("cTime")
    private long createTime;
    private h data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f71094id;

    @c("mTime")
    private long modifyTime;
    private String source;
    private int type;
    private String version;

    public String getClientToken() {
        return this.clientToken;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public h getData() {
        return this.data;
    }

    public int getId() {
        return this.f71094id;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public String getSource() {
        return this.source;
    }

    public int getType() {
        return this.type;
    }

    public String getVersion() {
        return this.version;
    }

    public void setClientToken(String str) {
        this.clientToken = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setData(h hVar) {
        this.data = hVar;
    }

    public void setId(int i11) {
        this.f71094id = i11;
    }

    public void setModifyTime(long j11) {
        this.modifyTime = j11;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
