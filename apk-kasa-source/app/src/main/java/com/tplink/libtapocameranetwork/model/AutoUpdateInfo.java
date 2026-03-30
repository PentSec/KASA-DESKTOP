package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.router.AbstractRouter;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AutoUpdateInfo;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "time", "randomRange", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", "getRandomRange", "()Ljava/lang/Integer;", "setRandomRange", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", AbstractSmartDevice.getTime, AbstractRouter.setTime, "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/AutoUpdateInfo;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AutoUpdateInfo {
    private String enabled;

    @z3.c("random_range")
    private Integer randomRange;
    private String time;

    public AutoUpdateInfo(String enabled, String str, Integer num) {
        j.h(enabled, "enabled");
        this.enabled = enabled;
        this.time = str;
        this.randomRange = num;
    }

    public static /* synthetic */ AutoUpdateInfo copy$default(AutoUpdateInfo autoUpdateInfo, String str, String str2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = autoUpdateInfo.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = autoUpdateInfo.time;
        }
        if ((i11 & 4) != 0) {
            num = autoUpdateInfo.randomRange;
        }
        return autoUpdateInfo.copy(str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRandomRange() {
        return this.randomRange;
    }

    public final AutoUpdateInfo copy(String enabled, String time, Integer randomRange) {
        j.h(enabled, "enabled");
        return new AutoUpdateInfo(enabled, time, randomRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoUpdateInfo)) {
            return false;
        }
        AutoUpdateInfo autoUpdateInfo = (AutoUpdateInfo) other;
        return j.c(this.enabled, autoUpdateInfo.enabled) && j.c(this.time, autoUpdateInfo.time) && j.c(this.randomRange, autoUpdateInfo.randomRange);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final Integer getRandomRange() {
        return this.randomRange;
    }

    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        int iHashCode = this.enabled.hashCode() * 31;
        String str = this.time;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.randomRange;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final void setEnabled(String str) {
        j.h(str, "<set-?>");
        this.enabled = str;
    }

    public final void setRandomRange(Integer num) {
        this.randomRange = num;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "AutoUpdateInfo(enabled=" + this.enabled + ", time=" + this.time + ", randomRange=" + this.randomRange + ')';
    }
}
