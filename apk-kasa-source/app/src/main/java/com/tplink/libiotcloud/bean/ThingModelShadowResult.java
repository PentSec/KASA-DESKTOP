package com.tplink.libiotcloud.bean;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;

/* JADX INFO: loaded from: classes6.dex */
public class ThingModelShadowResult {
    private ThingShadowResult shadowResult;
    private ThingModel thingModel;

    public ThingModelShadowResult() {
    }

    public ThingShadowResult getShadowResult() {
        return this.shadowResult;
    }

    public ThingModel getThingModel() {
        return this.thingModel;
    }

    public void setShadowResult(ThingShadowResult thingShadowResult) {
        this.shadowResult = thingShadowResult;
    }

    public void setThingModel(ThingModel thingModel) {
        this.thingModel = thingModel;
    }

    public ThingModelShadowResult(ThingModel thingModel, ThingShadowResult thingShadowResult) {
        this.thingModel = thingModel;
        this.shadowResult = thingShadowResult;
    }
}
