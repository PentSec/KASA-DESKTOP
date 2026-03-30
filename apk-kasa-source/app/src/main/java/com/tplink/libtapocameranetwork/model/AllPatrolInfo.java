package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002BU\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\nJ\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003Jc\u0010\u001c\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R&\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000e¨\u0006#"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AllPatrolInfo;", "", "()V", FirebaseAnalytics.Param.INDEX, "", "", "id", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, AppMeasurementSdk.ConditionalUserProperty.NAME, "wait_time", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEnabled", "()Ljava/util/List;", "setEnabled", "(Ljava/util/List;)V", "getId", "setId", "getIndex", "setIndex", "getName", "setName", "getWait_time", "setWait_time", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AllPatrolInfo {

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private List<String> enabled;

    @z3.c("id")
    private List<String> id;

    @z3.c(FirebaseAnalytics.Param.INDEX)
    private List<String> index;

    @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private List<String> name;

    @z3.c("wait_time")
    private List<String> wait_time;

    public AllPatrolInfo(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        this.index = list;
        this.id = list2;
        this.enabled = list3;
        this.name = list4;
        this.wait_time = list5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AllPatrolInfo copy$default(AllPatrolInfo allPatrolInfo, List list, List list2, List list3, List list4, List list5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = allPatrolInfo.index;
        }
        if ((i11 & 2) != 0) {
            list2 = allPatrolInfo.id;
        }
        List list6 = list2;
        if ((i11 & 4) != 0) {
            list3 = allPatrolInfo.enabled;
        }
        List list7 = list3;
        if ((i11 & 8) != 0) {
            list4 = allPatrolInfo.name;
        }
        List list8 = list4;
        if ((i11 & 16) != 0) {
            list5 = allPatrolInfo.wait_time;
        }
        return allPatrolInfo.copy(list, list6, list7, list8, list5);
    }

    public final List<String> component1() {
        return this.index;
    }

    public final List<String> component2() {
        return this.id;
    }

    public final List<String> component3() {
        return this.enabled;
    }

    public final List<String> component4() {
        return this.name;
    }

    public final List<String> component5() {
        return this.wait_time;
    }

    public final AllPatrolInfo copy(List<String> index, List<String> id2, List<String> enabled, List<String> name, List<String> wait_time) {
        return new AllPatrolInfo(index, id2, enabled, name, wait_time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllPatrolInfo)) {
            return false;
        }
        AllPatrolInfo allPatrolInfo = (AllPatrolInfo) other;
        return j.c(this.index, allPatrolInfo.index) && j.c(this.id, allPatrolInfo.id) && j.c(this.enabled, allPatrolInfo.enabled) && j.c(this.name, allPatrolInfo.name) && j.c(this.wait_time, allPatrolInfo.wait_time);
    }

    public final List<String> getEnabled() {
        return this.enabled;
    }

    public final List<String> getId() {
        return this.id;
    }

    public final List<String> getIndex() {
        return this.index;
    }

    public final List<String> getName() {
        return this.name;
    }

    public final List<String> getWait_time() {
        return this.wait_time;
    }

    public int hashCode() {
        List<String> list = this.index;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.id;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.enabled;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.name;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.wait_time;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    public final void setEnabled(List<String> list) {
        this.enabled = list;
    }

    public final void setId(List<String> list) {
        this.id = list;
    }

    public final void setIndex(List<String> list) {
        this.index = list;
    }

    public final void setName(List<String> list) {
        this.name = list;
    }

    public final void setWait_time(List<String> list) {
        this.wait_time = list;
    }

    public String toString() {
        return "AllPatrolInfo(index=" + this.index + ", id=" + this.id + ", enabled=" + this.enabled + ", name=" + this.name + ", wait_time=" + this.wait_time + ')';
    }

    public AllPatrolInfo() {
        this(null, null, null, null, null);
    }
}
