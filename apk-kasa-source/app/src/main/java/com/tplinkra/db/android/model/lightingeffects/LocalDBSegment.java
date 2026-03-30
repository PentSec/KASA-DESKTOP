package com.tplinkra.db.android.model.lightingeffects;

/* JADX INFO: loaded from: classes7.dex */
public class LocalDBSegment {
    private Integer end;
    private LocalDBLightingEffectSettings initialState;
    private Integer start;

    public Integer getEnd() {
        return this.end;
    }

    public LocalDBLightingEffectSettings getInitialState() {
        return this.initialState;
    }

    public Integer getStart() {
        return this.start;
    }

    public void setEnd(Integer num) {
        this.end = num;
    }

    public void setInitialState(LocalDBLightingEffectSettings localDBLightingEffectSettings) {
        this.initialState = localDBLightingEffectSettings;
    }

    public void setStart(Integer num) {
        this.start = num;
    }
}
