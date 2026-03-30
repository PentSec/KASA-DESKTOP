package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;

/* JADX INFO: loaded from: classes6.dex */
public class CountdownRuleResult extends ThingRuleListResult<ThingRuleTimer> {
    public CountdownRuleResult() {
    }

    public CountdownRuleResult(ThingRuleListResult<ThingRuleTimer> thingRuleListResult) {
        setMaxCount(thingRuleListResult.getMaxCount());
        setRuleList(thingRuleListResult.getRuleList());
        setEnable(!thingRuleListResult.getRuleList().isEmpty());
    }
}
