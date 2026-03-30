package com.tplink.iot.cloud.bean.thing.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class ThingShadow {
    private ThingShadowState state;
    private long version;

    public ThingShadow() {
    }

    public Object getDesiredValue(@NonNull ThingProperty thingProperty) {
        ThingShadowState thingShadowState = this.state;
        if (thingShadowState != null) {
            return thingShadowState.getDesiredValue(thingProperty);
        }
        return null;
    }

    public Object getReportedValue(@NonNull ThingProperty thingProperty) {
        ThingShadowState thingShadowState = this.state;
        if (thingShadowState != null) {
            return thingShadowState.getReportedValue(thingProperty);
        }
        return null;
    }

    public ThingShadowState getState() {
        return this.state;
    }

    public long getVersion() {
        return this.version;
    }

    public void setState(ThingShadowState thingShadowState) {
        this.state = thingShadowState;
    }

    public void setVersion(long j11) {
        this.version = j11;
    }

    public ThingShadow(long j11, ThingShadowState thingShadowState) {
        this.version = j11;
        this.state = thingShadowState;
    }
}
