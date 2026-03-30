package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bBM\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Ja\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012¨\u00062"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Chn1MsgAlarmInfo;", "", "alarmType", "", "modes", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "lightType", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "alarmMode", "lightAlarmEnabled", "soundAlarmEnabled", "alarmVolume", "alarmDuration", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlarmDuration", "()Ljava/lang/String;", "setAlarmDuration", "(Ljava/lang/String;)V", "getAlarmMode", "()Ljava/util/List;", "setAlarmMode", "(Ljava/util/List;)V", "getAlarmType", "setAlarmType", "getAlarmVolume", "setAlarmVolume", "getEnabled", "setEnabled", "getLightAlarmEnabled", "setLightAlarmEnabled", "getLightType", "setLightType", "getSoundAlarmEnabled", "setSoundAlarmEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Chn1MsgAlarmInfo {

    @z3.c("alarm_duration")
    private String alarmDuration;

    @z3.c("alarm_mode")
    private List<String> alarmMode;

    @z3.c("alarm_type")
    private String alarmType;

    @z3.c("alarm_volume")
    private String alarmVolume;
    private String enabled;

    @z3.c("light_alarm_enabled")
    private String lightAlarmEnabled;

    @z3.c("light_type")
    private String lightType;

    @z3.c("sound_alarm_enabled")
    private String soundAlarmEnabled;

    public Chn1MsgAlarmInfo(String enabled, List<String> list, String alarmType, String lightType, String lightAlarmEnabled, String soundAlarmEnabled, String alarmVolume, String alarmDuration) {
        j.h(enabled, "enabled");
        j.h(alarmType, "alarmType");
        j.h(lightType, "lightType");
        j.h(lightAlarmEnabled, "lightAlarmEnabled");
        j.h(soundAlarmEnabled, "soundAlarmEnabled");
        j.h(alarmVolume, "alarmVolume");
        j.h(alarmDuration, "alarmDuration");
        this.enabled = enabled;
        this.alarmMode = list;
        this.alarmType = alarmType;
        this.lightType = lightType;
        this.lightAlarmEnabled = lightAlarmEnabled;
        this.soundAlarmEnabled = soundAlarmEnabled;
        this.alarmVolume = alarmVolume;
        this.alarmDuration = alarmDuration;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final List<String> component2() {
        return this.alarmMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlarmType() {
        return this.alarmType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLightType() {
        return this.lightType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLightAlarmEnabled() {
        return this.lightAlarmEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSoundAlarmEnabled() {
        return this.soundAlarmEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAlarmVolume() {
        return this.alarmVolume;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAlarmDuration() {
        return this.alarmDuration;
    }

    public final Chn1MsgAlarmInfo copy(String enabled, List<String> alarmMode, String alarmType, String lightType, String lightAlarmEnabled, String soundAlarmEnabled, String alarmVolume, String alarmDuration) {
        j.h(enabled, "enabled");
        j.h(alarmType, "alarmType");
        j.h(lightType, "lightType");
        j.h(lightAlarmEnabled, "lightAlarmEnabled");
        j.h(soundAlarmEnabled, "soundAlarmEnabled");
        j.h(alarmVolume, "alarmVolume");
        j.h(alarmDuration, "alarmDuration");
        return new Chn1MsgAlarmInfo(enabled, alarmMode, alarmType, lightType, lightAlarmEnabled, soundAlarmEnabled, alarmVolume, alarmDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Chn1MsgAlarmInfo)) {
            return false;
        }
        Chn1MsgAlarmInfo chn1MsgAlarmInfo = (Chn1MsgAlarmInfo) other;
        return j.c(this.enabled, chn1MsgAlarmInfo.enabled) && j.c(this.alarmMode, chn1MsgAlarmInfo.alarmMode) && j.c(this.alarmType, chn1MsgAlarmInfo.alarmType) && j.c(this.lightType, chn1MsgAlarmInfo.lightType) && j.c(this.lightAlarmEnabled, chn1MsgAlarmInfo.lightAlarmEnabled) && j.c(this.soundAlarmEnabled, chn1MsgAlarmInfo.soundAlarmEnabled) && j.c(this.alarmVolume, chn1MsgAlarmInfo.alarmVolume) && j.c(this.alarmDuration, chn1MsgAlarmInfo.alarmDuration);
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
        int iHashCode = this.enabled.hashCode() * 31;
        List<String> list = this.alarmMode;
        return ((((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.alarmType.hashCode()) * 31) + this.lightType.hashCode()) * 31) + this.lightAlarmEnabled.hashCode()) * 31) + this.soundAlarmEnabled.hashCode()) * 31) + this.alarmVolume.hashCode()) * 31) + this.alarmDuration.hashCode();
    }

    public final void setAlarmDuration(String str) {
        j.h(str, "<set-?>");
        this.alarmDuration = str;
    }

    public final void setAlarmMode(List<String> list) {
        this.alarmMode = list;
    }

    public final void setAlarmType(String str) {
        j.h(str, "<set-?>");
        this.alarmType = str;
    }

    public final void setAlarmVolume(String str) {
        j.h(str, "<set-?>");
        this.alarmVolume = str;
    }

    public final void setEnabled(String str) {
        j.h(str, "<set-?>");
        this.enabled = str;
    }

    public final void setLightAlarmEnabled(String str) {
        j.h(str, "<set-?>");
        this.lightAlarmEnabled = str;
    }

    public final void setLightType(String str) {
        j.h(str, "<set-?>");
        this.lightType = str;
    }

    public final void setSoundAlarmEnabled(String str) {
        j.h(str, "<set-?>");
        this.soundAlarmEnabled = str;
    }

    public String toString() {
        return "Chn1MsgAlarmInfo(enabled=" + this.enabled + ", alarmMode=" + this.alarmMode + ", alarmType=" + this.alarmType + ", lightType=" + this.lightType + ", lightAlarmEnabled=" + this.lightAlarmEnabled + ", soundAlarmEnabled=" + this.soundAlarmEnabled + ", alarmVolume=" + this.alarmVolume + ", alarmDuration=" + this.alarmDuration + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Chn1MsgAlarmInfo(String alarmType, List<String> modes, String enabled, String lightType) {
        this(enabled, modes, alarmType, lightType, "", "", "", "");
        j.h(alarmType, "alarmType");
        j.h(modes, "modes");
        j.h(enabled, "enabled");
        j.h(lightType, "lightType");
    }
}
