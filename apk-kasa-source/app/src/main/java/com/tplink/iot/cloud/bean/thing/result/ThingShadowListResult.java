package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingShadowListResult {
    private List<ThingFailResult> failThingList;
    private List<ThingShadowResult> shadows;

    public List<ThingFailResult> getFailThingList() {
        return this.failThingList;
    }

    public List<ThingShadowResult> getShadows() {
        return this.shadows;
    }

    public ThingFailResult getThingShadowFailResult(String str) {
        List<ThingFailResult> list = this.failThingList;
        if (list == null) {
            return null;
        }
        for (ThingFailResult thingFailResult : list) {
            if (str.equals(thingFailResult.getThingName())) {
                return thingFailResult;
            }
        }
        return null;
    }

    public ThingShadowResult getThingShadowResult(String str) {
        List<ThingShadowResult> list = this.shadows;
        if (list == null) {
            return null;
        }
        for (ThingShadowResult thingShadowResult : list) {
            if (str.equals(thingShadowResult.getThingName())) {
                return thingShadowResult;
            }
        }
        return null;
    }

    public void setFailThingList(List<ThingFailResult> list) {
        this.failThingList = list;
    }

    public void setShadows(List<ThingShadowResult> list) {
        this.shadows = list;
    }
}
