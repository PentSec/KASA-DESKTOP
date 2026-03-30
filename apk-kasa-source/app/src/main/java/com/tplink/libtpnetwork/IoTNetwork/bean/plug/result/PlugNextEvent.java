package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.Map;
import xc0.b;

/* JADX INFO: loaded from: classes6.dex */
public class PlugNextEvent extends NextEvent {
    private transient DesiredStatesBean formatDesiredStates;

    public PlugNextEvent() {
    }

    public DesiredStatesBean getFormatDesiredStates() {
        return this.formatDesiredStates;
    }

    public void setFormatDesiredStates(DesiredStatesBean desiredStatesBean) {
        this.formatDesiredStates = desiredStatesBean;
    }

    public PlugNextEvent(NextEvent nextEvent) {
        if (nextEvent == null) {
            return;
        }
        setId(nextEvent.getId());
        setType(nextEvent.getType());
        setStartTime(nextEvent.getStartTime());
        setEndTime(nextEvent.getEndTime());
        setAction(nextEvent.getAction());
        Map<String, Object> desiredStates = nextEvent.getDesiredStates();
        if (desiredStates != null) {
            this.formatDesiredStates = (DesiredStatesBean) b.a(b.j(desiredStates), DesiredStatesBean.class);
        }
    }
}
