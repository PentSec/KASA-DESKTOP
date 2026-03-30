package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\"\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HubSirenPlayStatus;", "", "status", "", "remainingTime", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "ringType", "(Ljava/lang/String;Ljava/lang/String;)V", "timeLeft", "sirenType", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getSirenType", "()Ljava/lang/String;", "setSirenType", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getTimeLeft", "()Ljava/lang/Integer;", "setTimeLeft", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/HubSirenPlayStatus;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubSirenPlayStatus {

    @z3.c("siren_type")
    private String sirenType;

    @z3.c("status")
    private String status;

    @z3.c("time_left")
    private Integer timeLeft;

    public HubSirenPlayStatus(String str, Integer num, String str2) {
        this.status = str;
        this.timeLeft = num;
        this.sirenType = str2;
    }

    public static /* synthetic */ HubSirenPlayStatus copy$default(HubSirenPlayStatus hubSirenPlayStatus, String str, Integer num, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hubSirenPlayStatus.status;
        }
        if ((i11 & 2) != 0) {
            num = hubSirenPlayStatus.timeLeft;
        }
        if ((i11 & 4) != 0) {
            str2 = hubSirenPlayStatus.sirenType;
        }
        return hubSirenPlayStatus.copy(str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTimeLeft() {
        return this.timeLeft;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSirenType() {
        return this.sirenType;
    }

    public final HubSirenPlayStatus copy(String status, Integer timeLeft, String sirenType) {
        return new HubSirenPlayStatus(status, timeLeft, sirenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubSirenPlayStatus)) {
            return false;
        }
        HubSirenPlayStatus hubSirenPlayStatus = (HubSirenPlayStatus) other;
        return j.c(this.status, hubSirenPlayStatus.status) && j.c(this.timeLeft, hubSirenPlayStatus.timeLeft) && j.c(this.sirenType, hubSirenPlayStatus.sirenType);
    }

    public final String getSirenType() {
        return this.sirenType;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getTimeLeft() {
        return this.timeLeft;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.timeLeft;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.sirenType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setSirenType(String str) {
        this.sirenType = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTimeLeft(Integer num) {
        this.timeLeft = num;
    }

    public String toString() {
        return "HubSirenPlayStatus(status=" + this.status + ", timeLeft=" + this.timeLeft + ", sirenType=" + this.sirenType + ')';
    }

    public HubSirenPlayStatus(String str, Integer num) {
        this(str, num, null);
    }

    public HubSirenPlayStatus(String str, String str2) {
        this(str, null, str2);
    }
}
