package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionRegion;", "", "point1X", "", "point1Y", "point2X", "point2Y", "sensitivity", "direction", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDirection", "()Ljava/lang/String;", "getPoint1X", "getPoint1Y", "getPoint2X", "getPoint2Y", "getSensitivity", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LineCrossingDetectionRegion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String direction;

    @z3.c("pt1_x")
    private final String point1X;

    @z3.c("pt1_y")
    private final String point1Y;

    @z3.c("pt2_x")
    private final String point2X;

    @z3.c("pt2_y")
    private final String point2Y;
    private final String sensitivity;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionRegion$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "", "", "", "Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionRegion;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<List<? extends Map<String, ? extends LineCrossingDetectionRegion>>> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ List<? extends Map<String, ? extends LineCrossingDetectionRegion>> fromResponse(Response response) {
            return fromResponse2((Response<Wrappers>) response);
        }

        private Companion() {
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        /* JADX INFO: renamed from: fromResponse, reason: avoid collision after fix types in other method */
        public List<? extends Map<String, ? extends LineCrossingDetectionRegion>> fromResponse2(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_LINE_CROSSING_DETECTION_REGION.getValue())) {
                return (List) Model.typeCast(response.getResult(), Module.LINE_CROSSING_DETECTION, Section.REGION_INFO);
            }
            return null;
        }
    }

    public LineCrossingDetectionRegion(String point1X, String point1Y, String point2X, String point2Y, String str, String direction) {
        j.h(point1X, "point1X");
        j.h(point1Y, "point1Y");
        j.h(point2X, "point2X");
        j.h(point2Y, "point2Y");
        j.h(direction, "direction");
        this.point1X = point1X;
        this.point1Y = point1Y;
        this.point2X = point2X;
        this.point2Y = point2Y;
        this.sensitivity = str;
        this.direction = direction;
    }

    public static /* synthetic */ LineCrossingDetectionRegion copy$default(LineCrossingDetectionRegion lineCrossingDetectionRegion, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = lineCrossingDetectionRegion.point1X;
        }
        if ((i11 & 2) != 0) {
            str2 = lineCrossingDetectionRegion.point1Y;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = lineCrossingDetectionRegion.point2X;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            str4 = lineCrossingDetectionRegion.point2Y;
        }
        String str9 = str4;
        if ((i11 & 16) != 0) {
            str5 = lineCrossingDetectionRegion.sensitivity;
        }
        String str10 = str5;
        if ((i11 & 32) != 0) {
            str6 = lineCrossingDetectionRegion.direction;
        }
        return lineCrossingDetectionRegion.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoint1X() {
        return this.point1X;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoint1Y() {
        return this.point1Y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPoint2X() {
        return this.point2X;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPoint2Y() {
        return this.point2Y;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    public final LineCrossingDetectionRegion copy(String point1X, String point1Y, String point2X, String point2Y, String sensitivity, String direction) {
        j.h(point1X, "point1X");
        j.h(point1Y, "point1Y");
        j.h(point2X, "point2X");
        j.h(point2Y, "point2Y");
        j.h(direction, "direction");
        return new LineCrossingDetectionRegion(point1X, point1Y, point2X, point2Y, sensitivity, direction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineCrossingDetectionRegion)) {
            return false;
        }
        LineCrossingDetectionRegion lineCrossingDetectionRegion = (LineCrossingDetectionRegion) other;
        return j.c(this.point1X, lineCrossingDetectionRegion.point1X) && j.c(this.point1Y, lineCrossingDetectionRegion.point1Y) && j.c(this.point2X, lineCrossingDetectionRegion.point2X) && j.c(this.point2Y, lineCrossingDetectionRegion.point2Y) && j.c(this.sensitivity, lineCrossingDetectionRegion.sensitivity) && j.c(this.direction, lineCrossingDetectionRegion.direction);
    }

    public final String getDirection() {
        return this.direction;
    }

    public final String getPoint1X() {
        return this.point1X;
    }

    public final String getPoint1Y() {
        return this.point1Y;
    }

    public final String getPoint2X() {
        return this.point2X;
    }

    public final String getPoint2Y() {
        return this.point2Y;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public int hashCode() {
        int iHashCode = ((((((this.point1X.hashCode() * 31) + this.point1Y.hashCode()) * 31) + this.point2X.hashCode()) * 31) + this.point2Y.hashCode()) * 31;
        String str = this.sensitivity;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.direction.hashCode();
    }

    public String toString() {
        return "LineCrossingDetectionRegion(point1X=" + this.point1X + ", point1Y=" + this.point1Y + ", point2X=" + this.point2X + ", point2Y=" + this.point2Y + ", sensitivity=" + this.sensitivity + ", direction=" + this.direction + ')';
    }
}
