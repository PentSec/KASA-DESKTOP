package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J}\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006."}, d2 = {"Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionRegion;", "", "leftTopX", "", "leftTopY", "rightTopX", "rightTopY", "leftBottomX", "leftBottomY", "rightBottomX", "rightBottomY", "sensitivity", "threshold", "percentage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLeftBottomX", "()Ljava/lang/String;", "getLeftBottomY", "getLeftTopX", "getLeftTopY", "getPercentage", "getRightBottomX", "getRightBottomY", "getRightTopX", "getRightTopY", "getSensitivity", "getThreshold", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IntrusionDetectionRegion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("pt3_x")
    private final String leftBottomX;

    @z3.c("pt3_y")
    private final String leftBottomY;

    @z3.c("pt1_x")
    private final String leftTopX;

    @z3.c("pt1_y")
    private final String leftTopY;
    private final String percentage;

    @z3.c("pt4_x")
    private final String rightBottomX;

    @z3.c("pt4_y")
    private final String rightBottomY;

    @z3.c("pt2_x")
    private final String rightTopX;

    @z3.c("pt2_y")
    private final String rightTopY;
    private final String sensitivity;
    private final String threshold;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionRegion$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "", "", "", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionRegion;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<List<? extends Map<String, ? extends IntrusionDetectionRegion>>> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ List<? extends Map<String, ? extends IntrusionDetectionRegion>> fromResponse(Response response) {
            return fromResponse2((Response<Wrappers>) response);
        }

        private Companion() {
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        /* JADX INFO: renamed from: fromResponse, reason: avoid collision after fix types in other method */
        public List<? extends Map<String, ? extends IntrusionDetectionRegion>> fromResponse2(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_INTRUSION_DETECTION_REGION.getValue())) {
                return (List) Model.typeCast(response.getResult(), Module.INTRUSION_DETECTION, Section.REGION_INFO);
            }
            return null;
        }
    }

    public IntrusionDetectionRegion(String leftTopX, String leftTopY, String rightTopX, String rightTopY, String leftBottomX, String leftBottomY, String rightBottomX, String rightBottomY, String str, String str2, String str3) {
        j.h(leftTopX, "leftTopX");
        j.h(leftTopY, "leftTopY");
        j.h(rightTopX, "rightTopX");
        j.h(rightTopY, "rightTopY");
        j.h(leftBottomX, "leftBottomX");
        j.h(leftBottomY, "leftBottomY");
        j.h(rightBottomX, "rightBottomX");
        j.h(rightBottomY, "rightBottomY");
        this.leftTopX = leftTopX;
        this.leftTopY = leftTopY;
        this.rightTopX = rightTopX;
        this.rightTopY = rightTopY;
        this.leftBottomX = leftBottomX;
        this.leftBottomY = leftBottomY;
        this.rightBottomX = rightBottomX;
        this.rightBottomY = rightBottomY;
        this.sensitivity = str;
        this.threshold = str2;
        this.percentage = str3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLeftTopX() {
        return this.leftTopX;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getThreshold() {
        return this.threshold;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLeftTopY() {
        return this.leftTopY;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRightTopX() {
        return this.rightTopX;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRightTopY() {
        return this.rightTopY;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLeftBottomX() {
        return this.leftBottomX;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLeftBottomY() {
        return this.leftBottomY;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRightBottomX() {
        return this.rightBottomX;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRightBottomY() {
        return this.rightBottomY;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    public final IntrusionDetectionRegion copy(String leftTopX, String leftTopY, String rightTopX, String rightTopY, String leftBottomX, String leftBottomY, String rightBottomX, String rightBottomY, String sensitivity, String threshold, String percentage) {
        j.h(leftTopX, "leftTopX");
        j.h(leftTopY, "leftTopY");
        j.h(rightTopX, "rightTopX");
        j.h(rightTopY, "rightTopY");
        j.h(leftBottomX, "leftBottomX");
        j.h(leftBottomY, "leftBottomY");
        j.h(rightBottomX, "rightBottomX");
        j.h(rightBottomY, "rightBottomY");
        return new IntrusionDetectionRegion(leftTopX, leftTopY, rightTopX, rightTopY, leftBottomX, leftBottomY, rightBottomX, rightBottomY, sensitivity, threshold, percentage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntrusionDetectionRegion)) {
            return false;
        }
        IntrusionDetectionRegion intrusionDetectionRegion = (IntrusionDetectionRegion) other;
        return j.c(this.leftTopX, intrusionDetectionRegion.leftTopX) && j.c(this.leftTopY, intrusionDetectionRegion.leftTopY) && j.c(this.rightTopX, intrusionDetectionRegion.rightTopX) && j.c(this.rightTopY, intrusionDetectionRegion.rightTopY) && j.c(this.leftBottomX, intrusionDetectionRegion.leftBottomX) && j.c(this.leftBottomY, intrusionDetectionRegion.leftBottomY) && j.c(this.rightBottomX, intrusionDetectionRegion.rightBottomX) && j.c(this.rightBottomY, intrusionDetectionRegion.rightBottomY) && j.c(this.sensitivity, intrusionDetectionRegion.sensitivity) && j.c(this.threshold, intrusionDetectionRegion.threshold) && j.c(this.percentage, intrusionDetectionRegion.percentage);
    }

    public final String getLeftBottomX() {
        return this.leftBottomX;
    }

    public final String getLeftBottomY() {
        return this.leftBottomY;
    }

    public final String getLeftTopX() {
        return this.leftTopX;
    }

    public final String getLeftTopY() {
        return this.leftTopY;
    }

    public final String getPercentage() {
        return this.percentage;
    }

    public final String getRightBottomX() {
        return this.rightBottomX;
    }

    public final String getRightBottomY() {
        return this.rightBottomY;
    }

    public final String getRightTopX() {
        return this.rightTopX;
    }

    public final String getRightTopY() {
        return this.rightTopY;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public final String getThreshold() {
        return this.threshold;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.leftTopX.hashCode() * 31) + this.leftTopY.hashCode()) * 31) + this.rightTopX.hashCode()) * 31) + this.rightTopY.hashCode()) * 31) + this.leftBottomX.hashCode()) * 31) + this.leftBottomY.hashCode()) * 31) + this.rightBottomX.hashCode()) * 31) + this.rightBottomY.hashCode()) * 31;
        String str = this.sensitivity;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.threshold;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.percentage;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "IntrusionDetectionRegion(leftTopX=" + this.leftTopX + ", leftTopY=" + this.leftTopY + ", rightTopX=" + this.rightTopX + ", rightTopY=" + this.rightTopY + ", leftBottomX=" + this.leftBottomX + ", leftBottomY=" + this.leftBottomY + ", rightBottomX=" + this.rightBottomX + ", rightBottomY=" + this.rightBottomY + ", sensitivity=" + this.sensitivity + ", threshold=" + this.threshold + ", percentage=" + this.percentage + ')';
    }
}
