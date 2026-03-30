package com.tplink.libtprobotmapcommon.model;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.b, reason: from toString */
/* JADX INFO: compiled from: RobotMapThumbnail.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\t\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "mapId", "getMapName", "mapName", "Landroid/graphics/Bitmap;", "c", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "mapBitmap", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotMapThumbnail {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String mapId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String mapName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Bitmap mapBitmap;

    public RobotMapThumbnail(String mapId, String mapName, Bitmap bitmap) {
        j.h(mapId, "mapId");
        j.h(mapName, "mapName");
        this.mapId = mapId;
        this.mapName = mapName;
        this.mapBitmap = bitmap;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bitmap getMapBitmap() {
        return this.mapBitmap;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapThumbnail)) {
            return false;
        }
        RobotMapThumbnail robotMapThumbnail = (RobotMapThumbnail) other;
        return j.c(this.mapId, robotMapThumbnail.mapId) && j.c(this.mapName, robotMapThumbnail.mapName) && j.c(this.mapBitmap, robotMapThumbnail.mapBitmap);
    }

    public int hashCode() {
        int iHashCode = ((this.mapId.hashCode() * 31) + this.mapName.hashCode()) * 31;
        Bitmap bitmap = this.mapBitmap;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "RobotMapThumbnail(mapId=" + this.mapId + ", mapName=" + this.mapName + ", mapBitmap=" + this.mapBitmap + ')';
    }
}
