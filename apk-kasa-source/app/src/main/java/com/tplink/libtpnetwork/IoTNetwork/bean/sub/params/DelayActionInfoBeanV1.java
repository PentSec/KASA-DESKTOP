package com.tplink.libtpnetwork.IoTNetwork.bean.sub.params;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.router.AbstractRouter;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DelayActionInfoBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBeanV1;", "", DefaultStatesBean.KEY_STATE, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "time", "", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;ZI)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getState", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;", "setState", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionStateBean;)V", AbstractSmartDevice.getTime, "()I", AbstractRouter.setTime, "(I)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DelayActionInfoBeanV1 {
    private boolean enabled;
    private DelayActionStateBean state;
    private int time;

    public DelayActionInfoBeanV1(DelayActionStateBean delayActionStateBean, boolean z11, int i11) {
        this.state = delayActionStateBean;
        this.enabled = z11;
        this.time = i11;
    }

    public static /* synthetic */ DelayActionInfoBeanV1 copy$default(DelayActionInfoBeanV1 delayActionInfoBeanV1, DelayActionStateBean delayActionStateBean, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            delayActionStateBean = delayActionInfoBeanV1.state;
        }
        if ((i12 & 2) != 0) {
            z11 = delayActionInfoBeanV1.enabled;
        }
        if ((i12 & 4) != 0) {
            i11 = delayActionInfoBeanV1.time;
        }
        return delayActionInfoBeanV1.copy(delayActionStateBean, z11, i11);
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

    public final DelayActionInfoBeanV1 copy(DelayActionStateBean state, boolean enabled, int time) {
        return new DelayActionInfoBeanV1(state, enabled, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DelayActionInfoBeanV1)) {
            return false;
        }
        DelayActionInfoBeanV1 delayActionInfoBeanV1 = (DelayActionInfoBeanV1) other;
        return j.c(this.state, delayActionInfoBeanV1.state) && this.enabled == delayActionInfoBeanV1.enabled && this.time == delayActionInfoBeanV1.time;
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
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        DelayActionStateBean delayActionStateBean = this.state;
        int iHashCode = (delayActionStateBean == null ? 0 : delayActionStateBean.hashCode()) * 31;
        boolean z11 = this.enabled;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((iHashCode + r12) * 31) + Integer.hashCode(this.time);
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
        return "DelayActionInfoBeanV1(state=" + this.state + ", enabled=" + this.enabled + ", time=" + this.time + ')';
    }
}
