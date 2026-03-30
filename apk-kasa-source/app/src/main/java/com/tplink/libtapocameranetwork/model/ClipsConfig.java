package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ClipsConfig;", "", "()V", "retriggerTime", "", "recordBuffer", "clipsLength", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getClipsLength", "()Ljava/lang/Integer;", "setClipsLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRecordBuffer", "setRecordBuffer", "getRetriggerTime", "setRetriggerTime", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/ClipsConfig;", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ClipsConfig {

    @z3.c("clips_length")
    private Integer clipsLength;

    @z3.c("record_buffer")
    private Integer recordBuffer;

    @z3.c("retrigger_time")
    private Integer retriggerTime;

    public ClipsConfig(Integer num, Integer num2, Integer num3) {
        this.retriggerTime = num;
        this.recordBuffer = num2;
        this.clipsLength = num3;
    }

    public static /* synthetic */ ClipsConfig copy$default(ClipsConfig clipsConfig, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = clipsConfig.retriggerTime;
        }
        if ((i11 & 2) != 0) {
            num2 = clipsConfig.recordBuffer;
        }
        if ((i11 & 4) != 0) {
            num3 = clipsConfig.clipsLength;
        }
        return clipsConfig.copy(num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRetriggerTime() {
        return this.retriggerTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRecordBuffer() {
        return this.recordBuffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getClipsLength() {
        return this.clipsLength;
    }

    public final ClipsConfig copy(Integer retriggerTime, Integer recordBuffer, Integer clipsLength) {
        return new ClipsConfig(retriggerTime, recordBuffer, clipsLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClipsConfig)) {
            return false;
        }
        ClipsConfig clipsConfig = (ClipsConfig) other;
        return j.c(this.retriggerTime, clipsConfig.retriggerTime) && j.c(this.recordBuffer, clipsConfig.recordBuffer) && j.c(this.clipsLength, clipsConfig.clipsLength);
    }

    public final Integer getClipsLength() {
        return this.clipsLength;
    }

    public final Integer getRecordBuffer() {
        return this.recordBuffer;
    }

    public final Integer getRetriggerTime() {
        return this.retriggerTime;
    }

    public int hashCode() {
        Integer num = this.retriggerTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.recordBuffer;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.clipsLength;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final void setClipsLength(Integer num) {
        this.clipsLength = num;
    }

    public final void setRecordBuffer(Integer num) {
        this.recordBuffer = num;
    }

    public final void setRetriggerTime(Integer num) {
        this.retriggerTime = num;
    }

    public String toString() {
        return "ClipsConfig(retriggerTime=" + this.retriggerTime + ", recordBuffer=" + this.recordBuffer + ", clipsLength=" + this.clipsLength + ')';
    }

    public ClipsConfig() {
        this(null, null, null);
    }
}
