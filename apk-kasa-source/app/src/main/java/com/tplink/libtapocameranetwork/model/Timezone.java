package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B+\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Timezone;", "", "zone", "", AuthenticationConstants.FACET_REGION, "(Ljava/lang/String;Ljava/lang/String;)V", Location.TIMEZONE, RtspHeaders.Values.MODE, "zoneId", "offset", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", AbstractSmartPlug.getMode, "()Ljava/lang/String;", "getOffset", "getTimezone", "setTimezone", "(Ljava/lang/String;)V", "getZoneId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Timezone {

    @z3.c("timing_mode")
    private final String mode;
    private final String offset;
    private String timezone;

    @z3.c("zone_id")
    private final String zoneId;

    public Timezone(String timezone, String str, String str2, String str3) {
        j.h(timezone, "timezone");
        this.timezone = timezone;
        this.mode = str;
        this.zoneId = str2;
        this.offset = str3;
    }

    public static /* synthetic */ Timezone copy$default(Timezone timezone, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = timezone.timezone;
        }
        if ((i11 & 2) != 0) {
            str2 = timezone.mode;
        }
        if ((i11 & 4) != 0) {
            str3 = timezone.zoneId;
        }
        if ((i11 & 8) != 0) {
            str4 = timezone.offset;
        }
        return timezone.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimezone() {
        return this.timezone;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getZoneId() {
        return this.zoneId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOffset() {
        return this.offset;
    }

    public final Timezone copy(String timezone, String mode, String zoneId, String offset) {
        j.h(timezone, "timezone");
        return new Timezone(timezone, mode, zoneId, offset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timezone)) {
            return false;
        }
        Timezone timezone = (Timezone) other;
        return j.c(this.timezone, timezone.timezone) && j.c(this.mode, timezone.mode) && j.c(this.zoneId, timezone.zoneId) && j.c(this.offset, timezone.offset);
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getOffset() {
        return this.offset;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final String getZoneId() {
        return this.zoneId;
    }

    public int hashCode() {
        int iHashCode = this.timezone.hashCode() * 31;
        String str = this.mode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zoneId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offset;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setTimezone(String str) {
        j.h(str, "<set-?>");
        this.timezone = str;
    }

    public String toString() {
        return "Timezone(timezone=" + this.timezone + ", mode=" + this.mode + ", zoneId=" + this.zoneId + ", offset=" + this.offset + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Timezone(String zone, String region) {
        this(zone, "ntp", region, null);
        j.h(zone, "zone");
        j.h(region, "region");
    }
}
