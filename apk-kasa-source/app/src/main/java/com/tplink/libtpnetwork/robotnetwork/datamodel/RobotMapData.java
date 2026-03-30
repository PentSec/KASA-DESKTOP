package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u001bJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\nHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0011\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u008e\u0002\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u00162\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\u0003HÖ\u0001J\t\u0010O\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b(\u0010&R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b)\u0010&R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b*\u0010&R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 ¨\u0006P"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "", "mapId", "", "resolution", "resolutionUnit", "", "width", "height", "realOriginPos", "", "chargePos", "realChargePos", "vacPos", "realVacPos", "valueList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "pixLength", "pixLz4Length", "mapData", "pointStart", "roomFlag", "", "pathId", "areaList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "mapHash", "(IILjava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;)V", "getAreaList", "()Ljava/util/List;", "getChargePos", "getHeight", "()I", "getMapData", "()Ljava/lang/String;", "getMapHash", "getMapId", "getPathId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPixLength", "getPixLz4Length", "getPointStart", "getRealChargePos", "getRealOriginPos", "getRealVacPos", "getResolution", "getResolutionUnit", "getRoomFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVacPos", "getValueList", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILjava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMapData {

    @c("area_list")
    private final List<RobotAreaData> areaList;

    @c("charge_coor")
    private final List<Integer> chargePos;
    private final int height;

    @c("map_data")
    private final String mapData;

    @c("map_hash")
    private final String mapHash;

    @c("map_id")
    private final int mapId;

    @c("path_id")
    private final Integer pathId;

    @c("pix_len")
    private final Integer pixLength;

    @c("pix_lz4len")
    private final Integer pixLz4Length;

    @c("point_start")
    private final Integer pointStart;

    @c("real_charge_coor")
    private final List<Integer> realChargePos;

    @c("real_origin_coor")
    private final List<Integer> realOriginPos;

    @c("real_vac_coor")
    private final List<Integer> realVacPos;
    private final int resolution;

    @c("resolution_unit")
    private final String resolutionUnit;

    @c("auto_area_flag")
    private final Boolean roomFlag;

    @c("vac_coor")
    private final List<Integer> vacPos;

    @c("bit_list")
    private final RobotMapDataValue valueList;
    private final int width;

    public RobotMapData(int i11, int i12, String str, int i13, int i14, List<Integer> list, List<Integer> list2, List<Integer> list3, List<Integer> list4, List<Integer> list5, RobotMapDataValue robotMapDataValue, Integer num, Integer num2, String str2, Integer num3, Boolean bool, Integer num4, List<RobotAreaData> list6, String str3) {
        this.mapId = i11;
        this.resolution = i12;
        this.resolutionUnit = str;
        this.width = i13;
        this.height = i14;
        this.realOriginPos = list;
        this.chargePos = list2;
        this.realChargePos = list3;
        this.vacPos = list4;
        this.realVacPos = list5;
        this.valueList = robotMapDataValue;
        this.pixLength = num;
        this.pixLz4Length = num2;
        this.mapData = str2;
        this.pointStart = num3;
        this.roomFlag = bool;
        this.pathId = num4;
        this.areaList = list6;
        this.mapHash = str3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    public final List<Integer> component10() {
        return this.realVacPos;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final RobotMapDataValue getValueList() {
        return this.valueList;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getPixLength() {
        return this.pixLength;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getPixLz4Length() {
        return this.pixLz4Length;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMapData() {
        return this.mapData;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getPointStart() {
        return this.pointStart;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getRoomFlag() {
        return this.roomFlag;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getPathId() {
        return this.pathId;
    }

    public final List<RobotAreaData> component18() {
        return this.areaList;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getMapHash() {
        return this.mapHash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getResolution() {
        return this.resolution;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResolutionUnit() {
        return this.resolutionUnit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final List<Integer> component6() {
        return this.realOriginPos;
    }

    public final List<Integer> component7() {
        return this.chargePos;
    }

    public final List<Integer> component8() {
        return this.realChargePos;
    }

    public final List<Integer> component9() {
        return this.vacPos;
    }

    public final RobotMapData copy(int mapId, int resolution, String resolutionUnit, int width, int height, List<Integer> realOriginPos, List<Integer> chargePos, List<Integer> realChargePos, List<Integer> vacPos, List<Integer> realVacPos, RobotMapDataValue valueList, Integer pixLength, Integer pixLz4Length, String mapData, Integer pointStart, Boolean roomFlag, Integer pathId, List<RobotAreaData> areaList, String mapHash) {
        return new RobotMapData(mapId, resolution, resolutionUnit, width, height, realOriginPos, chargePos, realChargePos, vacPos, realVacPos, valueList, pixLength, pixLz4Length, mapData, pointStart, roomFlag, pathId, areaList, mapHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapData)) {
            return false;
        }
        RobotMapData robotMapData = (RobotMapData) other;
        return this.mapId == robotMapData.mapId && this.resolution == robotMapData.resolution && j.c(this.resolutionUnit, robotMapData.resolutionUnit) && this.width == robotMapData.width && this.height == robotMapData.height && j.c(this.realOriginPos, robotMapData.realOriginPos) && j.c(this.chargePos, robotMapData.chargePos) && j.c(this.realChargePos, robotMapData.realChargePos) && j.c(this.vacPos, robotMapData.vacPos) && j.c(this.realVacPos, robotMapData.realVacPos) && j.c(this.valueList, robotMapData.valueList) && j.c(this.pixLength, robotMapData.pixLength) && j.c(this.pixLz4Length, robotMapData.pixLz4Length) && j.c(this.mapData, robotMapData.mapData) && j.c(this.pointStart, robotMapData.pointStart) && j.c(this.roomFlag, robotMapData.roomFlag) && j.c(this.pathId, robotMapData.pathId) && j.c(this.areaList, robotMapData.areaList) && j.c(this.mapHash, robotMapData.mapHash);
    }

    public final List<RobotAreaData> getAreaList() {
        return this.areaList;
    }

    public final List<Integer> getChargePos() {
        return this.chargePos;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getMapData() {
        return this.mapData;
    }

    public final String getMapHash() {
        return this.mapHash;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final Integer getPathId() {
        return this.pathId;
    }

    public final Integer getPixLength() {
        return this.pixLength;
    }

    public final Integer getPixLz4Length() {
        return this.pixLz4Length;
    }

    public final Integer getPointStart() {
        return this.pointStart;
    }

    public final List<Integer> getRealChargePos() {
        return this.realChargePos;
    }

    public final List<Integer> getRealOriginPos() {
        return this.realOriginPos;
    }

    public final List<Integer> getRealVacPos() {
        return this.realVacPos;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getResolutionUnit() {
        return this.resolutionUnit;
    }

    public final Boolean getRoomFlag() {
        return this.roomFlag;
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

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.mapId) * 31) + Integer.hashCode(this.resolution)) * 31;
        String str = this.resolutionUnit;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        List<Integer> list = this.realOriginPos;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.chargePos;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.realChargePos;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.vacPos;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Integer> list5 = this.realVacPos;
        int iHashCode7 = (iHashCode6 + (list5 == null ? 0 : list5.hashCode())) * 31;
        RobotMapDataValue robotMapDataValue = this.valueList;
        int iHashCode8 = (iHashCode7 + (robotMapDataValue == null ? 0 : robotMapDataValue.hashCode())) * 31;
        Integer num = this.pixLength;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pixLz4Length;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.mapData;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.pointStart;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.roomFlag;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num4 = this.pathId;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<RobotAreaData> list6 = this.areaList;
        int iHashCode15 = (iHashCode14 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str3 = this.mapHash;
        return iHashCode15 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RobotMapData(mapId=" + this.mapId + ", resolution=" + this.resolution + ", resolutionUnit=" + this.resolutionUnit + ", width=" + this.width + ", height=" + this.height + ", realOriginPos=" + this.realOriginPos + ", chargePos=" + this.chargePos + ", realChargePos=" + this.realChargePos + ", vacPos=" + this.vacPos + ", realVacPos=" + this.realVacPos + ", valueList=" + this.valueList + ", pixLength=" + this.pixLength + ", pixLz4Length=" + this.pixLz4Length + ", mapData=" + this.mapData + ", pointStart=" + this.pointStart + ", roomFlag=" + this.roomFlag + ", pathId=" + this.pathId + ", areaList=" + this.areaList + ", mapHash=" + this.mapHash + ')';
    }

    public /* synthetic */ RobotMapData(int i11, int i12, String str, int i13, int i14, List list, List list2, List list3, List list4, List list5, RobotMapDataValue robotMapDataValue, Integer num, Integer num2, String str2, Integer num3, Boolean bool, Integer num4, List list6, String str3, int i15, f fVar) {
        this(i11, i12, str, i13, i14, list, list2, list3, list4, list5, robotMapDataValue, num, num2, str2, num3, (i15 & 32768) != 0 ? Boolean.FALSE : bool, (i15 & 65536) != 0 ? null : num4, list6, (i15 & 262144) != 0 ? null : str3);
    }
}
