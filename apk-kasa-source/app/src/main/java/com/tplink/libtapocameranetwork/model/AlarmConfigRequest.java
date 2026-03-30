package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmConfigRequest;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "", "table", "(Ljava/util/List;Ljava/util/List;)V", "getName", "()Ljava/util/List;", "getTable", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmConfigRequest {
    private final List<String> name;
    private final List<String> table;

    public AlarmConfigRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlarmConfigRequest copy$default(AlarmConfigRequest alarmConfigRequest, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = alarmConfigRequest.name;
        }
        if ((i11 & 2) != 0) {
            list2 = alarmConfigRequest.table;
        }
        return alarmConfigRequest.copy(list, list2);
    }

    public final List<String> component1() {
        return this.name;
    }

    public final List<String> component2() {
        return this.table;
    }

    public final AlarmConfigRequest copy(List<String> name, List<String> table) {
        j.h(name, "name");
        j.h(table, "table");
        return new AlarmConfigRequest(name, table);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlarmConfigRequest)) {
            return false;
        }
        AlarmConfigRequest alarmConfigRequest = (AlarmConfigRequest) other;
        return j.c(this.name, alarmConfigRequest.name) && j.c(this.table, alarmConfigRequest.table);
    }

    public final List<String> getName() {
        return this.name;
    }

    public final List<String> getTable() {
        return this.table;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.table.hashCode();
    }

    public String toString() {
        return "AlarmConfigRequest(name=" + this.name + ", table=" + this.table + ')';
    }

    public AlarmConfigRequest(List<String> name, List<String> table) {
        j.h(name, "name");
        j.h(table, "table");
        this.name = name;
        this.table = table;
    }

    public /* synthetic */ AlarmConfigRequest(List list, List list2, int i11, f fVar) {
        this((i11 & 1) != 0 ? r.l("chn1_msg_alarm_info", "capability") : list, (i11 & 2) != 0 ? q.d(UriStreamType.USR_DEF_AUDIO) : list2);
    }
}
