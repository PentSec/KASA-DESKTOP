package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BindStatus;", "", "errorCode", "", "status", "owner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "getOwner", "getStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BindStatus {

    @z3.c("err_code")
    private final String errorCode;
    private final String owner;

    @z3.c("action_status")
    private final String status;

    public BindStatus(String str, String str2, String str3) {
        this.errorCode = str;
        this.status = str2;
        this.owner = str3;
    }

    public static /* synthetic */ BindStatus copy$default(BindStatus bindStatus, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bindStatus.errorCode;
        }
        if ((i11 & 2) != 0) {
            str2 = bindStatus.status;
        }
        if ((i11 & 4) != 0) {
            str3 = bindStatus.owner;
        }
        return bindStatus.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    public final BindStatus copy(String errorCode, String status, String owner) {
        return new BindStatus(errorCode, status, owner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindStatus)) {
            return false;
        }
        BindStatus bindStatus = (BindStatus) other;
        return j.c(this.errorCode, bindStatus.errorCode) && j.c(this.status, bindStatus.status) && j.c(this.owner, bindStatus.owner);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.errorCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.owner;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "BindStatus(errorCode=" + this.errorCode + ", status=" + this.status + ", owner=" + this.owner + ')';
    }
}
