package com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent;

import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: AutoLightControlModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003Jj\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0005HÖ\u0001J\t\u0010;\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#¨\u0006<"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "", PreviewAudio.AUDIO_ENABLE, "", "presetBrightness", "", "customBrightness", "type", "", "periodType", "startType", "endType", "customTime", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTimeSetting;", "daysOfWeek", "(ZLjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;IILcom/tplink/iot/cloud/bean/smart/common/SmartTimeSetting;I)V", "getCustomBrightness", "()I", "setCustomBrightness", "(I)V", "getCustomTime", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartTimeSetting;", "setCustomTime", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartTimeSetting;)V", "getDaysOfWeek", "setDaysOfWeek", AbstractCamera.getEnable, "()Z", AbstractCamera.setEnable, "(Z)V", "getEndType", "setEndType", "getPeriodType", "()Ljava/lang/String;", "setPeriodType", "(Ljava/lang/String;)V", "getPresetBrightness", "()Ljava/lang/Integer;", "setPresetBrightness", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartType", "setStartType", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;IILcom/tplink/iot/cloud/bean/smart/common/SmartTimeSetting;I)Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AutoLightControlConfig {
    private int customBrightness;

    @c("customTime")
    private SmartTimeSetting customTime;

    @c("daysOfWeek")
    private int daysOfWeek;
    private boolean enable;

    @c("endType")
    private int endType;

    @c("periodType")
    private String periodType;
    private Integer presetBrightness;

    @c("startType")
    private int startType;
    private String type;

    public AutoLightControlConfig(boolean z11, Integer num, int i11, String type, String periodType, int i12, int i13, SmartTimeSetting customTime, int i14) {
        j.h(type, "type");
        j.h(periodType, "periodType");
        j.h(customTime, "customTime");
        this.enable = z11;
        this.presetBrightness = num;
        this.customBrightness = i11;
        this.type = type;
        this.periodType = periodType;
        this.startType = i12;
        this.endType = i13;
        this.customTime = customTime;
        this.daysOfWeek = i14;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPresetBrightness() {
        return this.presetBrightness;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCustomBrightness() {
        return this.customBrightness;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPeriodType() {
        return this.periodType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStartType() {
        return this.startType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getEndType() {
        return this.endType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SmartTimeSetting getCustomTime() {
        return this.customTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getDaysOfWeek() {
        return this.daysOfWeek;
    }

    public final AutoLightControlConfig copy(boolean enable, Integer presetBrightness, int customBrightness, String type, String periodType, int startType, int endType, SmartTimeSetting customTime, int daysOfWeek) {
        j.h(type, "type");
        j.h(periodType, "periodType");
        j.h(customTime, "customTime");
        return new AutoLightControlConfig(enable, presetBrightness, customBrightness, type, periodType, startType, endType, customTime, daysOfWeek);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoLightControlConfig)) {
            return false;
        }
        AutoLightControlConfig autoLightControlConfig = (AutoLightControlConfig) other;
        return this.enable == autoLightControlConfig.enable && j.c(this.presetBrightness, autoLightControlConfig.presetBrightness) && this.customBrightness == autoLightControlConfig.customBrightness && j.c(this.type, autoLightControlConfig.type) && j.c(this.periodType, autoLightControlConfig.periodType) && this.startType == autoLightControlConfig.startType && this.endType == autoLightControlConfig.endType && j.c(this.customTime, autoLightControlConfig.customTime) && this.daysOfWeek == autoLightControlConfig.daysOfWeek;
    }

    public final int getCustomBrightness() {
        return this.customBrightness;
    }

    public final SmartTimeSetting getCustomTime() {
        return this.customTime;
    }

    public final int getDaysOfWeek() {
        return this.daysOfWeek;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getEndType() {
        return this.endType;
    }

    public final String getPeriodType() {
        return this.periodType;
    }

    public final Integer getPresetBrightness() {
        return this.presetBrightness;
    }

    public final int getStartType() {
        return this.startType;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    public int hashCode() {
        boolean z11 = this.enable;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        Integer num = this.presetBrightness;
        return ((((((((((((((i11 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.customBrightness)) * 31) + this.type.hashCode()) * 31) + this.periodType.hashCode()) * 31) + Integer.hashCode(this.startType)) * 31) + Integer.hashCode(this.endType)) * 31) + this.customTime.hashCode()) * 31) + Integer.hashCode(this.daysOfWeek);
    }

    public final void setCustomBrightness(int i11) {
        this.customBrightness = i11;
    }

    public final void setCustomTime(SmartTimeSetting smartTimeSetting) {
        j.h(smartTimeSetting, "<set-?>");
        this.customTime = smartTimeSetting;
    }

    public final void setDaysOfWeek(int i11) {
        this.daysOfWeek = i11;
    }

    public final void setEnable(boolean z11) {
        this.enable = z11;
    }

    public final void setEndType(int i11) {
        this.endType = i11;
    }

    public final void setPeriodType(String str) {
        j.h(str, "<set-?>");
        this.periodType = str;
    }

    public final void setPresetBrightness(Integer num) {
        this.presetBrightness = num;
    }

    public final void setStartType(int i11) {
        this.startType = i11;
    }

    public final void setType(String str) {
        j.h(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        return "AutoLightControlConfig(enable=" + this.enable + ", presetBrightness=" + this.presetBrightness + ", customBrightness=" + this.customBrightness + ", type=" + this.type + ", periodType=" + this.periodType + ", startType=" + this.startType + ", endType=" + this.endType + ", customTime=" + this.customTime + ", daysOfWeek=" + this.daysOfWeek + ')';
    }
}
