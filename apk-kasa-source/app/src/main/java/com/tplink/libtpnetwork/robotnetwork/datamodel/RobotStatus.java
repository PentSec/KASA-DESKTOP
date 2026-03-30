package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J[\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotStatus;", "", "status", "", "errCodeList", "", "errIdList", "", "promptCodeList", "promptIdList", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getErrCodeList", "()Ljava/util/List;", "getErrIdList", "getPromptCodeList", "getPromptIdList", "getStatus", "()I", "setStatus", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotStatus {
    public static final String ERR_STATUS = "err_status";
    public static final String STATUS = "status";

    @c(ERR_STATUS)
    private final List<Integer> errCodeList;

    @c("errorCode_id")
    private final List<Long> errIdList;

    @c("prompt")
    private final List<Integer> promptCodeList;

    @c("promptCode_id")
    private final List<Long> promptIdList;

    @c("status")
    private int status;

    public RobotStatus(int i11, List<Integer> list, List<Long> list2, List<Integer> list3, List<Long> list4) {
        this.status = i11;
        this.errCodeList = list;
        this.errIdList = list2;
        this.promptCodeList = list3;
        this.promptIdList = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotStatus copy$default(RobotStatus robotStatus, int i11, List list, List list2, List list3, List list4, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotStatus.status;
        }
        if ((i12 & 2) != 0) {
            list = robotStatus.errCodeList;
        }
        List list5 = list;
        if ((i12 & 4) != 0) {
            list2 = robotStatus.errIdList;
        }
        List list6 = list2;
        if ((i12 & 8) != 0) {
            list3 = robotStatus.promptCodeList;
        }
        List list7 = list3;
        if ((i12 & 16) != 0) {
            list4 = robotStatus.promptIdList;
        }
        return robotStatus.copy(i11, list5, list6, list7, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final List<Integer> component2() {
        return this.errCodeList;
    }

    public final List<Long> component3() {
        return this.errIdList;
    }

    public final List<Integer> component4() {
        return this.promptCodeList;
    }

    public final List<Long> component5() {
        return this.promptIdList;
    }

    public final RobotStatus copy(int status, List<Integer> errCodeList, List<Long> errIdList, List<Integer> promptCodeList, List<Long> promptIdList) {
        return new RobotStatus(status, errCodeList, errIdList, promptCodeList, promptIdList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotStatus)) {
            return false;
        }
        RobotStatus robotStatus = (RobotStatus) other;
        return this.status == robotStatus.status && j.c(this.errCodeList, robotStatus.errCodeList) && j.c(this.errIdList, robotStatus.errIdList) && j.c(this.promptCodeList, robotStatus.promptCodeList) && j.c(this.promptIdList, robotStatus.promptIdList);
    }

    public final List<Integer> getErrCodeList() {
        return this.errCodeList;
    }

    public final List<Long> getErrIdList() {
        return this.errIdList;
    }

    public final List<Integer> getPromptCodeList() {
        return this.promptCodeList;
    }

    public final List<Long> getPromptIdList() {
        return this.promptIdList;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        List<Integer> list = this.errCodeList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.errIdList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.promptCodeList;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Long> list4 = this.promptIdList;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public String toString() {
        return "RobotStatus(status=" + this.status + ", errCodeList=" + this.errCodeList + ", errIdList=" + this.errIdList + ", promptCodeList=" + this.promptCodeList + ", promptIdList=" + this.promptIdList + ')';
    }
}
