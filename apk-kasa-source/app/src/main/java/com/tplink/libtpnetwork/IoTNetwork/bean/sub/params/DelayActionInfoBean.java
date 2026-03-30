package com.tplink.libtpnetwork.IoTNetwork.bean.sub.params;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.router.AbstractRouter;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DelayActionInfoBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020\tHÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006$"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "", DefaultStatesBean.KEY_STATE, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "time", "", "delayTrigger", "", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;ZILjava/lang/String;)V", "getDelayTrigger", "()Ljava/lang/String;", "setDelayTrigger", "(Ljava/lang/String;)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getState", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;", "setState", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;)V", AbstractSmartDevice.getTime, "()I", AbstractRouter.setTime, "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DelayActionInfoBean {

    @c("delay_trigger")
    private String delayTrigger;
    private boolean enabled;
    private DelayActionStateBean state;
    private int time;

    public DelayActionInfoBean(DelayActionStateBean delayActionStateBean, boolean z11, int i11, String str) {
        this.state = delayActionStateBean;
        this.enabled = z11;
        this.time = i11;
        this.delayTrigger = str;
    }

    public static /* synthetic */ DelayActionInfoBean copy$default(DelayActionInfoBean delayActionInfoBean, DelayActionStateBean delayActionStateBean, boolean z11, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            delayActionStateBean = delayActionInfoBean.state;
        }
        if ((i12 & 2) != 0) {
            z11 = delayActionInfoBean.enabled;
        }
        if ((i12 & 4) != 0) {
            i11 = delayActionInfoBean.time;
        }
        if ((i12 & 8) != 0) {
            str = delayActionInfoBean.delayTrigger;
        }
        return delayActionInfoBean.copy(delayActionStateBean, z11, i11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DelayActionStateBean getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDelayTrigger() {
        return this.delayTrigger;
    }

    public final DelayActionInfoBean copy(DelayActionStateBean state, boolean enabled, int time, String delayTrigger) {
        return new DelayActionInfoBean(state, enabled, time, delayTrigger);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DelayActionInfoBean)) {
            return false;
        }
        DelayActionInfoBean delayActionInfoBean = (DelayActionInfoBean) other;
        return j.c(this.state, delayActionInfoBean.state) && this.enabled == delayActionInfoBean.enabled && this.time == delayActionInfoBean.time && j.c(this.delayTrigger, delayActionInfoBean.delayTrigger);
    }

    public final String getDelayTrigger() {
        return this.delayTrigger;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final DelayActionStateBean getState() {
        return this.state;
    }

    public final int getTime() {
        return this.time;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public int hashCode() {
        DelayActionStateBean delayActionStateBean = this.state;
        int iHashCode = (delayActionStateBean == null ? 0 : delayActionStateBean.hashCode()) * 31;
        boolean z11 = this.enabled;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int iHashCode2 = (((iHashCode + r22) * 31) + Integer.hashCode(this.time)) * 31;
        String str = this.delayTrigger;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setDelayTrigger(String str) {
        this.delayTrigger = str;
    }

    public final void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    public final void setState(DelayActionStateBean delayActionStateBean) {
        this.state = delayActionStateBean;
    }

    public final void setTime(int i11) {
        this.time = i11;
    }

    public String toString() {
        return "DelayActionInfoBean(state=" + this.state + ", enabled=" + this.enabled + ", time=" + this.time + ", delayTrigger=" + this.delayTrigger + ')';
    }

    public /* synthetic */ DelayActionInfoBean(DelayActionStateBean delayActionStateBean, boolean z11, int i11, String str, int i12, f fVar) {
        this(delayActionStateBean, z11, i11, (i12 & 8) != 0 ? null : str);
    }
}
