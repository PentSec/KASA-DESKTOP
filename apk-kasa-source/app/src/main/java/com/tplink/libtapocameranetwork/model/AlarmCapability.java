package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\t\u0010#\u001a\u00020\u0004HÆ\u0003J\t\u0010$\u001a\u00020\u0004HÆ\u0003Js\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006,"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmCapability;", "", "defaultAlarmList", "", "", "eventSeparateSupport", "usrDefAudioSupport", "usrDefAudioStartId", "usrDefAudioMaxNum", "usrDefAudioType", "usrDefAudioMaxDuration", "audioVolumeSupport", "audioDurationSupport", "alertEventTypeSupport", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlertEventTypeSupport", "()Ljava/lang/String;", "getAudioDurationSupport", "getAudioVolumeSupport", "getDefaultAlarmList", "()Ljava/util/List;", "getEventSeparateSupport", "getUsrDefAudioMaxDuration", "getUsrDefAudioMaxNum", "getUsrDefAudioStartId", "getUsrDefAudioSupport", "getUsrDefAudioType", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmCapability {

    @z3.c("alert_event_type_support")
    private final String alertEventTypeSupport;

    @z3.c("alarm_duration_support")
    private final String audioDurationSupport;

    @z3.c("alarm_volume_support")
    private final String audioVolumeSupport;

    @z3.c("alarm_type")
    private final List<String> defaultAlarmList;

    @z3.c("event_separate_audio_alarm_support")
    private final String eventSeparateSupport;

    @z3.c("usr_def_audio_max_duration")
    private final String usrDefAudioMaxDuration;

    @z3.c("usr_def_audio_alarm_max_num")
    private final String usrDefAudioMaxNum;

    @z3.c("usr_def_start_file_id")
    private final String usrDefAudioStartId;

    @z3.c("usr_def_audio_alarm_support")
    private final String usrDefAudioSupport;

    @z3.c("usr_def_audio_type")
    private final String usrDefAudioType;

    public AlarmCapability(List<String> defaultAlarmList, String eventSeparateSupport, String usrDefAudioSupport, String usrDefAudioStartId, String usrDefAudioMaxNum, String usrDefAudioType, String usrDefAudioMaxDuration, String audioVolumeSupport, String audioDurationSupport, String alertEventTypeSupport) {
        j.h(defaultAlarmList, "defaultAlarmList");
        j.h(eventSeparateSupport, "eventSeparateSupport");
        j.h(usrDefAudioSupport, "usrDefAudioSupport");
        j.h(usrDefAudioStartId, "usrDefAudioStartId");
        j.h(usrDefAudioMaxNum, "usrDefAudioMaxNum");
        j.h(usrDefAudioType, "usrDefAudioType");
        j.h(usrDefAudioMaxDuration, "usrDefAudioMaxDuration");
        j.h(audioVolumeSupport, "audioVolumeSupport");
        j.h(audioDurationSupport, "audioDurationSupport");
        j.h(alertEventTypeSupport, "alertEventTypeSupport");
        this.defaultAlarmList = defaultAlarmList;
        this.eventSeparateSupport = eventSeparateSupport;
        this.usrDefAudioSupport = usrDefAudioSupport;
        this.usrDefAudioStartId = usrDefAudioStartId;
        this.usrDefAudioMaxNum = usrDefAudioMaxNum;
        this.usrDefAudioType = usrDefAudioType;
        this.usrDefAudioMaxDuration = usrDefAudioMaxDuration;
        this.audioVolumeSupport = audioVolumeSupport;
        this.audioDurationSupport = audioDurationSupport;
        this.alertEventTypeSupport = alertEventTypeSupport;
    }

    public final List<String> component1() {
        return this.defaultAlarmList;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAlertEventTypeSupport() {
        return this.alertEventTypeSupport;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventSeparateSupport() {
        return this.eventSeparateSupport;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsrDefAudioSupport() {
        return this.usrDefAudioSupport;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUsrDefAudioStartId() {
        return this.usrDefAudioStartId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsrDefAudioMaxNum() {
        return this.usrDefAudioMaxNum;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUsrDefAudioType() {
        return this.usrDefAudioType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUsrDefAudioMaxDuration() {
        return this.usrDefAudioMaxDuration;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAudioVolumeSupport() {
        return this.audioVolumeSupport;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAudioDurationSupport() {
        return this.audioDurationSupport;
    }

    public final AlarmCapability copy(List<String> defaultAlarmList, String eventSeparateSupport, String usrDefAudioSupport, String usrDefAudioStartId, String usrDefAudioMaxNum, String usrDefAudioType, String usrDefAudioMaxDuration, String audioVolumeSupport, String audioDurationSupport, String alertEventTypeSupport) {
        j.h(defaultAlarmList, "defaultAlarmList");
        j.h(eventSeparateSupport, "eventSeparateSupport");
        j.h(usrDefAudioSupport, "usrDefAudioSupport");
        j.h(usrDefAudioStartId, "usrDefAudioStartId");
        j.h(usrDefAudioMaxNum, "usrDefAudioMaxNum");
        j.h(usrDefAudioType, "usrDefAudioType");
        j.h(usrDefAudioMaxDuration, "usrDefAudioMaxDuration");
        j.h(audioVolumeSupport, "audioVolumeSupport");
        j.h(audioDurationSupport, "audioDurationSupport");
        j.h(alertEventTypeSupport, "alertEventTypeSupport");
        return new AlarmCapability(defaultAlarmList, eventSeparateSupport, usrDefAudioSupport, usrDefAudioStartId, usrDefAudioMaxNum, usrDefAudioType, usrDefAudioMaxDuration, audioVolumeSupport, audioDurationSupport, alertEventTypeSupport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlarmCapability)) {
            return false;
        }
        AlarmCapability alarmCapability = (AlarmCapability) other;
        return j.c(this.defaultAlarmList, alarmCapability.defaultAlarmList) && j.c(this.eventSeparateSupport, alarmCapability.eventSeparateSupport) && j.c(this.usrDefAudioSupport, alarmCapability.usrDefAudioSupport) && j.c(this.usrDefAudioStartId, alarmCapability.usrDefAudioStartId) && j.c(this.usrDefAudioMaxNum, alarmCapability.usrDefAudioMaxNum) && j.c(this.usrDefAudioType, alarmCapability.usrDefAudioType) && j.c(this.usrDefAudioMaxDuration, alarmCapability.usrDefAudioMaxDuration) && j.c(this.audioVolumeSupport, alarmCapability.audioVolumeSupport) && j.c(this.audioDurationSupport, alarmCapability.audioDurationSupport) && j.c(this.alertEventTypeSupport, alarmCapability.alertEventTypeSupport);
    }

    public final String getAlertEventTypeSupport() {
        return this.alertEventTypeSupport;
    }

    public final String getAudioDurationSupport() {
        return this.audioDurationSupport;
    }

    public final String getAudioVolumeSupport() {
        return this.audioVolumeSupport;
    }

    public final List<String> getDefaultAlarmList() {
        return this.defaultAlarmList;
    }

    public final String getEventSeparateSupport() {
        return this.eventSeparateSupport;
    }

    public final String getUsrDefAudioMaxDuration() {
        return this.usrDefAudioMaxDuration;
    }

    public final String getUsrDefAudioMaxNum() {
        return this.usrDefAudioMaxNum;
    }

    public final String getUsrDefAudioStartId() {
        return this.usrDefAudioStartId;
    }

    public final String getUsrDefAudioSupport() {
        return this.usrDefAudioSupport;
    }

    public final String getUsrDefAudioType() {
        return this.usrDefAudioType;
    }

    public int hashCode() {
        return (((((((((((((((((this.defaultAlarmList.hashCode() * 31) + this.eventSeparateSupport.hashCode()) * 31) + this.usrDefAudioSupport.hashCode()) * 31) + this.usrDefAudioStartId.hashCode()) * 31) + this.usrDefAudioMaxNum.hashCode()) * 31) + this.usrDefAudioType.hashCode()) * 31) + this.usrDefAudioMaxDuration.hashCode()) * 31) + this.audioVolumeSupport.hashCode()) * 31) + this.audioDurationSupport.hashCode()) * 31) + this.alertEventTypeSupport.hashCode();
    }

    public String toString() {
        return "AlarmCapability(defaultAlarmList=" + this.defaultAlarmList + ", eventSeparateSupport=" + this.eventSeparateSupport + ", usrDefAudioSupport=" + this.usrDefAudioSupport + ", usrDefAudioStartId=" + this.usrDefAudioStartId + ", usrDefAudioMaxNum=" + this.usrDefAudioMaxNum + ", usrDefAudioType=" + this.usrDefAudioType + ", usrDefAudioMaxDuration=" + this.usrDefAudioMaxDuration + ", audioVolumeSupport=" + this.audioVolumeSupport + ", audioDurationSupport=" + this.audioDurationSupport + ", alertEventTypeSupport=" + this.alertEventTypeSupport + ')';
    }
}
