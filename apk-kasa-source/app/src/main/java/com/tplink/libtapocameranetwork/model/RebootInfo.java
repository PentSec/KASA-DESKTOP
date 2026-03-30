package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.router.AbstractRouter;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JH\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006$"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "", "now", "", "day", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "time", "random_range", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getDay", "()Ljava/lang/String;", "setDay", "(Ljava/lang/String;)V", "getEnabled", "setEnabled", "getNow", "getRandom_range", "()Ljava/lang/Integer;", "setRandom_range", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", AbstractSmartDevice.getTime, AbstractRouter.setTime, "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RebootInfo {
    private String day;
    private String enabled;
    private final String now;
    private Integer random_range;
    private String time;

    public RebootInfo(String str, String str2, String enabled, String str3, Integer num) {
        j.h(enabled, "enabled");
        this.now = str;
        this.day = str2;
        this.enabled = enabled;
        this.time = str3;
        this.random_range = num;
    }

    public static /* synthetic */ RebootInfo copy$default(RebootInfo rebootInfo, String str, String str2, String str3, String str4, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = rebootInfo.now;
        }
        if ((i11 & 2) != 0) {
            str2 = rebootInfo.day;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = rebootInfo.enabled;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            str4 = rebootInfo.time;
        }
        String str7 = str4;
        if ((i11 & 16) != 0) {
            num = rebootInfo.random_range;
        }
        return rebootInfo.copy(str, str5, str6, str7, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNow() {
        return this.now;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getRandom_range() {
        return this.random_range;
    }

    public final RebootInfo copy(String now, String day, String enabled, String time, Integer random_range) {
        j.h(enabled, "enabled");
        return new RebootInfo(now, day, enabled, time, random_range);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RebootInfo)) {
            return false;
        }
        RebootInfo rebootInfo = (RebootInfo) other;
        return j.c(this.now, rebootInfo.now) && j.c(this.day, rebootInfo.day) && j.c(this.enabled, rebootInfo.enabled) && j.c(this.time, rebootInfo.time) && j.c(this.random_range, rebootInfo.random_range);
    }

    public final String getDay() {
        return this.day;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getNow() {
        return this.now;
    }

    public final Integer getRandom_range() {
        return this.random_range;
    }

    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        String str = this.now;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.day;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.enabled.hashCode()) * 31;
        String str3 = this.time;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.random_range;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setDay(String str) {
        this.day = str;
    }

    public final void setEnabled(String str) {
        j.h(str, "<set-?>");
        this.enabled = str;
    }

    public final void setRandom_range(Integer num) {
        this.random_range = num;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "RebootInfo(now=" + this.now + ", day=" + this.day + ", enabled=" + this.enabled + ", time=" + this.time + ", random_range=" + this.random_range + ')';
    }
}
