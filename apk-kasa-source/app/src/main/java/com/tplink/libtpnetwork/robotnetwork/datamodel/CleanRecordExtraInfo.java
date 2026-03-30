package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libutility.Base64TypeAdapter;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.b;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b=\b\u0086\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000e\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0002\u0010\u001eJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u001aHÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0010HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\nHÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u001b\u0010Q\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000e\u0018\u00010\u000eHÂ\u0003J\u0093\u0002\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000e\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0010HÆ\u0001J\u0013\u0010S\u001a\u00020\n2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u0003HÖ\u0001J\t\u0010V\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R$\u0010\r\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000e\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0016\u0010\u001d\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010,\"\u0004\b.\u0010/R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0016\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0016\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"¨\u0006W"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordExtraInfo;", "", "recordIndex", "", "timestamp", "", "error", "cleanTime", "cleanArea", "dustCollection", "", "taskType", "startType", "errArray", "", "mapName", "", LocalDBAbstractLightingEffect.VERSION, "resolution", "width", "height", "originCoor", "changeCoor", "vacCoor", "bitnum", "bitlist", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/BitList;", "pixLen", "pixLz4Length", "mapData", "(IJIIIZIILjava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/util/List;Ljava/util/List;ILcom/tplink/libtpnetwork/robotnetwork/datamodel/BitList;IILjava/lang/String;)V", "getBitlist", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/BitList;", "getBitnum", "()I", "getChangeCoor", "()Ljava/util/List;", "getCleanArea", "getCleanTime", "getDustCollection", "()Z", "getError", "getHeight", "getMapData", "()Ljava/lang/String;", "getMapName", "setMapName", "(Ljava/lang/String;)V", "getOriginCoor", "getPixLen", "getPixLz4Length", "getRecordIndex", "getResolution", "getStartType", "getTaskType", "getTimestamp", "()J", "getVacCoor", "getVersion", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CleanRecordExtraInfo {
    private final BitList bitlist;
    private final int bitnum;

    @c("charge_coor")
    private final List<Integer> changeCoor;

    @c(RobotCleanInfo.CLEAN_AREA)
    private final int cleanArea;

    @c(RobotCleanInfo.CLEAN_TIME)
    private final int cleanTime;

    @c("dust_collection")
    private final boolean dustCollection;

    @c("err_array")
    private List<? extends List<Integer>> errArray;
    private final int error;
    private final int height;

    @b(Base64TypeAdapter.class)
    @c("map_data")
    private final String mapData;

    @b(Base64TypeAdapter.class)
    @c("map_name")
    private String mapName;

    @c("origin_coor")
    private final List<Integer> originCoor;

    @c("pix_len")
    private final int pixLen;

    @c("pix_lz4len")
    private final int pixLz4Length;

    @c("record_index")
    private final int recordIndex;
    private final int resolution;

    @c("start_type")
    private final int startType;

    @c("task_type")
    private final int taskType;
    private final long timestamp;

    @c("vac_coor")
    private final List<Integer> vacCoor;
    private final String version;
    private final int width;

    public CleanRecordExtraInfo(int i11, long j11, int i12, int i13, int i14, boolean z11, int i15, int i16, List<? extends List<Integer>> list, String str, String str2, int i17, int i18, int i19, List<Integer> list2, List<Integer> list3, List<Integer> list4, int i21, BitList bitlist, int i22, int i23, String mapData) {
        j.h(bitlist, "bitlist");
        j.h(mapData, "mapData");
        this.recordIndex = i11;
        this.timestamp = j11;
        this.error = i12;
        this.cleanTime = i13;
        this.cleanArea = i14;
        this.dustCollection = z11;
        this.taskType = i15;
        this.startType = i16;
        this.errArray = list;
        this.mapName = str;
        this.version = str2;
        this.resolution = i17;
        this.width = i18;
        this.height = i19;
        this.originCoor = list2;
        this.changeCoor = list3;
        this.vacCoor = list4;
        this.bitnum = i21;
        this.bitlist = bitlist;
        this.pixLen = i22;
        this.pixLz4Length = i23;
        this.mapData = mapData;
    }

    private final List<List<Integer>> component9() {
        return this.errArray;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecordIndex() {
        return this.recordIndex;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMapName() {
        return this.mapName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getResolution() {
        return this.resolution;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final List<Integer> component15() {
        return this.originCoor;
    }

    public final List<Integer> component16() {
        return this.changeCoor;
    }

    public final List<Integer> component17() {
        return this.vacCoor;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getBitnum() {
        return this.bitnum;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final BitList getBitlist() {
        return this.bitlist;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getPixLen() {
        return this.pixLen;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getPixLz4Length() {
        return this.pixLz4Length;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getMapData() {
        return this.mapData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCleanTime() {
        return this.cleanTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCleanArea() {
        return this.cleanArea;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getDustCollection() {
        return this.dustCollection;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStartType() {
        return this.startType;
    }

    public final CleanRecordExtraInfo copy(int recordIndex, long timestamp, int error, int cleanTime, int cleanArea, boolean dustCollection, int taskType, int startType, List<? extends List<Integer>> errArray, String mapName, String version, int resolution, int width, int height, List<Integer> originCoor, List<Integer> changeCoor, List<Integer> vacCoor, int bitnum, BitList bitlist, int pixLen, int pixLz4Length, String mapData) {
        j.h(bitlist, "bitlist");
        j.h(mapData, "mapData");
        return new CleanRecordExtraInfo(recordIndex, timestamp, error, cleanTime, cleanArea, dustCollection, taskType, startType, errArray, mapName, version, resolution, width, height, originCoor, changeCoor, vacCoor, bitnum, bitlist, pixLen, pixLz4Length, mapData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanRecordExtraInfo)) {
            return false;
        }
        CleanRecordExtraInfo cleanRecordExtraInfo = (CleanRecordExtraInfo) other;
        return this.recordIndex == cleanRecordExtraInfo.recordIndex && this.timestamp == cleanRecordExtraInfo.timestamp && this.error == cleanRecordExtraInfo.error && this.cleanTime == cleanRecordExtraInfo.cleanTime && this.cleanArea == cleanRecordExtraInfo.cleanArea && this.dustCollection == cleanRecordExtraInfo.dustCollection && this.taskType == cleanRecordExtraInfo.taskType && this.startType == cleanRecordExtraInfo.startType && j.c(this.errArray, cleanRecordExtraInfo.errArray) && j.c(this.mapName, cleanRecordExtraInfo.mapName) && j.c(this.version, cleanRecordExtraInfo.version) && this.resolution == cleanRecordExtraInfo.resolution && this.width == cleanRecordExtraInfo.width && this.height == cleanRecordExtraInfo.height && j.c(this.originCoor, cleanRecordExtraInfo.originCoor) && j.c(this.changeCoor, cleanRecordExtraInfo.changeCoor) && j.c(this.vacCoor, cleanRecordExtraInfo.vacCoor) && this.bitnum == cleanRecordExtraInfo.bitnum && j.c(this.bitlist, cleanRecordExtraInfo.bitlist) && this.pixLen == cleanRecordExtraInfo.pixLen && this.pixLz4Length == cleanRecordExtraInfo.pixLz4Length && j.c(this.mapData, cleanRecordExtraInfo.mapData);
    }

    public final BitList getBitlist() {
        return this.bitlist;
    }

    public final int getBitnum() {
        return this.bitnum;
    }

    public final List<Integer> getChangeCoor() {
        return this.changeCoor;
    }

    public final int getCleanArea() {
        return this.cleanArea;
    }

    public final int getCleanTime() {
        return this.cleanTime;
    }

    public final boolean getDustCollection() {
        return this.dustCollection;
    }

    public final int getError() {
        return this.error;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getMapData() {
        return this.mapData;
    }

    public final String getMapName() {
        return this.mapName;
    }

    public final List<Integer> getOriginCoor() {
        return this.originCoor;
    }

    public final int getPixLen() {
        return this.pixLen;
    }

    public final int getPixLz4Length() {
        return this.pixLz4Length;
    }

    public final int getRecordIndex() {
        return this.recordIndex;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final int getStartType() {
        return this.startType;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final List<Integer> getVacCoor() {
        return this.vacCoor;
    }

    public final String getVersion() {
        return this.version;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.recordIndex) * 31) + Long.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.error)) * 31) + Integer.hashCode(this.cleanTime)) * 31) + Integer.hashCode(this.cleanArea)) * 31;
        boolean z11 = this.dustCollection;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int iHashCode2 = (((((iHashCode + r12) * 31) + Integer.hashCode(this.taskType)) * 31) + Integer.hashCode(this.startType)) * 31;
        List<? extends List<Integer>> list = this.errArray;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.mapName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.version;
        int iHashCode5 = (((((((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.resolution)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        List<Integer> list2 = this.originCoor;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.changeCoor;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.vacCoor;
        return ((((((((((iHashCode7 + (list4 != null ? list4.hashCode() : 0)) * 31) + Integer.hashCode(this.bitnum)) * 31) + this.bitlist.hashCode()) * 31) + Integer.hashCode(this.pixLen)) * 31) + Integer.hashCode(this.pixLz4Length)) * 31) + this.mapData.hashCode();
    }

    public final void setMapName(String str) {
        this.mapName = str;
    }

    public String toString() {
        return "CleanRecordExtraInfo(recordIndex=" + this.recordIndex + ", timestamp=" + this.timestamp + ", error=" + this.error + ", cleanTime=" + this.cleanTime + ", cleanArea=" + this.cleanArea + ", dustCollection=" + this.dustCollection + ", taskType=" + this.taskType + ", startType=" + this.startType + ", errArray=" + this.errArray + ", mapName=" + this.mapName + ", version=" + this.version + ", resolution=" + this.resolution + ", width=" + this.width + ", height=" + this.height + ", originCoor=" + this.originCoor + ", changeCoor=" + this.changeCoor + ", vacCoor=" + this.vacCoor + ", bitnum=" + this.bitnum + ", bitlist=" + this.bitlist + ", pixLen=" + this.pixLen + ", pixLz4Length=" + this.pixLz4Length + ", mapData=" + this.mapData + ')';
    }

    public /* synthetic */ CleanRecordExtraInfo(int i11, long j11, int i12, int i13, int i14, boolean z11, int i15, int i16, List list, String str, String str2, int i17, int i18, int i19, List list2, List list3, List list4, int i21, BitList bitList, int i22, int i23, String str3, int i24, f fVar) {
        this(i11, j11, i12, i13, i14, z11, i15, i16, (i24 & 256) != 0 ? null : list, str, str2, i17, i18, i19, list2, list3, list4, i21, bitList, i22, i23, str3);
    }
}
