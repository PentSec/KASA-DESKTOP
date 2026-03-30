package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bF\b\u0086\b\u0018\u00002\u00020\u0001B©\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0012\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000e¢\u0006\u0002\u0010%J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0012HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00106J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00106J\u000b\u0010[\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0011\u0010\\\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000eHÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\nHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003JÞ\u0002\u0010d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00122\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010eJ\u0013\u0010f\u001a\u00020\n2\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010h\u001a\u00020\u0003HÖ\u0001J\t\u0010i\u001a\u00020\u0012HÖ\u0001R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0016\u0010\u001f\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u001a\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\u001a\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00107\u001a\u0004\b8\u00106R\u0016\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0016\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010'R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00103R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010'R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)¨\u0006j"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordData;", "", "recordId", "", "timestamp", "", "error", "cleanTime", "cleanArea", "dustCollection", "", "taskType", "startType", "errPoints", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanErrorInfo;", "resolution", "resolutionUnit", "", "width", "height", "realOriginPos", "chargePos", "realchargePos", "vacPos", "realVacPos", "bitnum", "valueList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "pixLength", "pixLz4Length", "mapData", "pathLength", "pathLz4Length", "pathData", "areaList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "(IJIIIZIILjava/util/List;ILjava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getAreaList", "()Ljava/util/List;", "getBitnum", "()I", "getChargePos", "getCleanArea", "getCleanTime", "getDustCollection", "()Z", "getErrPoints", "getError", "getHeight", "getMapData", "()Ljava/lang/String;", "getPathData", "getPathLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPathLz4Length", "getPixLength", "getPixLz4Length", "getRealOriginPos", "getRealVacPos", "getRealchargePos", "getRecordId", "getResolution", "getResolutionUnit", "getStartType", "getTaskType", "getTimestamp", "()J", "getVacPos", "getValueList", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IJIIIZIILjava/util/List;ILjava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordData;", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CleanRecordData {

    @c("area_list")
    private final List<RobotAreaData> areaList;

    @c("bitnum")
    private final int bitnum;

    @c("charge_coor")
    private final List<Integer> chargePos;

    @c(RobotCleanInfo.CLEAN_AREA)
    private final int cleanArea;

    @c(RobotCleanInfo.CLEAN_TIME)
    private final int cleanTime;

    @c("dust_collection")
    private final boolean dustCollection;

    @c("err_array")
    private final List<CleanErrorInfo> errPoints;

    @c("error")
    private final int error;

    @c("height")
    private final int height;

    @c("map_data")
    private final String mapData;

    @c("pos_array")
    private final String pathData;

    @c("pos_len")
    private final Integer pathLength;

    @c("pos_lz4len")
    private final Integer pathLz4Length;

    @c("pix_len")
    private final int pixLength;

    @c("pix_lz4len")
    private final int pixLz4Length;

    @c("real_origin_coor")
    private final List<Integer> realOriginPos;

    @c("real_vac_coor")
    private final List<Integer> realVacPos;

    @c("real_charge_coor")
    private final List<Integer> realchargePos;

    @c("record_index")
    private final int recordId;

    @c("resolution")
    private final int resolution;

    @c("resolution_unit")
    private final String resolutionUnit;

    @c("start_type")
    private final int startType;

    @c("task_type")
    private final int taskType;

    @c("timestamp")
    private final long timestamp;

    @c("vac_coor")
    private final List<Integer> vacPos;

    @c("bit_list")
    private final RobotMapDataValue valueList;

    @c("width")
    private final int width;

    public CleanRecordData(int i11, long j11, int i12, int i13, int i14, boolean z11, int i15, int i16, List<CleanErrorInfo> list, int i17, String str, int i18, int i19, List<Integer> list2, List<Integer> list3, List<Integer> list4, List<Integer> list5, List<Integer> list6, int i21, RobotMapDataValue robotMapDataValue, int i22, int i23, String mapData, Integer num, Integer num2, String str2, List<RobotAreaData> list7) {
        j.h(mapData, "mapData");
        this.recordId = i11;
        this.timestamp = j11;
        this.error = i12;
        this.cleanTime = i13;
        this.cleanArea = i14;
        this.dustCollection = z11;
        this.taskType = i15;
        this.startType = i16;
        this.errPoints = list;
        this.resolution = i17;
        this.resolutionUnit = str;
        this.width = i18;
        this.height = i19;
        this.realOriginPos = list2;
        this.chargePos = list3;
        this.realchargePos = list4;
        this.vacPos = list5;
        this.realVacPos = list6;
        this.bitnum = i21;
        this.valueList = robotMapDataValue;
        this.pixLength = i22;
        this.pixLz4Length = i23;
        this.mapData = mapData;
        this.pathLength = num;
        this.pathLz4Length = num2;
        this.pathData = str2;
        this.areaList = list7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecordId() {
        return this.recordId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getResolution() {
        return this.resolution;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getResolutionUnit() {
        return this.resolutionUnit;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final List<Integer> component14() {
        return this.realOriginPos;
    }

    public final List<Integer> component15() {
        return this.chargePos;
    }

    public final List<Integer> component16() {
        return this.realchargePos;
    }

    public final List<Integer> component17() {
        return this.vacPos;
    }

    public final List<Integer> component18() {
        return this.realVacPos;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getBitnum() {
        return this.bitnum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final RobotMapDataValue getValueList() {
        return this.valueList;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getPixLength() {
        return this.pixLength;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getPixLz4Length() {
        return this.pixLz4Length;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getMapData() {
        return this.mapData;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getPathLength() {
        return this.pathLength;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getPathLz4Length() {
        return this.pathLz4Length;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getPathData() {
        return this.pathData;
    }

    public final List<RobotAreaData> component27() {
        return this.areaList;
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

    public final List<CleanErrorInfo> component9() {
        return this.errPoints;
    }

    public final CleanRecordData copy(int recordId, long timestamp, int error, int cleanTime, int cleanArea, boolean dustCollection, int taskType, int startType, List<CleanErrorInfo> errPoints, int resolution, String resolutionUnit, int width, int height, List<Integer> realOriginPos, List<Integer> chargePos, List<Integer> realchargePos, List<Integer> vacPos, List<Integer> realVacPos, int bitnum, RobotMapDataValue valueList, int pixLength, int pixLz4Length, String mapData, Integer pathLength, Integer pathLz4Length, String pathData, List<RobotAreaData> areaList) {
        j.h(mapData, "mapData");
        return new CleanRecordData(recordId, timestamp, error, cleanTime, cleanArea, dustCollection, taskType, startType, errPoints, resolution, resolutionUnit, width, height, realOriginPos, chargePos, realchargePos, vacPos, realVacPos, bitnum, valueList, pixLength, pixLz4Length, mapData, pathLength, pathLz4Length, pathData, areaList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanRecordData)) {
            return false;
        }
        CleanRecordData cleanRecordData = (CleanRecordData) other;
        return this.recordId == cleanRecordData.recordId && this.timestamp == cleanRecordData.timestamp && this.error == cleanRecordData.error && this.cleanTime == cleanRecordData.cleanTime && this.cleanArea == cleanRecordData.cleanArea && this.dustCollection == cleanRecordData.dustCollection && this.taskType == cleanRecordData.taskType && this.startType == cleanRecordData.startType && j.c(this.errPoints, cleanRecordData.errPoints) && this.resolution == cleanRecordData.resolution && j.c(this.resolutionUnit, cleanRecordData.resolutionUnit) && this.width == cleanRecordData.width && this.height == cleanRecordData.height && j.c(this.realOriginPos, cleanRecordData.realOriginPos) && j.c(this.chargePos, cleanRecordData.chargePos) && j.c(this.realchargePos, cleanRecordData.realchargePos) && j.c(this.vacPos, cleanRecordData.vacPos) && j.c(this.realVacPos, cleanRecordData.realVacPos) && this.bitnum == cleanRecordData.bitnum && j.c(this.valueList, cleanRecordData.valueList) && this.pixLength == cleanRecordData.pixLength && this.pixLz4Length == cleanRecordData.pixLz4Length && j.c(this.mapData, cleanRecordData.mapData) && j.c(this.pathLength, cleanRecordData.pathLength) && j.c(this.pathLz4Length, cleanRecordData.pathLz4Length) && j.c(this.pathData, cleanRecordData.pathData) && j.c(this.areaList, cleanRecordData.areaList);
    }

    public final List<RobotAreaData> getAreaList() {
        return this.areaList;
    }

    public final int getBitnum() {
        return this.bitnum;
    }

    public final List<Integer> getChargePos() {
        return this.chargePos;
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

    public final List<CleanErrorInfo> getErrPoints() {
        return this.errPoints;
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

    public final String getPathData() {
        return this.pathData;
    }

    public final Integer getPathLength() {
        return this.pathLength;
    }

    public final Integer getPathLz4Length() {
        return this.pathLz4Length;
    }

    public final int getPixLength() {
        return this.pixLength;
    }

    public final int getPixLz4Length() {
        return this.pixLz4Length;
    }

    public final List<Integer> getRealOriginPos() {
        return this.realOriginPos;
    }

    public final List<Integer> getRealVacPos() {
        return this.realVacPos;
    }

    public final List<Integer> getRealchargePos() {
        return this.realchargePos;
    }

    public final int getRecordId() {
        return this.recordId;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getResolutionUnit() {
        return this.resolutionUnit;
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

    public final List<Integer> getVacPos() {
        return this.vacPos;
    }

    public final RobotMapDataValue getValueList() {
        return this.valueList;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.recordId) * 31) + Long.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.error)) * 31) + Integer.hashCode(this.cleanTime)) * 31) + Integer.hashCode(this.cleanArea)) * 31;
        boolean z11 = this.dustCollection;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int iHashCode2 = (((((iHashCode + r12) * 31) + Integer.hashCode(this.taskType)) * 31) + Integer.hashCode(this.startType)) * 31;
        List<CleanErrorInfo> list = this.errPoints;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.resolution)) * 31;
        String str = this.resolutionUnit;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        List<Integer> list2 = this.realOriginPos;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.chargePos;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.realchargePos;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Integer> list5 = this.vacPos;
        int iHashCode8 = (iHashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<Integer> list6 = this.realVacPos;
        int iHashCode9 = (((iHashCode8 + (list6 == null ? 0 : list6.hashCode())) * 31) + Integer.hashCode(this.bitnum)) * 31;
        RobotMapDataValue robotMapDataValue = this.valueList;
        int iHashCode10 = (((((((iHashCode9 + (robotMapDataValue == null ? 0 : robotMapDataValue.hashCode())) * 31) + Integer.hashCode(this.pixLength)) * 31) + Integer.hashCode(this.pixLz4Length)) * 31) + this.mapData.hashCode()) * 31;
        Integer num = this.pathLength;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pathLz4Length;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.pathData;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<RobotAreaData> list7 = this.areaList;
        return iHashCode13 + (list7 != null ? list7.hashCode() : 0);
    }

    public String toString() {
        return "CleanRecordData(recordId=" + this.recordId + ", timestamp=" + this.timestamp + ", error=" + this.error + ", cleanTime=" + this.cleanTime + ", cleanArea=" + this.cleanArea + ", dustCollection=" + this.dustCollection + ", taskType=" + this.taskType + ", startType=" + this.startType + ", errPoints=" + this.errPoints + ", resolution=" + this.resolution + ", resolutionUnit=" + this.resolutionUnit + ", width=" + this.width + ", height=" + this.height + ", realOriginPos=" + this.realOriginPos + ", chargePos=" + this.chargePos + ", realchargePos=" + this.realchargePos + ", vacPos=" + this.vacPos + ", realVacPos=" + this.realVacPos + ", bitnum=" + this.bitnum + ", valueList=" + this.valueList + ", pixLength=" + this.pixLength + ", pixLz4Length=" + this.pixLz4Length + ", mapData=" + this.mapData + ", pathLength=" + this.pathLength + ", pathLz4Length=" + this.pathLz4Length + ", pathData=" + this.pathData + ", areaList=" + this.areaList + ')';
    }

    public /* synthetic */ CleanRecordData(int i11, long j11, int i12, int i13, int i14, boolean z11, int i15, int i16, List list, int i17, String str, int i18, int i19, List list2, List list3, List list4, List list5, List list6, int i21, RobotMapDataValue robotMapDataValue, int i22, int i23, String str2, Integer num, Integer num2, String str3, List list7, int i24, f fVar) {
        this(i11, j11, (i24 & 4) != 0 ? 0 : i12, i13, i14, (i24 & 32) != 0 ? true : z11, (i24 & 64) != 0 ? 1 : i15, (i24 & 128) != 0 ? 1 : i16, list, i17, str, i18, i19, list2, list3, list4, list5, list6, i21, robotMapDataValue, i22, i23, str2, num, num2, str3, (i24 & 67108864) != 0 ? null : list7);
    }
}
