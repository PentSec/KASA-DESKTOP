package com.tplink.libtpnetwork.IoTNetwork.bean.trv.result;

import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.Map;
import kotlin.Metadata;
import xc0.b;

/* JADX INFO: compiled from: TRVNextEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003B\u0005¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/TRVNextEvent;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "nextEvent", "(Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;)V", "()V", "desiredStatesBean", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;", "getDesiredStatesBean", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;", "setDesiredStatesBean", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TRVNextEvent extends NextEvent {
    private transient DesiredStatesBean desiredStatesBean;

    public TRVNextEvent() {
    }

    public final DesiredStatesBean getDesiredStatesBean() {
        return this.desiredStatesBean;
    }

    public final void setDesiredStatesBean(DesiredStatesBean desiredStatesBean) {
        this.desiredStatesBean = desiredStatesBean;
    }

    public TRVNextEvent(NextEvent nextEvent) {
        Map<String, Object> desiredStates;
        this();
        if (nextEvent != null) {
            setId(nextEvent.getId());
            setType(nextEvent.getType());
            setStartTime(nextEvent.getStartTime());
            setEndTime(nextEvent.getEndTime());
            setDesiredStates(nextEvent.getDesiredStates());
        }
        if (nextEvent == null || (desiredStates = nextEvent.getDesiredStates()) == null) {
            return;
        }
        this.desiredStatesBean = (DesiredStatesBean) b.a(b.j(desiredStates), DesiredStatesBean.class);
    }
}
