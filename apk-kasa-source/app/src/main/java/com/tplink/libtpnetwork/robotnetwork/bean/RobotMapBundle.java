package com.tplink.libtpnetwork.robotnetwork.bean;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotMapBundle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotMapBundle;", "", "mapData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "pathData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;)V", "getMapData", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "setMapData", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;)V", "getPathData", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "setPathData", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMapBundle {
    private RobotMapData mapData;
    private RobotPathData pathData;

    public RobotMapBundle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RobotMapBundle copy$default(RobotMapBundle robotMapBundle, RobotMapData robotMapData, RobotPathData robotPathData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            robotMapData = robotMapBundle.mapData;
        }
        if ((i11 & 2) != 0) {
            robotPathData = robotMapBundle.pathData;
        }
        return robotMapBundle.copy(robotMapData, robotPathData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RobotMapData getMapData() {
        return this.mapData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RobotPathData getPathData() {
        return this.pathData;
    }

    public final RobotMapBundle copy(RobotMapData mapData, RobotPathData pathData) {
        return new RobotMapBundle(mapData, pathData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapBundle)) {
            return false;
        }
        RobotMapBundle robotMapBundle = (RobotMapBundle) other;
        return j.c(this.mapData, robotMapBundle.mapData) && j.c(this.pathData, robotMapBundle.pathData);
    }

    public final RobotMapData getMapData() {
        return this.mapData;
    }

    public final RobotPathData getPathData() {
        return this.pathData;
    }

    public int hashCode() {
        RobotMapData robotMapData = this.mapData;
        int iHashCode = (robotMapData == null ? 0 : robotMapData.hashCode()) * 31;
        RobotPathData robotPathData = this.pathData;
        return iHashCode + (robotPathData != null ? robotPathData.hashCode() : 0);
    }

    public final void setMapData(RobotMapData robotMapData) {
        this.mapData = robotMapData;
    }

    public final void setPathData(RobotPathData robotPathData) {
        this.pathData = robotPathData;
    }

    public String toString() {
        return "RobotMapBundle(mapData=" + this.mapData + ", pathData=" + this.pathData + ')';
    }

    public RobotMapBundle(RobotMapData robotMapData, RobotPathData robotPathData) {
        this.mapData = robotMapData;
        this.pathData = robotPathData;
    }

    public /* synthetic */ RobotMapBundle(RobotMapData robotMapData, RobotPathData robotPathData, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : robotMapData, (i11 & 2) != 0 ? null : robotPathData);
    }
}
