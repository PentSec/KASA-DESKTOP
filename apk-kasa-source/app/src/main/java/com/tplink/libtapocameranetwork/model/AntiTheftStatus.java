package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AntiTheftStatus;", "", "status", "", "(Ljava/lang/Integer;)V", "getStatus", "()Ljava/lang/Integer;", "setStatus", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/AntiTheftStatus;", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AntiTheftStatus {

    @z3.c("status")
    private Integer status;

    public AntiTheftStatus(Integer num) {
        this.status = num;
    }

    public static /* synthetic */ AntiTheftStatus copy$default(AntiTheftStatus antiTheftStatus, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = antiTheftStatus.status;
        }
        return antiTheftStatus.copy(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    public final AntiTheftStatus copy(Integer status) {
        return new AntiTheftStatus(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AntiTheftStatus) && j.c(this.status, ((AntiTheftStatus) other).status);
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public String toString() {
        return "AntiTheftStatus(status=" + this.status + ')';
    }
}
