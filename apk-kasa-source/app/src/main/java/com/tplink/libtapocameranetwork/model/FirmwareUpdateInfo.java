package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FirmwareUpdateInfo;", "", "downloadProgress", "", "type", "", "connectStatus", "reconnectTime", AppMeasurementSdk.ConditionalUserProperty.NAME, "disconnectReason", "downloadStatus", "verifyStatus", "(ILjava/lang/String;IILjava/lang/String;III)V", AbstractCamera.getConnectStatus, "()I", "getDisconnectReason", "getDownloadProgress", "getDownloadStatus", "getName", "()Ljava/lang/String;", "getReconnectTime", "getType", "getVerifyStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FirmwareUpdateInfo {

    @z3.c("connect_status")
    private final int connectStatus;

    @z3.c("disconnect_reason")
    private final int disconnectReason;

    @z3.c("fw_download_progress")
    private final int downloadProgress;

    @z3.c("fw_download_status")
    private final int downloadStatus;

    @z3.c(".name")
    private final String name;

    @z3.c("reconnect_time")
    private final int reconnectTime;

    @z3.c(".type")
    private final String type;

    @z3.c("fw_verify_status")
    private final int verifyStatus;

    public FirmwareUpdateInfo(int i11, String type, int i12, int i13, String name, int i14, int i15, int i16) {
        j.h(type, "type");
        j.h(name, "name");
        this.downloadProgress = i11;
        this.type = type;
        this.connectStatus = i12;
        this.reconnectTime = i13;
        this.name = name;
        this.disconnectReason = i14;
        this.downloadStatus = i15;
        this.verifyStatus = i16;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getConnectStatus() {
        return this.connectStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReconnectTime() {
        return this.reconnectTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDisconnectReason() {
        return this.disconnectReason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getVerifyStatus() {
        return this.verifyStatus;
    }

    public final FirmwareUpdateInfo copy(int downloadProgress, String type, int connectStatus, int reconnectTime, String name, int disconnectReason, int downloadStatus, int verifyStatus) {
        j.h(type, "type");
        j.h(name, "name");
        return new FirmwareUpdateInfo(downloadProgress, type, connectStatus, reconnectTime, name, disconnectReason, downloadStatus, verifyStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirmwareUpdateInfo)) {
            return false;
        }
        FirmwareUpdateInfo firmwareUpdateInfo = (FirmwareUpdateInfo) other;
        return this.downloadProgress == firmwareUpdateInfo.downloadProgress && j.c(this.type, firmwareUpdateInfo.type) && this.connectStatus == firmwareUpdateInfo.connectStatus && this.reconnectTime == firmwareUpdateInfo.reconnectTime && j.c(this.name, firmwareUpdateInfo.name) && this.disconnectReason == firmwareUpdateInfo.disconnectReason && this.downloadStatus == firmwareUpdateInfo.downloadStatus && this.verifyStatus == firmwareUpdateInfo.verifyStatus;
    }

    public final int getConnectStatus() {
        return this.connectStatus;
    }

    public final int getDisconnectReason() {
        return this.disconnectReason;
    }

    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final String getName() {
        return this.name;
    }

    public final int getReconnectTime() {
        return this.reconnectTime;
    }

    public final String getType() {
        return this.type;
    }

    public final int getVerifyStatus() {
        return this.verifyStatus;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.downloadProgress) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.connectStatus)) * 31) + Integer.hashCode(this.reconnectTime)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.disconnectReason)) * 31) + Integer.hashCode(this.downloadStatus)) * 31) + Integer.hashCode(this.verifyStatus);
    }

    public String toString() {
        return "FirmwareUpdateInfo(downloadProgress=" + this.downloadProgress + ", type=" + this.type + ", connectStatus=" + this.connectStatus + ", reconnectTime=" + this.reconnectTime + ", name=" + this.name + ", disconnectReason=" + this.disconnectReason + ", downloadStatus=" + this.downloadStatus + ", verifyStatus=" + this.verifyStatus + ')';
    }
}
