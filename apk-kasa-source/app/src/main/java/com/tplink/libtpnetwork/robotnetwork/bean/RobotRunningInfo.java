package com.tplink.libtpnetwork.robotnetwork.bean;

import androidx.core.app.FrameMetricsAggregator;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotErrorStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotRunningInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000fJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u00102\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010 J\u0080\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u000209HÖ\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"¨\u0006:"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotRunningInfo;", "", "status", "", "errStatus", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotErrorStatus;", "battery", "mopEquipped", "", "cleanTime", "cleanArea", "unCleanArea", "cleanMode", "workStatus", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getBattery", "()Ljava/lang/Integer;", "setBattery", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCleanArea", "setCleanArea", "getCleanMode", "setCleanMode", "getCleanTime", "setCleanTime", "getErrStatus", "()Ljava/util/List;", "setErrStatus", "(Ljava/util/List;)V", "getMopEquipped", "()Ljava/lang/Boolean;", "setMopEquipped", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getStatus", "setStatus", "getUnCleanArea", "setUnCleanArea", "getWorkStatus", "setWorkStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotRunningInfo;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotRunningInfo {
    private Integer battery;
    private Integer cleanArea;
    private Integer cleanMode;
    private Integer cleanTime;
    private List<RobotErrorStatus> errStatus;
    private Boolean mopEquipped;
    private Integer status;
    private Integer unCleanArea;
    private Boolean workStatus;

    public RobotRunningInfo() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    public final List<RobotErrorStatus> component2() {
        return this.errStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBattery() {
        return this.battery;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMopEquipped() {
        return this.mopEquipped;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCleanTime() {
        return this.cleanTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCleanArea() {
        return this.cleanArea;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getUnCleanArea() {
        return this.unCleanArea;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getWorkStatus() {
        return this.workStatus;
    }

    public final RobotRunningInfo copy(Integer status, List<RobotErrorStatus> errStatus, Integer battery, Boolean mopEquipped, Integer cleanTime, Integer cleanArea, Integer unCleanArea, Integer cleanMode, Boolean workStatus) {
        return new RobotRunningInfo(status, errStatus, battery, mopEquipped, cleanTime, cleanArea, unCleanArea, cleanMode, workStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotRunningInfo)) {
            return false;
        }
        RobotRunningInfo robotRunningInfo = (RobotRunningInfo) other;
        return j.c(this.status, robotRunningInfo.status) && j.c(this.errStatus, robotRunningInfo.errStatus) && j.c(this.battery, robotRunningInfo.battery) && j.c(this.mopEquipped, robotRunningInfo.mopEquipped) && j.c(this.cleanTime, robotRunningInfo.cleanTime) && j.c(this.cleanArea, robotRunningInfo.cleanArea) && j.c(this.unCleanArea, robotRunningInfo.unCleanArea) && j.c(this.cleanMode, robotRunningInfo.cleanMode) && j.c(this.workStatus, robotRunningInfo.workStatus);
    }

    public final Integer getBattery() {
        return this.battery;
    }

    public final Integer getCleanArea() {
        return this.cleanArea;
    }

    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    public final Integer getCleanTime() {
        return this.cleanTime;
    }

    public final List<RobotErrorStatus> getErrStatus() {
        return this.errStatus;
    }

    public final Boolean getMopEquipped() {
        return this.mopEquipped;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getUnCleanArea() {
        return this.unCleanArea;
    }

    public final Boolean getWorkStatus() {
        return this.workStatus;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<RobotErrorStatus> list = this.errStatus;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.battery;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.mopEquipped;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.cleanTime;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.cleanArea;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.unCleanArea;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.cleanMode;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool2 = this.workStatus;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final void setBattery(Integer num) {
        this.battery = num;
    }

    public final void setCleanArea(Integer num) {
        this.cleanArea = num;
    }

    public final void setCleanMode(Integer num) {
        this.cleanMode = num;
    }

    public final void setCleanTime(Integer num) {
        this.cleanTime = num;
    }

    public final void setErrStatus(List<RobotErrorStatus> list) {
        this.errStatus = list;
    }

    public final void setMopEquipped(Boolean bool) {
        this.mopEquipped = bool;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setUnCleanArea(Integer num) {
        this.unCleanArea = num;
    }

    public final void setWorkStatus(Boolean bool) {
        this.workStatus = bool;
    }

    public String toString() {
        return "RobotRunningInfo(status=" + this.status + ", errStatus=" + this.errStatus + ", battery=" + this.battery + ", mopEquipped=" + this.mopEquipped + ", cleanTime=" + this.cleanTime + ", cleanArea=" + this.cleanArea + ", unCleanArea=" + this.unCleanArea + ", cleanMode=" + this.cleanMode + ", workStatus=" + this.workStatus + ')';
    }

    public RobotRunningInfo(Integer num, List<RobotErrorStatus> list, Integer num2, Boolean bool, Integer num3, Integer num4, Integer num5, Integer num6, Boolean bool2) {
        this.status = num;
        this.errStatus = list;
        this.battery = num2;
        this.mopEquipped = bool;
        this.cleanTime = num3;
        this.cleanArea = num4;
        this.unCleanArea = num5;
        this.cleanMode = num6;
        this.workStatus = bool2;
    }

    public /* synthetic */ RobotRunningInfo(Integer num, List list, Integer num2, Boolean bool, Integer num3, Integer num4, Integer num5, Integer num6, Boolean bool2, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : bool, (i11 & 16) != 0 ? null : num3, (i11 & 32) != 0 ? null : num4, (i11 & 64) != 0 ? null : num5, (i11 & 128) != 0 ? null : num6, (i11 & 256) == 0 ? bool2 : null);
    }
}
