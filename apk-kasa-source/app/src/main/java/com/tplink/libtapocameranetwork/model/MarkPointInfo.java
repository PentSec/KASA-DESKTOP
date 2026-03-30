package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0002\u0010\u0004B7\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR \u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f¨\u0006$"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MarkPointInfo;", "", "()V", "info", "(Lcom/tplink/libtapocameranetwork/model/MarkPointInfo;)V", FirebaseAnalytics.Param.INDEX, "", "id", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, AppMeasurementSdk.ConditionalUserProperty.NAME, "waitTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", "getId", "setId", "getIndex", "setIndex", "getName", "setName", "getWaitTime", "setWaitTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MarkPointInfo {

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private String enabled;

    @z3.c("id")
    private String id;

    @z3.c(FirebaseAnalytics.Param.INDEX)
    private String index;

    @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String name;

    @z3.c("wait_time")
    private String waitTime;

    public MarkPointInfo(String str, String str2, String str3, String str4, String str5) {
        this.index = str;
        this.id = str2;
        this.enabled = str3;
        this.name = str4;
        this.waitTime = str5;
    }

    public static /* synthetic */ MarkPointInfo copy$default(MarkPointInfo markPointInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = markPointInfo.index;
        }
        if ((i11 & 2) != 0) {
            str2 = markPointInfo.id;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = markPointInfo.enabled;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = markPointInfo.name;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = markPointInfo.waitTime;
        }
        return markPointInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    public final MarkPointInfo copy(String index, String id2, String enabled, String name, String waitTime) {
        return new MarkPointInfo(index, id2, enabled, name, waitTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkPointInfo)) {
            return false;
        }
        MarkPointInfo markPointInfo = (MarkPointInfo) other;
        return j.c(this.index, markPointInfo.index) && j.c(this.id, markPointInfo.id) && j.c(this.enabled, markPointInfo.enabled) && j.c(this.name, markPointInfo.name) && j.c(this.waitTime, markPointInfo.waitTime);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        String str = this.index;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enabled;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.waitTime;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setEnabled(String str) {
        this.enabled = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setIndex(String str) {
        this.index = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setWaitTime(String str) {
        this.waitTime = str;
    }

    public String toString() {
        return "MarkPointInfo(index=" + this.index + ", id=" + this.id + ", enabled=" + this.enabled + ", name=" + this.name + ", waitTime=" + this.waitTime + ')';
    }

    public MarkPointInfo() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarkPointInfo(MarkPointInfo info) {
        this(info.index, info.id, info.enabled, info.name, info.waitTime);
        j.h(info, "info");
    }
}
