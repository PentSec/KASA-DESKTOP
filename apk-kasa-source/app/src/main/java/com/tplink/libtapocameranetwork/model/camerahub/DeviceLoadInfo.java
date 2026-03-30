package com.tplink.libtapocameranetwork.model.camerahub;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001)BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003Jh\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010&\u001a\u00020$J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013¨\u0006*"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "", "camMaxLoadNum", "", "camCurLoadNum", "camLoadLevel", "", "usedMemory", "totalMemory", "maxLoadNum", "curLoadNum", "loadLevel", "(IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getCamCurLoadNum", "()I", "getCamLoadLevel", "()Ljava/lang/String;", "getCamMaxLoadNum", "getCurLoadNum", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLoadLevel", "getMaxLoadNum", "getTotalMemory", "getUsedMemory", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "equals", "", "other", "hasValidIoTLoadInfo", "hashCode", "toString", "LoadType", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DeviceLoadInfo {

    @c("cam_cur_load_num")
    private final int camCurLoadNum;

    @c("cam_load_level")
    private final String camLoadLevel;

    @c("cam_max_load_num")
    private final int camMaxLoadNum;

    @c("cur_load_num")
    private final Integer curLoadNum;

    @c("load_level")
    private final String loadLevel;

    @c("max_load_num")
    private final Integer maxLoadNum;

    @c("total_memory")
    private final Integer totalMemory;

    @c("used_memory")
    private final Integer usedMemory;

    /* JADX INFO: compiled from: CameraHubModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo$LoadType;", "", "(Ljava/lang/String;I)V", "CAMERA", "IOT", "ALL", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum LoadType {
        CAMERA,
        IOT,
        ALL
    }

    public DeviceLoadInfo(int i11, int i12, String camLoadLevel, Integer num, Integer num2, Integer num3, Integer num4, String str) {
        j.h(camLoadLevel, "camLoadLevel");
        this.camMaxLoadNum = i11;
        this.camCurLoadNum = i12;
        this.camLoadLevel = camLoadLevel;
        this.usedMemory = num;
        this.totalMemory = num2;
        this.maxLoadNum = num3;
        this.curLoadNum = num4;
        this.loadLevel = str;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCamMaxLoadNum() {
        return this.camMaxLoadNum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCamCurLoadNum() {
        return this.camCurLoadNum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCamLoadLevel() {
        return this.camLoadLevel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getUsedMemory() {
        return this.usedMemory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalMemory() {
        return this.totalMemory;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMaxLoadNum() {
        return this.maxLoadNum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getCurLoadNum() {
        return this.curLoadNum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLoadLevel() {
        return this.loadLevel;
    }

    public final DeviceLoadInfo copy(int camMaxLoadNum, int camCurLoadNum, String camLoadLevel, Integer usedMemory, Integer totalMemory, Integer maxLoadNum, Integer curLoadNum, String loadLevel) {
        j.h(camLoadLevel, "camLoadLevel");
        return new DeviceLoadInfo(camMaxLoadNum, camCurLoadNum, camLoadLevel, usedMemory, totalMemory, maxLoadNum, curLoadNum, loadLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceLoadInfo)) {
            return false;
        }
        DeviceLoadInfo deviceLoadInfo = (DeviceLoadInfo) other;
        return this.camMaxLoadNum == deviceLoadInfo.camMaxLoadNum && this.camCurLoadNum == deviceLoadInfo.camCurLoadNum && j.c(this.camLoadLevel, deviceLoadInfo.camLoadLevel) && j.c(this.usedMemory, deviceLoadInfo.usedMemory) && j.c(this.totalMemory, deviceLoadInfo.totalMemory) && j.c(this.maxLoadNum, deviceLoadInfo.maxLoadNum) && j.c(this.curLoadNum, deviceLoadInfo.curLoadNum) && j.c(this.loadLevel, deviceLoadInfo.loadLevel);
    }

    public final int getCamCurLoadNum() {
        return this.camCurLoadNum;
    }

    public final String getCamLoadLevel() {
        return this.camLoadLevel;
    }

    public final int getCamMaxLoadNum() {
        return this.camMaxLoadNum;
    }

    public final Integer getCurLoadNum() {
        return this.curLoadNum;
    }

    public final String getLoadLevel() {
        return this.loadLevel;
    }

    public final Integer getMaxLoadNum() {
        return this.maxLoadNum;
    }

    public final Integer getTotalMemory() {
        return this.totalMemory;
    }

    public final Integer getUsedMemory() {
        return this.usedMemory;
    }

    public final boolean hasValidIoTLoadInfo() {
        return (this.curLoadNum == null || this.maxLoadNum == null) ? false : true;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.camMaxLoadNum) * 31) + Integer.hashCode(this.camCurLoadNum)) * 31) + this.camLoadLevel.hashCode()) * 31;
        Integer num = this.usedMemory;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalMemory;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxLoadNum;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.curLoadNum;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.loadLevel;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DeviceLoadInfo(camMaxLoadNum=" + this.camMaxLoadNum + ", camCurLoadNum=" + this.camCurLoadNum + ", camLoadLevel=" + this.camLoadLevel + ", usedMemory=" + this.usedMemory + ", totalMemory=" + this.totalMemory + ", maxLoadNum=" + this.maxLoadNum + ", curLoadNum=" + this.curLoadNum + ", loadLevel=" + this.loadLevel + ')';
    }
}
