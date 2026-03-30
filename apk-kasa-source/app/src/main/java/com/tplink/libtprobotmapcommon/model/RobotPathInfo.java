package com.tplink.libtprobotmapcommon.model;

import android.graphics.Point;
import com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.d, reason: from toString */
/* JADX INFO: compiled from: RobotPathInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "Landroid/graphics/Point;", "a", "Landroid/graphics/Point;", "()Landroid/graphics/Point;", "point", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "b", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "()Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "type", "<init>", "(Landroid/graphics/Point;Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotPathInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Point point;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final RobotPathPointType type;

    public RobotPathInfo(Point point, RobotPathPointType type) {
        j.h(point, "point");
        j.h(type, "type");
        this.point = point;
        this.type = type;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RobotPathPointType getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotPathInfo)) {
            return false;
        }
        RobotPathInfo robotPathInfo = (RobotPathInfo) other;
        return j.c(this.point, robotPathInfo.point) && this.type == robotPathInfo.type;
    }

    public int hashCode() {
        return (this.point.hashCode() * 31) + this.type.hashCode();
    }

    public String toString() {
        return "RobotPathInfo(point=" + this.point + ", type=" + this.type + ')';
    }
}
