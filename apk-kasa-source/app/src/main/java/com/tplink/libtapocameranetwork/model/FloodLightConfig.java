package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 92\u00020\u0001:\u00019Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003Jw\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u0006:"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "", "intensityLevel", "", "manualDuration", "triggerDuration", "armingScheduleMode", "autoOffEnabled", "lightScheduleEnabled", "sunriseOffset", "sunsetOffset", "imgDetRriEnabled", "startTime", "endTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getArmingScheduleMode", "()Ljava/lang/String;", "setArmingScheduleMode", "(Ljava/lang/String;)V", "getAutoOffEnabled", "setAutoOffEnabled", "getEndTime", "setEndTime", "getImgDetRriEnabled", "setImgDetRriEnabled", "getIntensityLevel", "setIntensityLevel", "getLightScheduleEnabled", "setLightScheduleEnabled", "getManualDuration", "setManualDuration", "getStartTime", "setStartTime", "getSunriseOffset", "setSunriseOffset", "getSunsetOffset", "setSunsetOffset", "getTriggerDuration", "setTriggerDuration", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FloodLightConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("schedule_mode")
    private String armingScheduleMode;

    @z3.c("auto_off_enabled")
    private String autoOffEnabled;

    @z3.c("end_time")
    private String endTime;

    @z3.c("img_det_tri_enabled")
    private String imgDetRriEnabled;

    @z3.c("intensity_level")
    private String intensityLevel;

    @z3.c("schedule_enabled")
    private String lightScheduleEnabled;

    @z3.c("manual_duration")
    private String manualDuration;

    @z3.c("start_time")
    private String startTime;

    @z3.c("sunrise_offset")
    private String sunriseOffset;

    @z3.c("sunset_offset")
    private String sunsetOffset;

    @z3.c("trigger_duration")
    private String triggerDuration;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FloodLightConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<FloodLightConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ FloodLightConfig fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public FloodLightConfig fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_FLOODLIGHT_CONFIG.getValue())) {
                Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
                if (it.hasNext()) {
                    return (FloodLightConfig) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), FloodLightConfig.class);
                }
            }
            return null;
        }
    }

    public FloodLightConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIntensityLevel() {
        return this.intensityLevel;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getManualDuration() {
        return this.manualDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTriggerDuration() {
        return this.triggerDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getArmingScheduleMode() {
        return this.armingScheduleMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAutoOffEnabled() {
        return this.autoOffEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLightScheduleEnabled() {
        return this.lightScheduleEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSunriseOffset() {
        return this.sunriseOffset;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSunsetOffset() {
        return this.sunsetOffset;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImgDetRriEnabled() {
        return this.imgDetRriEnabled;
    }

    public final FloodLightConfig copy(String intensityLevel, String manualDuration, String triggerDuration, String armingScheduleMode, String autoOffEnabled, String lightScheduleEnabled, String sunriseOffset, String sunsetOffset, String imgDetRriEnabled, String startTime, String endTime) {
        j.h(intensityLevel, "intensityLevel");
        j.h(manualDuration, "manualDuration");
        j.h(triggerDuration, "triggerDuration");
        j.h(armingScheduleMode, "armingScheduleMode");
        j.h(autoOffEnabled, "autoOffEnabled");
        j.h(lightScheduleEnabled, "lightScheduleEnabled");
        j.h(sunriseOffset, "sunriseOffset");
        j.h(sunsetOffset, "sunsetOffset");
        j.h(imgDetRriEnabled, "imgDetRriEnabled");
        j.h(startTime, "startTime");
        j.h(endTime, "endTime");
        return new FloodLightConfig(intensityLevel, manualDuration, triggerDuration, armingScheduleMode, autoOffEnabled, lightScheduleEnabled, sunriseOffset, sunsetOffset, imgDetRriEnabled, startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloodLightConfig)) {
            return false;
        }
        FloodLightConfig floodLightConfig = (FloodLightConfig) other;
        return j.c(this.intensityLevel, floodLightConfig.intensityLevel) && j.c(this.manualDuration, floodLightConfig.manualDuration) && j.c(this.triggerDuration, floodLightConfig.triggerDuration) && j.c(this.armingScheduleMode, floodLightConfig.armingScheduleMode) && j.c(this.autoOffEnabled, floodLightConfig.autoOffEnabled) && j.c(this.lightScheduleEnabled, floodLightConfig.lightScheduleEnabled) && j.c(this.sunriseOffset, floodLightConfig.sunriseOffset) && j.c(this.sunsetOffset, floodLightConfig.sunsetOffset) && j.c(this.imgDetRriEnabled, floodLightConfig.imgDetRriEnabled) && j.c(this.startTime, floodLightConfig.startTime) && j.c(this.endTime, floodLightConfig.endTime);
    }

    public final String getArmingScheduleMode() {
        return this.armingScheduleMode;
    }

    public final String getAutoOffEnabled() {
        return this.autoOffEnabled;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getImgDetRriEnabled() {
        return this.imgDetRriEnabled;
    }

    public final String getIntensityLevel() {
        return this.intensityLevel;
    }

    public final String getLightScheduleEnabled() {
        return this.lightScheduleEnabled;
    }

    public final String getManualDuration() {
        return this.manualDuration;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getSunriseOffset() {
        return this.sunriseOffset;
    }

    public final String getSunsetOffset() {
        return this.sunsetOffset;
    }

    public final String getTriggerDuration() {
        return this.triggerDuration;
    }

    public int hashCode() {
        return (((((((((((((((((((this.intensityLevel.hashCode() * 31) + this.manualDuration.hashCode()) * 31) + this.triggerDuration.hashCode()) * 31) + this.armingScheduleMode.hashCode()) * 31) + this.autoOffEnabled.hashCode()) * 31) + this.lightScheduleEnabled.hashCode()) * 31) + this.sunriseOffset.hashCode()) * 31) + this.sunsetOffset.hashCode()) * 31) + this.imgDetRriEnabled.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode();
    }

    public final void setArmingScheduleMode(String str) {
        j.h(str, "<set-?>");
        this.armingScheduleMode = str;
    }

    public final void setAutoOffEnabled(String str) {
        j.h(str, "<set-?>");
        this.autoOffEnabled = str;
    }

    public final void setEndTime(String str) {
        j.h(str, "<set-?>");
        this.endTime = str;
    }

    public final void setImgDetRriEnabled(String str) {
        j.h(str, "<set-?>");
        this.imgDetRriEnabled = str;
    }

    public final void setIntensityLevel(String str) {
        j.h(str, "<set-?>");
        this.intensityLevel = str;
    }

    public final void setLightScheduleEnabled(String str) {
        j.h(str, "<set-?>");
        this.lightScheduleEnabled = str;
    }

    public final void setManualDuration(String str) {
        j.h(str, "<set-?>");
        this.manualDuration = str;
    }

    public final void setStartTime(String str) {
        j.h(str, "<set-?>");
        this.startTime = str;
    }

    public final void setSunriseOffset(String str) {
        j.h(str, "<set-?>");
        this.sunriseOffset = str;
    }

    public final void setSunsetOffset(String str) {
        j.h(str, "<set-?>");
        this.sunsetOffset = str;
    }

    public final void setTriggerDuration(String str) {
        j.h(str, "<set-?>");
        this.triggerDuration = str;
    }

    public String toString() {
        return "FloodLightConfig(intensityLevel=" + this.intensityLevel + ", manualDuration=" + this.manualDuration + ", triggerDuration=" + this.triggerDuration + ", armingScheduleMode=" + this.armingScheduleMode + ", autoOffEnabled=" + this.autoOffEnabled + ", lightScheduleEnabled=" + this.lightScheduleEnabled + ", sunriseOffset=" + this.sunriseOffset + ", sunsetOffset=" + this.sunsetOffset + ", imgDetRriEnabled=" + this.imgDetRriEnabled + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
    }

    public FloodLightConfig(String intensityLevel, String manualDuration, String triggerDuration, String armingScheduleMode, String autoOffEnabled, String lightScheduleEnabled, String sunriseOffset, String sunsetOffset, String imgDetRriEnabled, String startTime, String endTime) {
        j.h(intensityLevel, "intensityLevel");
        j.h(manualDuration, "manualDuration");
        j.h(triggerDuration, "triggerDuration");
        j.h(armingScheduleMode, "armingScheduleMode");
        j.h(autoOffEnabled, "autoOffEnabled");
        j.h(lightScheduleEnabled, "lightScheduleEnabled");
        j.h(sunriseOffset, "sunriseOffset");
        j.h(sunsetOffset, "sunsetOffset");
        j.h(imgDetRriEnabled, "imgDetRriEnabled");
        j.h(startTime, "startTime");
        j.h(endTime, "endTime");
        this.intensityLevel = intensityLevel;
        this.manualDuration = manualDuration;
        this.triggerDuration = triggerDuration;
        this.armingScheduleMode = armingScheduleMode;
        this.autoOffEnabled = autoOffEnabled;
        this.lightScheduleEnabled = lightScheduleEnabled;
        this.sunriseOffset = sunriseOffset;
        this.sunsetOffset = sunsetOffset;
        this.imgDetRriEnabled = imgDetRriEnabled;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public /* synthetic */ FloodLightConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i11, f fVar) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? "" : str7, (i11 & 128) != 0 ? "" : str8, (i11 & 256) != 0 ? "" : str9, (i11 & 512) != 0 ? "" : str10, (i11 & 1024) == 0 ? str11 : "");
    }
}
