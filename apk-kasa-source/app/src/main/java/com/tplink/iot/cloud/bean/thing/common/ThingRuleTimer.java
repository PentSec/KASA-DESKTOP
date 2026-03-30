package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import java.util.Map;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleTimer {

    @Deprecated
    private String action;
    private int delay;

    @b(MapJsonAdapter.class)
    @c("desired_states")
    private Map<String, Object> desiredStates;
    private boolean enable;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24868id;
    private int remain;

    public ThingRuleTimer() {
    }

    public String getAction() {
        return this.action;
    }

    public int getDelay() {
        return this.delay;
    }

    public Map<String, Object> getDesiredStates() {
        return this.desiredStates;
    }

    public String getId() {
        return this.f24868id;
    }

    public int getRemain() {
        return this.remain;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setDelay(int i11) {
        this.delay = i11;
    }

    public void setDesiredStates(Map<String, Object> map) {
        this.desiredStates = map;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }

    public void setId(String str) {
        this.f24868id = str;
    }

    public void setRemain(int i11) {
        this.remain = i11;
    }

    public ThingRuleTimer(boolean z11, int i11, Map<String, Object> map) {
        this.enable = z11;
        this.delay = i11;
        this.desiredStates = map;
    }

    public ThingRuleTimer(boolean z11, int i11, int i12, Map<String, Object> map) {
        this.enable = z11;
        this.delay = i11;
        this.remain = i12;
        this.desiredStates = map;
    }

    public ThingRuleTimer(boolean z11, int i11, int i12, String str) {
        this.enable = z11;
        this.delay = i11;
        this.remain = i12;
        this.action = str;
    }
}
