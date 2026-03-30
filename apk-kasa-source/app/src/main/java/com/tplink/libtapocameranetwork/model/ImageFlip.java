package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nBi\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0086\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u00100\u001a\u0004\u0018\u000101J\t\u00102\u001a\u00020\tHÖ\u0001J\u0006\u00103\u001a\u00020\u0006J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u00065"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "", "ldc", "", "(Ljava/lang/String;)V", PreviewAudio.AUDIO_ENABLE, "", "(Z)V", "whiteLampLevel", "", "(I)V", "switchMode", "scheduleStartTime", "scheduleEndTime", "flipType", "rotateType", "nightVisionMode", "wtlIntensityLevel", "wtlForceTime", "forceWtlState", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlipType", "()Ljava/lang/String;", "getForceWtlState", "getLdc", AbstractCamera.getNightVisionMode, "getRotateType", "getScheduleEndTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScheduleStartTime", "getSwitchMode", "getWtlForceTime", "getWtlIntensityLevel", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "equals", "other", "getNightVisionModeType", "Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;", "hashCode", "isWhiteLampOn", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ImageFlip {

    @z3.c("flip_type")
    private final String flipType;

    @z3.c("force_wtl_state")
    private final String forceWtlState;

    @z3.c("ldc")
    private final String ldc;

    @z3.c("night_vision_mode")
    private final String nightVisionMode;

    @z3.c("rotate_type")
    private final String rotateType;

    @z3.c("schedule_end_time")
    private final Integer scheduleEndTime;

    @z3.c("schedule_start_time")
    private final Integer scheduleStartTime;

    @z3.c("switch_mode")
    private final String switchMode;

    @z3.c("wtl_force_time")
    private final String wtlForceTime;

    @z3.c("wtl_intensity_level")
    private final String wtlIntensityLevel;

    public ImageFlip(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.switchMode = str;
        this.scheduleStartTime = num;
        this.scheduleEndTime = num2;
        this.flipType = str2;
        this.rotateType = str3;
        this.ldc = str4;
        this.nightVisionMode = str5;
        this.wtlIntensityLevel = str6;
        this.wtlForceTime = str7;
        this.forceWtlState = str8;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwitchMode() {
        return this.switchMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getForceWtlState() {
        return this.forceWtlState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getScheduleStartTime() {
        return this.scheduleStartTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getScheduleEndTime() {
        return this.scheduleEndTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFlipType() {
        return this.flipType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRotateType() {
        return this.rotateType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLdc() {
        return this.ldc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNightVisionMode() {
        return this.nightVisionMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWtlIntensityLevel() {
        return this.wtlIntensityLevel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWtlForceTime() {
        return this.wtlForceTime;
    }

    public final ImageFlip copy(String switchMode, Integer scheduleStartTime, Integer scheduleEndTime, String flipType, String rotateType, String ldc, String nightVisionMode, String wtlIntensityLevel, String wtlForceTime, String forceWtlState) {
        return new ImageFlip(switchMode, scheduleStartTime, scheduleEndTime, flipType, rotateType, ldc, nightVisionMode, wtlIntensityLevel, wtlForceTime, forceWtlState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageFlip)) {
            return false;
        }
        ImageFlip imageFlip = (ImageFlip) other;
        return j.c(this.switchMode, imageFlip.switchMode) && j.c(this.scheduleStartTime, imageFlip.scheduleStartTime) && j.c(this.scheduleEndTime, imageFlip.scheduleEndTime) && j.c(this.flipType, imageFlip.flipType) && j.c(this.rotateType, imageFlip.rotateType) && j.c(this.ldc, imageFlip.ldc) && j.c(this.nightVisionMode, imageFlip.nightVisionMode) && j.c(this.wtlIntensityLevel, imageFlip.wtlIntensityLevel) && j.c(this.wtlForceTime, imageFlip.wtlForceTime) && j.c(this.forceWtlState, imageFlip.forceWtlState);
    }

    public final String getFlipType() {
        return this.flipType;
    }

    public final String getForceWtlState() {
        return this.forceWtlState;
    }

    public final String getLdc() {
        return this.ldc;
    }

    public final String getNightVisionMode() {
        return this.nightVisionMode;
    }

    public final NightVisionModeType getNightVisionModeType() {
        return NightVisionModeType.INSTANCE.fromString(this.nightVisionMode);
    }

    public final String getRotateType() {
        return this.rotateType;
    }

    public final Integer getScheduleEndTime() {
        return this.scheduleEndTime;
    }

    public final Integer getScheduleStartTime() {
        return this.scheduleStartTime;
    }

    public final String getSwitchMode() {
        return this.switchMode;
    }

    public final String getWtlForceTime() {
        return this.wtlForceTime;
    }

    public final String getWtlIntensityLevel() {
        return this.wtlIntensityLevel;
    }

    public int hashCode() {
        String str = this.switchMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.scheduleStartTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.scheduleEndTime;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.flipType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rotateType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ldc;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.nightVisionMode;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.wtlIntensityLevel;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.wtlForceTime;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.forceWtlState;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isWhiteLampOn() {
        return j.c(this.forceWtlState, "on");
    }

    public String toString() {
        return "ImageFlip(switchMode=" + this.switchMode + ", scheduleStartTime=" + this.scheduleStartTime + ", scheduleEndTime=" + this.scheduleEndTime + ", flipType=" + this.flipType + ", rotateType=" + this.rotateType + ", ldc=" + this.ldc + ", nightVisionMode=" + this.nightVisionMode + ", wtlIntensityLevel=" + this.wtlIntensityLevel + ", wtlForceTime=" + this.wtlForceTime + ", forceWtlState=" + this.forceWtlState + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageFlip(String ldc) {
        this(null, null, null, null, null, ldc, null, null, null, null);
        j.h(ldc, "ldc");
    }

    public ImageFlip(boolean z11) {
        this(null, null, null, z11 ? "center" : "off", null, null, null, null, null, null);
    }

    public ImageFlip(int i11) {
        this(null, null, null, null, null, null, null, String.valueOf(i11), null, null);
    }
}
