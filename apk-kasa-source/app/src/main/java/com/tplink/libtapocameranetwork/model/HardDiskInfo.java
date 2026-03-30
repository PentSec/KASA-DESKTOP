package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001GB§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0015J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÒ\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0017R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0017¨\u0006H"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", "", "status", "", "detectStatus", "type", "totalSpace", "freeSpace", "totalVideoSpace", "freeVideoSpace", "totalPictureSpace", "freePictureSpace", "totalMessageSpace", "freeMessageSpace", "recordDuration", "recordFreeDuration", "recordStartTime", "percent", "", "diskName", "writeProtect", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;)V", "getDetectStatus", "()Ljava/lang/String;", "setDetectStatus", "(Ljava/lang/String;)V", "getDiskName", "getFreeMessageSpace", "getFreePictureSpace", "getFreeSpace", "getFreeVideoSpace", "setFreeVideoSpace", "getPercent", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRecordDuration", "getRecordFreeDuration", "getRecordStartTime", "getStatus", "setStatus", "getTotalMessageSpace", "getTotalPictureSpace", "getTotalSpace", "getTotalVideoSpace", "getType", "getWriteProtect", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HardDiskInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("detect_status")
    private String detectStatus;

    @z3.c("disk_name")
    private final String diskName;

    @z3.c("msg_push_free_space")
    private final String freeMessageSpace;

    @z3.c("picture_free_space")
    private final String freePictureSpace;

    @z3.c("free_space")
    private final String freeSpace;

    @z3.c("video_free_space")
    private String freeVideoSpace;
    private final Float percent;

    @z3.c("record_duration")
    private final String recordDuration;

    @z3.c("record_free_duration")
    private final String recordFreeDuration;

    @z3.c("record_start_time")
    private final String recordStartTime;
    private String status;

    @z3.c("msg_push_total_space")
    private final String totalMessageSpace;

    @z3.c("picture_total_space")
    private final String totalPictureSpace;

    @z3.c("total_space")
    private final String totalSpace;

    @z3.c("video_total_space")
    private final String totalVideoSpace;
    private final String type;

    @z3.c("write_protect")
    private final String writeProtect;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HardDiskInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<HardDiskInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ HardDiskInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public HardDiskInfo fromResponse(Response<Wrappers> response) {
            List list;
            j.h(response, "response");
            if (!j.c(response.getMethod(), Method.GET_LED_STATUS.getValue()) || (list = (List) Model.typeCast(response.getResult(), Module.HARD_DISK_MANAGE, Section.HARD_DISK_INFO)) == null) {
                return null;
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(s.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((HardDiskInfo) CollectionsKt___CollectionsKt.K(((Map) it.next()).values()));
            }
            return (HardDiskInfo) CollectionsKt___CollectionsKt.L(arrayList);
        }
    }

    public HardDiskInfo(String status, String str, String str2, String totalSpace, String str3, String totalVideoSpace, String freeVideoSpace, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Float f11, String str11, String str12) {
        j.h(status, "status");
        j.h(totalSpace, "totalSpace");
        j.h(totalVideoSpace, "totalVideoSpace");
        j.h(freeVideoSpace, "freeVideoSpace");
        this.status = status;
        this.detectStatus = str;
        this.type = str2;
        this.totalSpace = totalSpace;
        this.freeSpace = str3;
        this.totalVideoSpace = totalVideoSpace;
        this.freeVideoSpace = freeVideoSpace;
        this.totalPictureSpace = str4;
        this.freePictureSpace = str5;
        this.totalMessageSpace = str6;
        this.freeMessageSpace = str7;
        this.recordDuration = str8;
        this.recordFreeDuration = str9;
        this.recordStartTime = str10;
        this.percent = f11;
        this.diskName = str11;
        this.writeProtect = str12;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTotalMessageSpace() {
        return this.totalMessageSpace;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFreeMessageSpace() {
        return this.freeMessageSpace;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRecordDuration() {
        return this.recordDuration;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRecordFreeDuration() {
        return this.recordFreeDuration;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRecordStartTime() {
        return this.recordStartTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Float getPercent() {
        return this.percent;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getDiskName() {
        return this.diskName;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getWriteProtect() {
        return this.writeProtect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetectStatus() {
        return this.detectStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalSpace() {
        return this.totalSpace;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFreeSpace() {
        return this.freeSpace;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTotalVideoSpace() {
        return this.totalVideoSpace;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFreeVideoSpace() {
        return this.freeVideoSpace;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTotalPictureSpace() {
        return this.totalPictureSpace;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFreePictureSpace() {
        return this.freePictureSpace;
    }

    public final HardDiskInfo copy(String status, String detectStatus, String type, String totalSpace, String freeSpace, String totalVideoSpace, String freeVideoSpace, String totalPictureSpace, String freePictureSpace, String totalMessageSpace, String freeMessageSpace, String recordDuration, String recordFreeDuration, String recordStartTime, Float percent, String diskName, String writeProtect) {
        j.h(status, "status");
        j.h(totalSpace, "totalSpace");
        j.h(totalVideoSpace, "totalVideoSpace");
        j.h(freeVideoSpace, "freeVideoSpace");
        return new HardDiskInfo(status, detectStatus, type, totalSpace, freeSpace, totalVideoSpace, freeVideoSpace, totalPictureSpace, freePictureSpace, totalMessageSpace, freeMessageSpace, recordDuration, recordFreeDuration, recordStartTime, percent, diskName, writeProtect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HardDiskInfo)) {
            return false;
        }
        HardDiskInfo hardDiskInfo = (HardDiskInfo) other;
        return j.c(this.status, hardDiskInfo.status) && j.c(this.detectStatus, hardDiskInfo.detectStatus) && j.c(this.type, hardDiskInfo.type) && j.c(this.totalSpace, hardDiskInfo.totalSpace) && j.c(this.freeSpace, hardDiskInfo.freeSpace) && j.c(this.totalVideoSpace, hardDiskInfo.totalVideoSpace) && j.c(this.freeVideoSpace, hardDiskInfo.freeVideoSpace) && j.c(this.totalPictureSpace, hardDiskInfo.totalPictureSpace) && j.c(this.freePictureSpace, hardDiskInfo.freePictureSpace) && j.c(this.totalMessageSpace, hardDiskInfo.totalMessageSpace) && j.c(this.freeMessageSpace, hardDiskInfo.freeMessageSpace) && j.c(this.recordDuration, hardDiskInfo.recordDuration) && j.c(this.recordFreeDuration, hardDiskInfo.recordFreeDuration) && j.c(this.recordStartTime, hardDiskInfo.recordStartTime) && j.c(this.percent, hardDiskInfo.percent) && j.c(this.diskName, hardDiskInfo.diskName) && j.c(this.writeProtect, hardDiskInfo.writeProtect);
    }

    public final String getDetectStatus() {
        return this.detectStatus;
    }

    public final String getDiskName() {
        return this.diskName;
    }

    public final String getFreeMessageSpace() {
        return this.freeMessageSpace;
    }

    public final String getFreePictureSpace() {
        return this.freePictureSpace;
    }

    public final String getFreeSpace() {
        return this.freeSpace;
    }

    public final String getFreeVideoSpace() {
        return this.freeVideoSpace;
    }

    public final Float getPercent() {
        return this.percent;
    }

    public final String getRecordDuration() {
        return this.recordDuration;
    }

    public final String getRecordFreeDuration() {
        return this.recordFreeDuration;
    }

    public final String getRecordStartTime() {
        return this.recordStartTime;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTotalMessageSpace() {
        return this.totalMessageSpace;
    }

    public final String getTotalPictureSpace() {
        return this.totalPictureSpace;
    }

    public final String getTotalSpace() {
        return this.totalSpace;
    }

    public final String getTotalVideoSpace() {
        return this.totalVideoSpace;
    }

    public final String getType() {
        return this.type;
    }

    public final String getWriteProtect() {
        return this.writeProtect;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.detectStatus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.totalSpace.hashCode()) * 31;
        String str3 = this.freeSpace;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.totalVideoSpace.hashCode()) * 31) + this.freeVideoSpace.hashCode()) * 31;
        String str4 = this.totalPictureSpace;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.freePictureSpace;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.totalMessageSpace;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.freeMessageSpace;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.recordDuration;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.recordFreeDuration;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.recordStartTime;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Float f11 = this.percent;
        int iHashCode12 = (iHashCode11 + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str11 = this.diskName;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.writeProtect;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    public final void setDetectStatus(String str) {
        this.detectStatus = str;
    }

    public final void setFreeVideoSpace(String str) {
        j.h(str, "<set-?>");
        this.freeVideoSpace = str;
    }

    public final void setStatus(String str) {
        j.h(str, "<set-?>");
        this.status = str;
    }

    public String toString() {
        return "HardDiskInfo(status=" + this.status + ", detectStatus=" + this.detectStatus + ", type=" + this.type + ", totalSpace=" + this.totalSpace + ", freeSpace=" + this.freeSpace + ", totalVideoSpace=" + this.totalVideoSpace + ", freeVideoSpace=" + this.freeVideoSpace + ", totalPictureSpace=" + this.totalPictureSpace + ", freePictureSpace=" + this.freePictureSpace + ", totalMessageSpace=" + this.totalMessageSpace + ", freeMessageSpace=" + this.freeMessageSpace + ", recordDuration=" + this.recordDuration + ", recordFreeDuration=" + this.recordFreeDuration + ", recordStartTime=" + this.recordStartTime + ", percent=" + this.percent + ", diskName=" + this.diskName + ", writeProtect=" + this.writeProtect + ')';
    }
}
