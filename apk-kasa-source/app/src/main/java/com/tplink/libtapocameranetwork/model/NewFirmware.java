package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NewFirmware;", "", "fw_new_notify", "", "fw_update_type", "not_show", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFw_new_notify", "()Ljava/lang/String;", "getFw_update_type", "getNot_show", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class NewFirmware {
    private final String fw_new_notify;
    private final String fw_update_type;
    private final String not_show;

    public NewFirmware(String str, String str2, String str3) {
        this.fw_new_notify = str;
        this.fw_update_type = str2;
        this.not_show = str3;
    }

    public static /* synthetic */ NewFirmware copy$default(NewFirmware newFirmware, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = newFirmware.fw_new_notify;
        }
        if ((i11 & 2) != 0) {
            str2 = newFirmware.fw_update_type;
        }
        if ((i11 & 4) != 0) {
            str3 = newFirmware.not_show;
        }
        return newFirmware.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFw_new_notify() {
        return this.fw_new_notify;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFw_update_type() {
        return this.fw_update_type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNot_show() {
        return this.not_show;
    }

    public final NewFirmware copy(String fw_new_notify, String fw_update_type, String not_show) {
        return new NewFirmware(fw_new_notify, fw_update_type, not_show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewFirmware)) {
            return false;
        }
        NewFirmware newFirmware = (NewFirmware) other;
        return j.c(this.fw_new_notify, newFirmware.fw_new_notify) && j.c(this.fw_update_type, newFirmware.fw_update_type) && j.c(this.not_show, newFirmware.not_show);
    }

    public final String getFw_new_notify() {
        return this.fw_new_notify;
    }

    public final String getFw_update_type() {
        return this.fw_update_type;
    }

    public final String getNot_show() {
        return this.not_show;
    }

    public int hashCode() {
        String str = this.fw_new_notify;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fw_update_type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.not_show;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "NewFirmware(fw_new_notify=" + this.fw_new_notify + ", fw_update_type=" + this.fw_update_type + ", not_show=" + this.not_show + ')';
    }
}
