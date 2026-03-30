package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.devices.router.AbstractRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DeviceTime;", "", "timestamp", "", "timeDiff", "", AuthenticationConstants.FACET_REGION, "", "(JILjava/lang/String;)V", AbstractRouter.getRegion, "()Ljava/lang/String;", "setRegion", "(Ljava/lang/String;)V", "getTimeDiff", "()I", "setTimeDiff", "(I)V", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DeviceTime {
    private String region;

    @c("time_diff")
    private int timeDiff;
    private final long timestamp;

    public DeviceTime(long j11, int i11, String region) {
        j.h(region, "region");
        this.timestamp = j11;
        this.timeDiff = i11;
        this.region = region;
    }

    public static /* synthetic */ DeviceTime copy$default(DeviceTime deviceTime, long j11, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = deviceTime.timestamp;
        }
        if ((i12 & 2) != 0) {
            i11 = deviceTime.timeDiff;
        }
        if ((i12 & 4) != 0) {
            str = deviceTime.region;
        }
        return deviceTime.copy(j11, i11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTimeDiff() {
        return this.timeDiff;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public final DeviceTime copy(long timestamp, int timeDiff, String region) {
        j.h(region, "region");
        return new DeviceTime(timestamp, timeDiff, region);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceTime)) {
            return false;
        }
        DeviceTime deviceTime = (DeviceTime) other;
        return this.timestamp == deviceTime.timestamp && this.timeDiff == deviceTime.timeDiff && j.c(this.region, deviceTime.region);
    }

    public final String getRegion() {
        return this.region;
    }

    public final int getTimeDiff() {
        return this.timeDiff;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((Long.hashCode(this.timestamp) * 31) + Integer.hashCode(this.timeDiff)) * 31) + this.region.hashCode();
    }

    public final void setRegion(String str) {
        j.h(str, "<set-?>");
        this.region = str;
    }

    public final void setTimeDiff(int i11) {
        this.timeDiff = i11;
    }

    public String toString() {
        return "DeviceTime(timestamp=" + this.timestamp + ", timeDiff=" + this.timeDiff + ", region=" + this.region + ')';
    }
}
