package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u0019\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ<\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfigParams;", "", "type", "", "cleanConfig", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "(Ljava/lang/String;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;)V", "cleanTimes", "", "sweepLevel", "mopLevel", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCleanTimes", "()Ljava/lang/Integer;", "setCleanTimes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMopLevel", "setMopLevel", "getSweepLevel", "setSweepLevel", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfigParams;", "equals", "", "other", "hashCode", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotCleanConfigParams {
    public static final String TYPE_GLOBAL = "global";
    public static final String TYPE_POSE = "pose";
    public static final String TYPE_RUNNING = "running";

    @c(RobotCleanConfig.CLEAN_NUMBER)
    private Integer cleanTimes;

    @c(RobotCleanConfig.CISTERN)
    private Integer mopLevel;

    @c(RobotCleanConfig.SUCTION)
    private Integer sweepLevel;

    @c("type")
    private String type;

    public RobotCleanConfigParams() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RobotCleanConfigParams copy$default(RobotCleanConfigParams robotCleanConfigParams, String str, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = robotCleanConfigParams.type;
        }
        if ((i11 & 2) != 0) {
            num = robotCleanConfigParams.cleanTimes;
        }
        if ((i11 & 4) != 0) {
            num2 = robotCleanConfigParams.sweepLevel;
        }
        if ((i11 & 8) != 0) {
            num3 = robotCleanConfigParams.mopLevel;
        }
        return robotCleanConfigParams.copy(str, num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCleanTimes() {
        return this.cleanTimes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSweepLevel() {
        return this.sweepLevel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMopLevel() {
        return this.mopLevel;
    }

    public final RobotCleanConfigParams copy(String type, Integer cleanTimes, Integer sweepLevel, Integer mopLevel) {
        j.h(type, "type");
        return new RobotCleanConfigParams(type, cleanTimes, sweepLevel, mopLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanConfigParams)) {
            return false;
        }
        RobotCleanConfigParams robotCleanConfigParams = (RobotCleanConfigParams) other;
        return j.c(this.type, robotCleanConfigParams.type) && j.c(this.cleanTimes, robotCleanConfigParams.cleanTimes) && j.c(this.sweepLevel, robotCleanConfigParams.sweepLevel) && j.c(this.mopLevel, robotCleanConfigParams.mopLevel);
    }

    public final Integer getCleanTimes() {
        return this.cleanTimes;
    }

    public final Integer getMopLevel() {
        return this.mopLevel;
    }

    public final Integer getSweepLevel() {
        return this.sweepLevel;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Integer num = this.cleanTimes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sweepLevel;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.mopLevel;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final void setCleanTimes(Integer num) {
        this.cleanTimes = num;
    }

    public final void setMopLevel(Integer num) {
        this.mopLevel = num;
    }

    public final void setSweepLevel(Integer num) {
        this.sweepLevel = num;
    }

    public final void setType(String str) {
        j.h(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        return "RobotCleanConfigParams(type=" + this.type + ", cleanTimes=" + this.cleanTimes + ", sweepLevel=" + this.sweepLevel + ", mopLevel=" + this.mopLevel + ')';
    }

    public RobotCleanConfigParams(String type, Integer num, Integer num2, Integer num3) {
        j.h(type, "type");
        this.type = type;
        this.cleanTimes = num;
        this.sweepLevel = num2;
        this.mopLevel = num3;
    }

    public /* synthetic */ RobotCleanConfigParams(String str, Integer num, Integer num2, Integer num3, int i11, f fVar) {
        this((i11 & 1) != 0 ? TYPE_RUNNING : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : num3);
    }

    public /* synthetic */ RobotCleanConfigParams(String str, RobotCleanConfig robotCleanConfig, int i11, f fVar) {
        this((i11 & 1) != 0 ? TYPE_RUNNING : str, robotCleanConfig);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotCleanConfigParams(String type, RobotCleanConfig cleanConfig) {
        this(type, Integer.valueOf(cleanConfig.getCleanTimes()), Integer.valueOf(cleanConfig.getSweepLevel()), Integer.valueOf(cleanConfig.getMopLevel()));
        j.h(type, "type");
        j.h(cleanConfig, "cleanConfig");
    }
}
