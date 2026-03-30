package com.tplink.libtapocameranetwork.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0006\u0010 \u001a\u00020\u001cJ\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\""}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;", "", "type", "", LocalDBAbstractLightingEffect.VERSION, "release_date", "release_log", FirebaseAnalytics.Param.LOCATION, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "setLocation", "(Ljava/lang/String;)V", "getRelease_date", "setRelease_date", "getRelease_log", "setRelease_log", "getType", "setType", "getVersion", "setVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "needToUpgrade", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LatestFirmwareInfo {
    private String location;
    private String release_date;
    private String release_log;
    private String type;
    private String version;

    public LatestFirmwareInfo(String str, String str2, String str3, String str4, String str5) {
        this.type = str;
        this.version = str2;
        this.release_date = str3;
        this.release_log = str4;
        this.location = str5;
    }

    public static /* synthetic */ LatestFirmwareInfo copy$default(LatestFirmwareInfo latestFirmwareInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = latestFirmwareInfo.type;
        }
        if ((i11 & 2) != 0) {
            str2 = latestFirmwareInfo.version;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = latestFirmwareInfo.release_date;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = latestFirmwareInfo.release_log;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = latestFirmwareInfo.location;
        }
        return latestFirmwareInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRelease_date() {
        return this.release_date;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRelease_log() {
        return this.release_log;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    public final LatestFirmwareInfo copy(String type, String version, String release_date, String release_log, String location) {
        return new LatestFirmwareInfo(type, version, release_date, release_log, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestFirmwareInfo)) {
            return false;
        }
        LatestFirmwareInfo latestFirmwareInfo = (LatestFirmwareInfo) other;
        return j.c(this.type, latestFirmwareInfo.type) && j.c(this.version, latestFirmwareInfo.version) && j.c(this.release_date, latestFirmwareInfo.release_date) && j.c(this.release_log, latestFirmwareInfo.release_log) && j.c(this.location, latestFirmwareInfo.location);
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getRelease_date() {
        return this.release_date;
    }

    public final String getRelease_log() {
        return this.release_log;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.version;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.release_date;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.release_log;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.location;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean needToUpgrade() {
        String str = this.version;
        return !(str == null || str.length() == 0);
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setRelease_date(String str) {
        this.release_date = str;
    }

    public final void setRelease_log(String str) {
        this.release_log = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "LatestFirmwareInfo(type=" + this.type + ", version=" + this.version + ", release_date=" + this.release_date + ", release_log=" + this.release_log + ", location=" + this.location + ')';
    }
}
