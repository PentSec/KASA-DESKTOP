package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bBG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmInfo;", "", "alarmType", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "lightType", "modes", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "alarmVolume", "alarmDuration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAlarmDuration", "()Ljava/lang/String;", "setAlarmDuration", "(Ljava/lang/String;)V", "getAlarmType", "getAlarmVolume", "setAlarmVolume", "getEnabled", "getLightType", "getModes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("alarm_duration")
    private String alarmDuration;

    @z3.c("alarm_type")
    private final String alarmType;

    @z3.c("alarm_volume")
    private String alarmVolume;
    private final String enabled;

    @z3.c("light_type")
    private final String lightType;

    @z3.c("alarm_mode")
    private final List<String> modes;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/AlarmInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<AlarmInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ AlarmInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public AlarmInfo fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            Chn1MsgAlarmInfo chn1MsgAlarmInfo = (Chn1MsgAlarmInfo) Model.typeCast(response.getResult(), Module.MSG_ALARM, Section.MSG_ALARM_INFO);
            return new AlarmInfo(chn1MsgAlarmInfo != null ? chn1MsgAlarmInfo.getAlarmType() : null, chn1MsgAlarmInfo != null ? chn1MsgAlarmInfo.getEnabled() : null, chn1MsgAlarmInfo != null ? chn1MsgAlarmInfo.getLightType() : null, chn1MsgAlarmInfo != null ? chn1MsgAlarmInfo.getAlarmMode() : null, chn1MsgAlarmInfo != null ? chn1MsgAlarmInfo.getAlarmVolume() : null, chn1MsgAlarmInfo != null ? chn1MsgAlarmInfo.getAlarmDuration() : null);
        }
    }

    public AlarmInfo(String str, String str2, String str3, List<String> list, String str4, String str5) {
        this.alarmType = str;
        this.enabled = str2;
        this.lightType = str3;
        this.modes = list;
        this.alarmVolume = str4;
        this.alarmDuration = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlarmInfo copy$default(AlarmInfo alarmInfo, String str, String str2, String str3, List list, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = alarmInfo.alarmType;
        }
        if ((i11 & 2) != 0) {
            str2 = alarmInfo.enabled;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = alarmInfo.lightType;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            list = alarmInfo.modes;
        }
        List list2 = list;
        if ((i11 & 16) != 0) {
            str4 = alarmInfo.alarmVolume;
        }
        String str8 = str4;
        if ((i11 & 32) != 0) {
            str5 = alarmInfo.alarmDuration;
        }
        return alarmInfo.copy(str, str6, str7, list2, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlarmType() {
        return this.alarmType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLightType() {
        return this.lightType;
    }

    public final List<String> component4() {
        return this.modes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAlarmVolume() {
        return this.alarmVolume;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAlarmDuration() {
        return this.alarmDuration;
    }

    public final AlarmInfo copy(String alarmType, String enabled, String lightType, List<String> modes, String alarmVolume, String alarmDuration) {
        return new AlarmInfo(alarmType, enabled, lightType, modes, alarmVolume, alarmDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlarmInfo)) {
            return false;
        }
        AlarmInfo alarmInfo = (AlarmInfo) other;
        return j.c(this.alarmType, alarmInfo.alarmType) && j.c(this.enabled, alarmInfo.enabled) && j.c(this.lightType, alarmInfo.lightType) && j.c(this.modes, alarmInfo.modes) && j.c(this.alarmVolume, alarmInfo.alarmVolume) && j.c(this.alarmDuration, alarmInfo.alarmDuration);
    }

    public final String getAlarmDuration() {
        return this.alarmDuration;
    }

    public final String getAlarmType() {
        return this.alarmType;
    }

    public final String getAlarmVolume() {
        return this.alarmVolume;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getLightType() {
        return this.lightType;
    }

    public final List<String> getModes() {
        return this.modes;
    }

    public int hashCode() {
        String str = this.alarmType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enabled;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lightType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.modes;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.alarmVolume;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.alarmDuration;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setAlarmDuration(String str) {
        this.alarmDuration = str;
    }

    public final void setAlarmVolume(String str) {
        this.alarmVolume = str;
    }

    public String toString() {
        return "AlarmInfo(alarmType=" + this.alarmType + ", enabled=" + this.enabled + ", lightType=" + this.lightType + ", modes=" + this.modes + ", alarmVolume=" + this.alarmVolume + ", alarmDuration=" + this.alarmDuration + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlarmInfo(String alarmType, String enabled, String lightType, List<String> modes) {
        this(alarmType, enabled, lightType, modes, null, null);
        j.h(alarmType, "alarmType");
        j.h(enabled, "enabled");
        j.h(lightType, "lightType");
        j.h(modes, "modes");
    }
}
