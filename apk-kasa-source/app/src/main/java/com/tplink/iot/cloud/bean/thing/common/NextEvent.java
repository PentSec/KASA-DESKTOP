package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import java.util.Map;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class NextEvent {

    @Deprecated
    private int action;

    @b(MapJsonAdapter.class)
    @c("desired_states")
    private Map<String, Object> desiredStates;

    @c("e_time")
    private int endTime;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24858id;

    @c("s_time")
    private int startTime;
    private int type;

    public int getAction() {
        return this.action;
    }

    public Map<String, Object> getDesiredStates() {
        return this.desiredStates;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public String getId() {
        return this.f24858id;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public int getType() {
        return this.type;
    }

    public void setAction(int i11) {
        this.action = i11;
    }

    public void setDesiredStates(Map<String, Object> map) {
        this.desiredStates = map;
    }

    public void setEndTime(int i11) {
        this.endTime = i11;
    }

    public void setId(String str) {
        this.f24858id = str;
    }

    public void setStartTime(int i11) {
        this.startTime = i11;
    }

    public void setType(int i11) {
        this.type = i11;
    }
}
