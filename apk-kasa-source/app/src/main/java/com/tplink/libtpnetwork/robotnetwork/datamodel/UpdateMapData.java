package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/UpdateMapData;", "", "mapId", "", "pointStart", "pointCount", PreviewAudio.AUDIO_ENABLE, "", "mapData", "", "(IIIZLjava/lang/String;)V", AbstractCamera.getEnable, "()Z", "getMapData", "()Ljava/lang/String;", "getMapId", "()I", "getPointCount", "getPointStart", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UpdateMapData {

    @c("queue_enable")
    private final boolean enable;

    @c("map_data")
    private final String mapData;

    @c("map_id")
    private final int mapId;

    @c("point_count")
    private final int pointCount;

    @c("point_start")
    private final int pointStart;

    public UpdateMapData(int i11, int i12, int i13, boolean z11, String mapData) {
        j.h(mapData, "mapData");
        this.mapId = i11;
        this.pointStart = i12;
        this.pointCount = i13;
        this.enable = z11;
        this.mapData = mapData;
    }

    public static /* synthetic */ UpdateMapData copy$default(UpdateMapData updateMapData, int i11, int i12, int i13, boolean z11, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = updateMapData.mapId;
        }
        if ((i14 & 2) != 0) {
            i12 = updateMapData.pointStart;
        }
        int i15 = i12;
        if ((i14 & 4) != 0) {
            i13 = updateMapData.pointCount;
        }
        int i16 = i13;
        if ((i14 & 8) != 0) {
            z11 = updateMapData.enable;
        }
        boolean z12 = z11;
        if ((i14 & 16) != 0) {
            str = updateMapData.mapData;
        }
        return updateMapData.copy(i11, i15, i16, z12, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPointStart() {
        return this.pointStart;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPointCount() {
        return this.pointCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMapData() {
        return this.mapData;
    }

    public final UpdateMapData copy(int mapId, int pointStart, int pointCount, boolean enable, String mapData) {
        j.h(mapData, "mapData");
        return new UpdateMapData(mapId, pointStart, pointCount, enable, mapData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateMapData)) {
            return false;
        }
        UpdateMapData updateMapData = (UpdateMapData) other;
        return this.mapId == updateMapData.mapId && this.pointStart == updateMapData.pointStart && this.pointCount == updateMapData.pointCount && this.enable == updateMapData.enable && j.c(this.mapData, updateMapData.mapData);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getMapData() {
        return this.mapData;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final int getPointCount() {
        return this.pointCount;
    }

    public final int getPointStart() {
        return this.pointStart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.mapId) * 31) + Integer.hashCode(this.pointStart)) * 31) + Integer.hashCode(this.pointCount)) * 31;
        boolean z11 = this.enable;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((iHashCode + r12) * 31) + this.mapData.hashCode();
    }

    public String toString() {
        return "UpdateMapData(mapId=" + this.mapId + ", pointStart=" + this.pointStart + ", pointCount=" + this.pointCount + ", enable=" + this.enable + ", mapData=" + this.mapData + ')';
    }
}
