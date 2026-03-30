package com.tplink.libtapocameranetwork.model;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.dns.DnsRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SetMsgAlarmInfo;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "alarmType", "alarmMode", "", "lightType", "soundAlarmEnabled", "lightAlarmEnabled", "alarmVolume", "alarmDuration", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlarmDuration", "()Ljava/lang/String;", "getAlarmMode", "()Ljava/util/List;", "getAlarmType", "getAlarmVolume", "getEnabled", "getLightAlarmEnabled", "getLightType", "getSoundAlarmEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SetMsgAlarmInfo {

    @z3.c("alarm_duration")
    private final String alarmDuration;

    @z3.c("alarm_mode")
    private final List<String> alarmMode;

    @z3.c("alarm_type")
    private final String alarmType;

    @z3.c("alarm_volume")
    private final String alarmVolume;

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private final String enabled;

    @z3.c("light_alarm_enabled")
    private final String lightAlarmEnabled;

    @z3.c("light_type")
    private final String lightType;

    @z3.c("sound_alarm_enabled")
    private final String soundAlarmEnabled;

    public SetMsgAlarmInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlarmType() {
        return this.alarmType;
    }

    public final List<String> component3() {
        return this.alarmMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLightType() {
        return this.lightType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSoundAlarmEnabled() {
        return this.soundAlarmEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLightAlarmEnabled() {
        return this.lightAlarmEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAlarmVolume() {
        return this.alarmVolume;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAlarmDuration() {
        return this.alarmDuration;
    }

    public final SetMsgAlarmInfo copy(String enabled, String alarmType, List<String> alarmMode, String lightType, String soundAlarmEnabled, String lightAlarmEnabled, String alarmVolume, String alarmDuration) {
        return new SetMsgAlarmInfo(enabled, alarmType, alarmMode, lightType, soundAlarmEnabled, lightAlarmEnabled, alarmVolume, alarmDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetMsgAlarmInfo)) {
            return false;
        }
        SetMsgAlarmInfo setMsgAlarmInfo = (SetMsgAlarmInfo) other;
        return j.c(this.enabled, setMsgAlarmInfo.enabled) && j.c(this.alarmType, setMsgAlarmInfo.alarmType) && j.c(this.alarmMode, setMsgAlarmInfo.alarmMode) && j.c(this.lightType, setMsgAlarmInfo.lightType) && j.c(this.soundAlarmEnabled, setMsgAlarmInfo.soundAlarmEnabled) && j.c(this.lightAlarmEnabled, setMsgAlarmInfo.lightAlarmEnabled) && j.c(this.alarmVolume, setMsgAlarmInfo.alarmVolume) && j.c(this.alarmDuration, setMsgAlarmInfo.alarmDuration);
    }

    public final String getAlarmDuration() {
        return this.alarmDuration;
    }

    public final List<String> getAlarmMode() {
        return this.alarmMode;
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

    public final String getLightAlarmEnabled() {
        return this.lightAlarmEnabled;
    }

    public final String getLightType() {
        return this.lightType;
    }

    public final String getSoundAlarmEnabled() {
        return this.soundAlarmEnabled;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.alarmType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.alarmMode;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.lightType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.soundAlarmEnabled;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lightAlarmEnabled;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.alarmVolume;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.alarmDuration;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "SetMsgAlarmInfo(enabled=" + this.enabled + ", alarmType=" + this.alarmType + ", alarmMode=" + this.alarmMode + ", lightType=" + this.lightType + ", soundAlarmEnabled=" + this.soundAlarmEnabled + ", lightAlarmEnabled=" + this.lightAlarmEnabled + ", alarmVolume=" + this.alarmVolume + ", alarmDuration=" + this.alarmDuration + ')';
    }

    public SetMsgAlarmInfo(String str) {
        this(str, null, null, null, null, null, null, null, DnsRecord.CLASS_NONE, null);
    }

    public SetMsgAlarmInfo(String str, String str2) {
        this(str, str2, null, null, null, null, null, null, 252, null);
    }

    public SetMsgAlarmInfo(String str, String str2, List<String> list) {
        this(str, str2, list, null, null, null, null, null, 248, null);
    }

    public SetMsgAlarmInfo(String str, String str2, List<String> list, String str3) {
        this(str, str2, list, str3, null, null, null, null, 240, null);
    }

    public SetMsgAlarmInfo(String str, String str2, List<String> list, String str3, String str4) {
        this(str, str2, list, str3, str4, null, null, null, BR.visible, null);
    }

    public SetMsgAlarmInfo(String str, String str2, List<String> list, String str3, String str4, String str5) {
        this(str, str2, list, str3, str4, str5, null, null, BR.speedTagValue, null);
    }

    public SetMsgAlarmInfo(String str, String str2, List<String> list, String str3, String str4, String str5, String str6) {
        this(str, str2, list, str3, str4, str5, str6, null, 128, null);
    }

    public SetMsgAlarmInfo(String str, String str2, List<String> list, String str3, String str4, String str5, String str6, String str7) {
        this.enabled = str;
        this.alarmType = str2;
        this.alarmMode = list;
        this.lightType = str3;
        this.soundAlarmEnabled = str4;
        this.lightAlarmEnabled = str5;
        this.alarmVolume = str6;
        this.alarmDuration = str7;
    }

    public /* synthetic */ SetMsgAlarmInfo(String str, String str2, List list, String str3, String str4, String str5, String str6, String str7, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) == 0 ? str7 : null);
    }
}
