package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmEventTypeInfo;", "", "alarmTypeList", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/AlarmType;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getAlarmTypeList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmEventTypeInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("msg_alarm_type")
    private final ArrayList<AlarmType> alarmTypeList;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmEventTypeInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/AlarmEventTypeInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<AlarmEventTypeInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ AlarmEventTypeInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public AlarmEventTypeInfo fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_ALERT_EVENT_TYPE.getValue())) {
                return (AlarmEventTypeInfo) Model.typeCast(response.getResult(), Module.MSG_ALARM, Section.MSG_ALARM_TYPE);
            }
            return null;
        }
    }

    public AlarmEventTypeInfo(ArrayList<AlarmType> alarmTypeList) {
        j.h(alarmTypeList, "alarmTypeList");
        this.alarmTypeList = alarmTypeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlarmEventTypeInfo copy$default(AlarmEventTypeInfo alarmEventTypeInfo, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = alarmEventTypeInfo.alarmTypeList;
        }
        return alarmEventTypeInfo.copy(arrayList);
    }

    public final ArrayList<AlarmType> component1() {
        return this.alarmTypeList;
    }

    public final AlarmEventTypeInfo copy(ArrayList<AlarmType> alarmTypeList) {
        j.h(alarmTypeList, "alarmTypeList");
        return new AlarmEventTypeInfo(alarmTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AlarmEventTypeInfo) && j.c(this.alarmTypeList, ((AlarmEventTypeInfo) other).alarmTypeList);
    }

    public final ArrayList<AlarmType> getAlarmTypeList() {
        return this.alarmTypeList;
    }

    public int hashCode() {
        return this.alarmTypeList.hashCode();
    }

    public String toString() {
        return "AlarmEventTypeInfo(alarmTypeList=" + this.alarmTypeList + ')';
    }
}
