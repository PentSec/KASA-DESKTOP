package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u001a\u001a\u00020\u000bH\u0014J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010 \u001a\u00020\u000bHÆ\u0003JP\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MarkedPositionInfo;", "", "id", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "readOnly", "positionPan", "", "positionTilt", "fileOrBitmap", "", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Object;)V", "getFileOrBitmap", "()Ljava/lang/Object;", "getId", "()I", "getName", "()Ljava/lang/String;", "getPositionPan", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPositionTilt", "getReadOnly", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "clone", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Object;)Lcom/tplink/libtapocameranetwork/model/MarkedPositionInfo;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MarkedPositionInfo implements Cloneable {
    private final Object fileOrBitmap;
    private final int id;
    private final String name;
    private final Double positionPan;
    private final Double positionTilt;
    private final Integer readOnly;

    public MarkedPositionInfo(int i11, String name, Integer num, Double d11, Double d12, Object fileOrBitmap) {
        j.h(name, "name");
        j.h(fileOrBitmap, "fileOrBitmap");
        this.id = i11;
        this.name = name;
        this.readOnly = num;
        this.positionPan = d11;
        this.positionTilt = d12;
        this.fileOrBitmap = fileOrBitmap;
    }

    public static /* synthetic */ MarkedPositionInfo copy$default(MarkedPositionInfo markedPositionInfo, int i11, String str, Integer num, Double d11, Double d12, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            i11 = markedPositionInfo.id;
        }
        if ((i12 & 2) != 0) {
            str = markedPositionInfo.name;
        }
        String str2 = str;
        if ((i12 & 4) != 0) {
            num = markedPositionInfo.readOnly;
        }
        Integer num2 = num;
        if ((i12 & 8) != 0) {
            d11 = markedPositionInfo.positionPan;
        }
        Double d13 = d11;
        if ((i12 & 16) != 0) {
            d12 = markedPositionInfo.positionTilt;
        }
        Double d14 = d12;
        if ((i12 & 32) != 0) {
            obj = markedPositionInfo.fileOrBitmap;
        }
        return markedPositionInfo.copy(i11, str2, num2, d13, d14, obj);
    }

    public Object clone() throws CloneNotSupportedException {
        return copy$default(this, 0, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getReadOnly() {
        return this.readOnly;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPositionPan() {
        return this.positionPan;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getPositionTilt() {
        return this.positionTilt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getFileOrBitmap() {
        return this.fileOrBitmap;
    }

    public final MarkedPositionInfo copy(int id2, String name, Integer readOnly, Double positionPan, Double positionTilt, Object fileOrBitmap) {
        j.h(name, "name");
        j.h(fileOrBitmap, "fileOrBitmap");
        return new MarkedPositionInfo(id2, name, readOnly, positionPan, positionTilt, fileOrBitmap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkedPositionInfo)) {
            return false;
        }
        MarkedPositionInfo markedPositionInfo = (MarkedPositionInfo) other;
        return this.id == markedPositionInfo.id && j.c(this.name, markedPositionInfo.name) && j.c(this.readOnly, markedPositionInfo.readOnly) && j.c(this.positionPan, markedPositionInfo.positionPan) && j.c(this.positionTilt, markedPositionInfo.positionTilt) && j.c(this.fileOrBitmap, markedPositionInfo.fileOrBitmap);
    }

    public final Object getFileOrBitmap() {
        return this.fileOrBitmap;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getPositionPan() {
        return this.positionPan;
    }

    public final Double getPositionTilt() {
        return this.positionTilt;
    }

    public final Integer getReadOnly() {
        return this.readOnly;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        Integer num = this.readOnly;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d11 = this.positionPan;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.positionTilt;
        return ((iHashCode3 + (d12 != null ? d12.hashCode() : 0)) * 31) + this.fileOrBitmap.hashCode();
    }

    public String toString() {
        return "MarkedPositionInfo(id=" + this.id + ", name=" + this.name + ", readOnly=" + this.readOnly + ", positionPan=" + this.positionPan + ", positionTilt=" + this.positionTilt + ", fileOrBitmap=" + this.fileOrBitmap + ')';
    }
}
