package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.Map;
import xc0.b;

/* JADX INFO: loaded from: classes6.dex */
public class CountdownRuleBean extends ThingRuleTimer {
    private transient DesiredStatesBean formatDesiredStates;

    public CountdownRuleBean() {
    }

    public DesiredStatesBean getFormatDesiredStates() {
        return this.formatDesiredStates;
    }

    public void setFormatDesiredStates(DesiredStatesBean desiredStatesBean) {
        this.formatDesiredStates = desiredStatesBean;
        if (desiredStatesBean != null) {
            setDesiredStates(desiredStatesBean.toMap());
        }
    }

    public CountdownRuleBean(ThingRuleTimer thingRuleTimer) {
        if (thingRuleTimer == null) {
            return;
        }
        setId(thingRuleTimer.getId());
        setEnable(thingRuleTimer.isEnable());
        setDelay(thingRuleTimer.getDelay());
        setRemain(thingRuleTimer.getRemain());
        setDesiredStates(thingRuleTimer.getDesiredStates());
        setAction(thingRuleTimer.getAction());
        Map<String, Object> desiredStates = getDesiredStates();
        if (desiredStates != null) {
            this.formatDesiredStates = (DesiredStatesBean) b.a(b.j(desiredStates), DesiredStatesBean.class);
        }
    }
}
