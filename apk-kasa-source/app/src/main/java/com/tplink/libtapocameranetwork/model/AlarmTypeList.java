package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmTypeList;", "", "alertTypeList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getAlertTypeList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmTypeList {

    @z3.c("alert_type_list")
    private final ArrayList<String> alertTypeList;

    public AlarmTypeList(ArrayList<String> alertTypeList) {
        j.h(alertTypeList, "alertTypeList");
        this.alertTypeList = alertTypeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlarmTypeList copy$default(AlarmTypeList alarmTypeList, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = alarmTypeList.alertTypeList;
        }
        return alarmTypeList.copy(arrayList);
    }

    public final ArrayList<String> component1() {
        return this.alertTypeList;
    }

    public final AlarmTypeList copy(ArrayList<String> alertTypeList) {
        j.h(alertTypeList, "alertTypeList");
        return new AlarmTypeList(alertTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AlarmTypeList) && j.c(this.alertTypeList, ((AlarmTypeList) other).alertTypeList);
    }

    public final ArrayList<String> getAlertTypeList() {
        return this.alertTypeList;
    }

    public int hashCode() {
        return this.alertTypeList.hashCode();
    }

    public String toString() {
        return "AlarmTypeList(alertTypeList=" + this.alertTypeList + ')';
    }
}
