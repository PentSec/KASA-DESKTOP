package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "detectionInfo", "Lcom/tplink/libtapocameranetwork/model/DetectionInfo;", "armScheduleInfo", "Lcom/tplink/libtapocameranetwork/model/ArmScheduleInfo;", "(Lcom/tplink/libtapocameranetwork/model/DetectionInfo;Lcom/tplink/libtapocameranetwork/model/ArmScheduleInfo;)V", "getArmScheduleInfo", "()Lcom/tplink/libtapocameranetwork/model/ArmScheduleInfo;", "getDetectionInfo", "()Lcom/tplink/libtapocameranetwork/model/DetectionInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LineCrossingDetectionInfo {
    private final ArmScheduleInfo armScheduleInfo;
    private final DetectionInfo detectionInfo;

    public LineCrossingDetectionInfo(DetectionInfo detectionInfo, ArmScheduleInfo armScheduleInfo) {
        this.detectionInfo = detectionInfo;
        this.armScheduleInfo = armScheduleInfo;
    }

    public static /* synthetic */ LineCrossingDetectionInfo copy$default(LineCrossingDetectionInfo lineCrossingDetectionInfo, DetectionInfo detectionInfo, ArmScheduleInfo armScheduleInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            detectionInfo = lineCrossingDetectionInfo.detectionInfo;
        }
        if ((i11 & 2) != 0) {
            armScheduleInfo = lineCrossingDetectionInfo.armScheduleInfo;
        }
        return lineCrossingDetectionInfo.copy(detectionInfo, armScheduleInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DetectionInfo getDetectionInfo() {
        return this.detectionInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArmScheduleInfo getArmScheduleInfo() {
        return this.armScheduleInfo;
    }

    public final LineCrossingDetectionInfo copy(DetectionInfo detectionInfo, ArmScheduleInfo armScheduleInfo) {
        return new LineCrossingDetectionInfo(detectionInfo, armScheduleInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineCrossingDetectionInfo)) {
            return false;
        }
        LineCrossingDetectionInfo lineCrossingDetectionInfo = (LineCrossingDetectionInfo) other;
        return j.c(this.detectionInfo, lineCrossingDetectionInfo.detectionInfo) && j.c(this.armScheduleInfo, lineCrossingDetectionInfo.armScheduleInfo);
    }

    public final ArmScheduleInfo getArmScheduleInfo() {
        return this.armScheduleInfo;
    }

    public final DetectionInfo getDetectionInfo() {
        return this.detectionInfo;
    }

    public int hashCode() {
        DetectionInfo detectionInfo = this.detectionInfo;
        int iHashCode = (detectionInfo == null ? 0 : detectionInfo.hashCode()) * 31;
        ArmScheduleInfo armScheduleInfo = this.armScheduleInfo;
        return iHashCode + (armScheduleInfo != null ? armScheduleInfo.hashCode() : 0);
    }

    public String toString() {
        return "LineCrossingDetectionInfo(detectionInfo=" + this.detectionInfo + ", armScheduleInfo=" + this.armScheduleInfo + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LineCrossingDetectionInfo(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        Module module = Module.LINE_CROSSING_DETECTION;
        this((DetectionInfo) Model.typeCast(wrappers, module, Section.DETECTION), (ArmScheduleInfo) Model.typeCast(wrappers, module, Section.ARMING_SCHEDULE));
    }
}
