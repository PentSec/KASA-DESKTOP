package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SettingsCacheModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraInfoCache;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "hardwareVer", "softwareVer", "model", "mac", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHardwareVer", "()Ljava/lang/String;", "getMac", "getModel", "getName", "setName", "(Ljava/lang/String;)V", "getSoftwareVer", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CameraInfoCache {
    private final String hardwareVer;
    private final String mac;
    private final String model;
    private String name;
    private final String softwareVer;

    public CameraInfoCache(String str, String str2, String str3, String str4, String str5) {
        this.name = str;
        this.hardwareVer = str2;
        this.softwareVer = str3;
        this.model = str4;
        this.mac = str5;
    }

    public static /* synthetic */ CameraInfoCache copy$default(CameraInfoCache cameraInfoCache, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = cameraInfoCache.name;
        }
        if ((i11 & 2) != 0) {
            str2 = cameraInfoCache.hardwareVer;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = cameraInfoCache.softwareVer;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = cameraInfoCache.model;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = cameraInfoCache.mac;
        }
        return cameraInfoCache.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSoftwareVer() {
        return this.softwareVer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    public final CameraInfoCache copy(String name, String hardwareVer, String softwareVer, String model, String mac) {
        return new CameraInfoCache(name, hardwareVer, softwareVer, model, mac);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraInfoCache)) {
            return false;
        }
        CameraInfoCache cameraInfoCache = (CameraInfoCache) other;
        return j.c(this.name, cameraInfoCache.name) && j.c(this.hardwareVer, cameraInfoCache.hardwareVer) && j.c(this.softwareVer, cameraInfoCache.softwareVer) && j.c(this.model, cameraInfoCache.model) && j.c(this.mac, cameraInfoCache.mac);
    }

    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSoftwareVer() {
        return this.softwareVer;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hardwareVer;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.softwareVer;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.model;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mac;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "CameraInfoCache(name=" + this.name + ", hardwareVer=" + this.hardwareVer + ", softwareVer=" + this.softwareVer + ", model=" + this.model + ", mac=" + this.mac + ')';
    }
}
