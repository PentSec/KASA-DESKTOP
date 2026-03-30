package com.tplink.iot.cloud.bean.thing.result;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleUpdateResult {

    @c("conflict_id")
    private String conflictId;

    @c("end_min")
    private int endMin;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24872id;

    @c(alternate = {"s_min"}, value = "start_min")
    private int startMin;

    public String getConflictId() {
        return this.conflictId;
    }

    public int getEndMin() {
        return this.endMin;
    }

    public String getId() {
        return this.f24872id;
    }

    public int getStartMin() {
        return this.startMin;
    }

    public void setConflictId(String str) {
        this.conflictId = str;
    }

    public void setEndMin(int i11) {
        this.endMin = i11;
    }

    public void setId(String str) {
        this.f24872id = str;
    }

    public void setStartMin(int i11) {
        this.startMin = i11;
    }
}
