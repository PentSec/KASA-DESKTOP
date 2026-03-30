package com.tplink.iot.cloud.bean.thing.params;

import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;

/* JADX INFO: loaded from: classes4.dex */
public class ThingShadowUpdateParams extends ThingShadow {
    private String edgeThingName;

    public ThingShadowUpdateParams() {
    }

    public String getEdgeThingName() {
        return this.edgeThingName;
    }

    public void setEdgeThingName(String str) {
        this.edgeThingName = str;
    }

    public ThingShadowUpdateParams(long j11, ThingShadowState thingShadowState) {
        super(j11, thingShadowState);
    }

    public ThingShadowUpdateParams(long j11, ThingShadowState thingShadowState, String str) {
        super(j11, thingShadowState);
        this.edgeThingName = str;
    }
}
