package com.tplink.libtapocameranetwork.model.camerahub;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/ScanChildDeviceList;", "", "scanStatus", "", "error", "", "errorMsg", "childDeviceList", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildBasicInfo;", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "getChildDeviceList", "()Ljava/util/List;", "getError", "()I", "getErrorMsg", "()Ljava/lang/String;", "getScanStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ScanChildDeviceList {

    @c("child_device_list")
    private final List<ChildBasicInfo> childDeviceList;
    private final int error;

    @c("error_msg")
    private final String errorMsg;

    @c("scan_status")
    private final String scanStatus;

    public ScanChildDeviceList(String scanStatus, int i11, String str, List<ChildBasicInfo> list) {
        j.h(scanStatus, "scanStatus");
        this.scanStatus = scanStatus;
        this.error = i11;
        this.errorMsg = str;
        this.childDeviceList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanChildDeviceList copy$default(ScanChildDeviceList scanChildDeviceList, String str, int i11, String str2, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = scanChildDeviceList.scanStatus;
        }
        if ((i12 & 2) != 0) {
            i11 = scanChildDeviceList.error;
        }
        if ((i12 & 4) != 0) {
            str2 = scanChildDeviceList.errorMsg;
        }
        if ((i12 & 8) != 0) {
            list = scanChildDeviceList.childDeviceList;
        }
        return scanChildDeviceList.copy(str, i11, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScanStatus() {
        return this.scanStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final List<ChildBasicInfo> component4() {
        return this.childDeviceList;
    }

    public final ScanChildDeviceList copy(String scanStatus, int error, String errorMsg, List<ChildBasicInfo> childDeviceList) {
        j.h(scanStatus, "scanStatus");
        return new ScanChildDeviceList(scanStatus, error, errorMsg, childDeviceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanChildDeviceList)) {
            return false;
        }
        ScanChildDeviceList scanChildDeviceList = (ScanChildDeviceList) other;
        return j.c(this.scanStatus, scanChildDeviceList.scanStatus) && this.error == scanChildDeviceList.error && j.c(this.errorMsg, scanChildDeviceList.errorMsg) && j.c(this.childDeviceList, scanChildDeviceList.childDeviceList);
    }

    public final List<ChildBasicInfo> getChildDeviceList() {
        return this.childDeviceList;
    }

    public final int getError() {
        return this.error;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getScanStatus() {
        return this.scanStatus;
    }

    public int hashCode() {
        int iHashCode = ((this.scanStatus.hashCode() * 31) + Integer.hashCode(this.error)) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<ChildBasicInfo> list = this.childDeviceList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ScanChildDeviceList(scanStatus=" + this.scanStatus + ", error=" + this.error + ", errorMsg=" + this.errorMsg + ", childDeviceList=" + this.childDeviceList + ')';
    }
}
